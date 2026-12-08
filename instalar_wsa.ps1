param(
    [string]$Apk = "",
    [string]$Serial = "127.0.0.1:58526",
    [string]$Package = "com.canalesarg.app",
    [int]$TimeoutSeconds = 120,
    [switch]$NoLaunch,
    [switch]$Pause
)

$ErrorActionPreference = "Continue"
$root = $PSScriptRoot

function Write-Step([string]$Text) { Write-Host "`n==> $Text" -ForegroundColor Cyan }
function Write-Ok([string]$Text)   { Write-Host "    $Text" -ForegroundColor Green }
function Write-Warn([string]$Text) { Write-Host "    $Text" -ForegroundColor Yellow }

function Find-Adb {
    $candidates = New-Object System.Collections.Generic.List[string]
    $cmd = Get-Command adb -ErrorAction SilentlyContinue
    if ($cmd) { $candidates.Add($cmd.Source) }
    $candidates.Add((Join-Path $env:LOCALAPPDATA "Android\Sdk\platform-tools\adb.exe"))
    $candidates.Add("C:\Android\platform-tools\adb.exe")

    $winget = Join-Path $env:LOCALAPPDATA "Microsoft\WinGet\Packages"
    if (Test-Path $winget) {
        Get-ChildItem $winget -Directory -ErrorAction SilentlyContinue |
            Where-Object { $_.Name -like "Google.PlatformTools*" } |
            ForEach-Object {
                $path = Join-Path $_.FullName "platform-tools\adb.exe"
                if (Test-Path $path) { $candidates.Add($path) }
            }
    }

    foreach ($candidate in $candidates) {
        if ($candidate -and (Test-Path $candidate)) { return $candidate }
    }
    return $null
}

function Invoke-Adb {
    param([string[]]$Arguments)

    $psi = New-Object System.Diagnostics.ProcessStartInfo
    $psi.FileName = $script:AdbPath
    $psi.UseShellExecute = $false
    $psi.RedirectStandardOutput = $true
    $psi.RedirectStandardError = $true
    $psi.CreateNoWindow = $true
    $psi.Arguments = (($Arguments | ForEach-Object {
        if ($_ -match '[\s"]') { '"' + ($_ -replace '"', '\"') + '"' } else { $_ }
    }) -join ' ')

    $proc = New-Object System.Diagnostics.Process
    $proc.StartInfo = $psi
    [void]$proc.Start()
    $stdout = $proc.StandardOutput.ReadToEnd()
    $stderr = $proc.StandardError.ReadToEnd()
    $proc.WaitForExit()

    $text = (@($stdout, $stderr) | Where-Object { $_ } | ForEach-Object { $_.TrimEnd() }) -join "`n"
    return [PSCustomObject]@{ Text = $text.Trim(); Code = $proc.ExitCode }
}

function Resolve-Apk {
    if ($Apk) {
        if (-not (Test-Path $Apk)) { throw "No encontré el APK: $Apk" }
        return (Resolve-Path $Apk).Path
    }

    $folders = @(
        (Join-Path $root "dist"),
        (Join-Path $root "android\app\build\outputs\apk")
    )
    $apks = @()
    foreach ($folder in $folders) {
        if (Test-Path $folder) {
            $apks += Get-ChildItem $folder -Filter *.apk -File -ErrorAction SilentlyContinue
        }
    }
    if ($apks.Count -eq 0) {
        throw "No encontré ningún APK. Compilalo con android\build_apk.ps1 o pasá -Apk <ruta>."
    }
    return ($apks | Sort-Object LastWriteTime -Descending | Select-Object -First 1).FullName
}

function Test-WsaRunning {
    return [bool](Get-Process vmmemWSA, WsaClient -ErrorAction SilentlyContinue | Select-Object -First 1)
}

function Start-Wsa {
    $aumid = "MicrosoftCorporationII.WindowsSubsystemForAndroid_8wekyb3d8bbwe!App"
    Start-Process "explorer.exe" "shell:appsFolder\$aumid"
}

try {
    Write-Step "Buscando adb"
    $script:AdbPath = Find-Adb
    if (-not $script:AdbPath) {
        throw "No encontré adb. Instalá Android Platform-Tools o agregalo al PATH."
    }
    Write-Ok $script:AdbPath

    Write-Step "Preparando APK"
    $apkPath = Resolve-Apk
    Write-Ok $apkPath

    Write-Step "Iniciando WSA"
    if (-not (Test-WsaRunning)) {
        Start-Wsa
        Start-Sleep -Seconds 10
        Write-Ok "WSA iniciado"
    } else {
        Write-Ok "WSA ya está en ejecución"
    }

    Invoke-Adb @("start-server") | Out-Null

    Write-Step "Conectando por ADB a $Serial"
    $deadline = (Get-Date).AddSeconds($TimeoutSeconds)
    $bootForced = $false
    $connected = $false

    while ((Get-Date) -lt $deadline) {
        Invoke-Adb @("connect", $Serial) | Out-Null
        $devices = Invoke-Adb @("devices")

        if ($devices.Text -match ([regex]::Escape($Serial) + "\s+device\b")) {
            $connected = $true
            break
        }
        if ($devices.Text -match ([regex]::Escape($Serial) + "\s+unauthorized")) {
            Write-Warn "WSA pide autorización. Aceptá 'Permitir depuración USB' en la ventana de Android."
        }
        if (-not $bootForced) {
            # Abrir una app de Android fuerza el arranque del subsistema y del servicio ADB.
            Start-Process "wsa://com.android.settings" -ErrorAction SilentlyContinue
            $bootForced = $true
        }
        Start-Sleep -Seconds 4
    }

    if (-not $connected) {
        throw "No pude conectar con WSA ($Serial). Abrí 'Subsistema de Windows para Android', activá el Modo desarrollador y volvé a intentar."
    }
    Write-Ok "Conectado"

    Write-Step "Instalando APK en WSA"
    $install = Invoke-Adb @("-s", $Serial, "install", "-r", $apkPath)

    if ($install.Text -match "INSTALL_FAILED_UPDATE_INCOMPATIBLE|signatures do not match|INSTALL_FAILED_VERSION_DOWNGRADE") {
        Write-Warn "La firma del APK cambió; desinstalando la versión anterior..."
        Invoke-Adb @("-s", $Serial, "uninstall", $Package) | Out-Null
        $install = Invoke-Adb @("-s", $Serial, "install", $apkPath)
    }

    if ($install.Text) {
        $install.Text -split "`r?`n" | Where-Object { $_ } | ForEach-Object { Write-Host "    $_" }
    }
    if ($install.Code -ne 0 -or $install.Text -notmatch "Success") {
        throw "La instalación falló (código $($install.Code))."
    }
    Write-Ok "Instalado correctamente"

    if (-not $NoLaunch) {
        Write-Step "Abriendo $Package"
        $resolved = Invoke-Adb @("-s", $Serial, "shell", "cmd", "package", "resolve-activity", "--brief", $Package)
        $activity = ($resolved.Text -split "`r?`n" | Where-Object { $_ -match "/" } | Select-Object -Last 1)

        if ($activity) {
            $start = Invoke-Adb @("-s", $Serial, "shell", "am", "start", "-n", $activity.Trim())
        } else {
            $start = Invoke-Adb @("-s", $Serial, "shell", "monkey", "-p", $Package, "-c", "android.intent.category.LAUNCHER", "1")
        }

        if ($start.Code -eq 0) {
            Write-Ok "App abierta"
        } else {
            Write-Warn "No pude abrirla automáticamente; abrila desde el menú Inicio."
        }
    }

    Write-Host ""
    Write-Host "Listo. Canales Arg quedó instalada en el Android de la PC." -ForegroundColor Green
} catch {
    Write-Host ""
    Write-Host "ERROR: $($_.Exception.Message)" -ForegroundColor Red
    if ($Pause) { Read-Host "Presioná Enter para cerrar" | Out-Null }
    exit 1
}

if ($Pause) { Read-Host "Presioná Enter para cerrar" | Out-Null }
