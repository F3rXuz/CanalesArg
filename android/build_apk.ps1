param(
    [string]$ToolsRoot = "$env:LOCALAPPDATA\CanalesArg\android-tools",
    [string]$Output = ""
)

$ErrorActionPreference = "Stop"
$androidDir = $PSScriptRoot
$webDir = Split-Path -Parent $androidDir
$appDir = Join-Path $androidDir "app\src\main"
$assetsDir = Join-Path $appDir "assets"
$assetsRootForAapt = $assetsDir.Replace('\', '/')
$buildDir = Join-Path $androidDir "build"

if ([string]::IsNullOrWhiteSpace($Output)) {
    $Output = Join-Path $androidDir "app\build\outputs\apk\CanalesArg.apk"
}

function Assert-File([string]$Path, [string]$Message) {
    if (-not (Test-Path $Path)) {
        throw "$Message No encontrado: $Path"
    }
}

function Get-Tool([string]$Directory, [string]$BaseName) {
    $bat = Join-Path $Directory "$BaseName.bat"
    if (Test-Path $bat) {
        return $bat
    }

    $exe = Join-Path $Directory "$BaseName.exe"
    if (Test-Path $exe) {
        return $exe
    }

    throw "No encontré $BaseName en $Directory"
}

function New-LauncherIcon([string]$Path, [int]$Size) {
    Add-Type -AssemblyName System.Drawing

    $bitmap = New-Object System.Drawing.Bitmap($Size, $Size)
    $graphics = [System.Drawing.Graphics]::FromImage($bitmap)
    $graphics.SmoothingMode = [System.Drawing.Drawing2D.SmoothingMode]::HighQuality

    $background = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(7, 16, 31))
    $graphics.FillRectangle($background, 0, 0, $Size, $Size)

    $sky = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(117, 201, 242))
    $graphics.FillEllipse($sky, [int]($Size * 0.1), [int]($Size * 0.1), [int]($Size * 0.8), [int]($Size * 0.8))

    $white = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(248, 250, 252))
    $graphics.FillRectangle($white, 0, [int]($Size * 0.5), $Size, [int]($Size * 0.5))

    $sun = New-Object System.Drawing.SolidBrush([System.Drawing.Color]::FromArgb(242, 182, 50))
    $graphics.FillEllipse($sun, [int]($Size * 0.38), [int]($Size * 0.38), [int]($Size * 0.24), [int]($Size * 0.24))

    $graphics.Dispose()
    $background.Dispose()
    $sky.Dispose()
    $white.Dispose()
    $sun.Dispose()

    $directory = Split-Path -Parent $Path
    New-Item -ItemType Directory -Force -Path $directory | Out-Null
    $bitmap.Save($Path, [System.Drawing.Imaging.ImageFormat]::Png)
    $bitmap.Dispose()
}

$jdkHome = Join-Path $ToolsRoot "jdk"
$sdkRoot = Join-Path $ToolsRoot "sdk"
$sdkManager = Join-Path $sdkRoot "cmdline-tools\latest\bin\sdkmanager.bat"
$androidJar = Join-Path $sdkRoot "platforms\android-35\android.jar"
$buildTools = Join-Path $sdkRoot "build-tools\35.0.0"

Assert-File (Join-Path $jdkHome "bin\javac.exe") "Falta el JDK 17."
Assert-File $sdkManager "Faltan las Android command-line tools."

$env:JAVA_HOME = $jdkHome
$env:ANDROID_HOME = $sdkRoot
$env:ANDROID_SDK_ROOT = $sdkRoot

if ((-not (Test-Path $androidJar)) -or (-not (Test-Path (Join-Path $buildTools "aapt2.exe")))) {
    Write-Host "Instalando Android SDK platform 35 y build-tools 35.0.0..."
    & $sdkManager --install "platforms/android-35" "build-tools/35.0.0"
    if ($LASTEXITCODE -ne 0) {
        throw "No se pudo instalar el SDK de Android."
    }
}

Assert-File $androidJar "Falta android.jar."
Assert-File (Join-Path $buildTools "aapt2.exe") "Falta aapt2."

$staleAssets = Join-Path $assetsDir "www"
if (Test-Path $staleAssets) {
    Remove-Item $staleAssets -Recurse -Force
}
New-Item -ItemType Directory -Force -Path $assetsDir | Out-Null
Copy-Item (Join-Path $webDir "index.html") $assetsDir -Force
Copy-Item (Join-Path $webDir "styles.css") $assetsDir -Force
Copy-Item (Join-Path $webDir "app.js") $assetsDir -Force
Copy-Item (Join-Path $webDir "hls.min.js") $assetsDir -Force
Copy-Item (Join-Path $webDir "youtube_live.html") $assetsDir -Force

$staleLogos = Join-Path $assetsDir "logos"
if (Test-Path $staleLogos) {
    Remove-Item $staleLogos -Recurse -Force
}

$logosDir = Join-Path $webDir "logos"
if (Test-Path $logosDir) {
    Get-ChildItem $logosDir -File | ForEach-Object {
        Copy-Item $_.FullName (Join-Path $assetsDir ("logo-" + $_.Name)) -Force
    }
}

$iconSizes = @{
    "mipmap-mdpi" = 48
    "mipmap-hdpi" = 72
    "mipmap-xhdpi" = 96
    "mipmap-xxhdpi" = 144
    "mipmap-xxxhdpi" = 192
}
foreach ($entry in $iconSizes.GetEnumerator()) {
    New-LauncherIcon (Join-Path $appDir "res\$($entry.Key)\ic_launcher.png") $entry.Value
}

if (Test-Path $buildDir) {
    Remove-Item $buildDir -Recurse -Force
}
$classesDir = Join-Path $buildDir "classes"
$dexDir = Join-Path $buildDir "dex"
$genDir = Join-Path $buildDir "generated"
$resZip = Join-Path $buildDir "compiled_res.flata"
$unsignedApk = Join-Path $buildDir "unsigned.apk"
$alignedApk = Join-Path $buildDir "aligned.apk"
$keystore = Join-Path $androidDir "debug.keystore"
New-Item -ItemType Directory -Force -Path $classesDir, $dexDir, $genDir | Out-Null
New-Item -ItemType Directory -Force -Path (Split-Path -Parent $Output) | Out-Null

$aapt2 = Join-Path $buildTools "aapt2.exe"
$zipalign = Join-Path $buildTools "zipalign.exe"
$apksigner = Get-Tool $buildTools "apksigner"
$d8 = Get-Tool $buildTools "d8"
$javac = Join-Path $jdkHome "bin\javac.exe"
$keytool = Join-Path $jdkHome "bin\keytool.exe"
$jar = Join-Path $jdkHome "bin\jar.exe"

Write-Host "Compilando recursos..."
& $aapt2 compile --dir (Join-Path $appDir "res") -o $resZip
if ($LASTEXITCODE -ne 0) { throw "Falló aapt2 compile." }

Write-Host "Enlazando APK..."
& $aapt2 link `
    -o $unsignedApk `
    -I $androidJar `
    --manifest (Join-Path $appDir "AndroidManifest.xml") `
    -A $assetsRootForAapt `
    --java $genDir `
    -R $resZip `
    --auto-add-overlay `
    --min-sdk-version 24 `
    --target-sdk-version 35 `
    --version-code 5 `
    --version-name "1.4"
if ($LASTEXITCODE -ne 0) { throw "Falló aapt2 link." }

Write-Host "Compilando Java..."
$javaSources = @(
    (Join-Path $appDir "java\com\canalesarg\app\MainActivity.java")
) + @(
    Get-ChildItem -Path $genDir -Filter "R.java" -Recurse | ForEach-Object { $_.FullName }
)
& $javac -source 8 -target 8 -encoding UTF8 -bootclasspath $androidJar -classpath $androidJar -d $classesDir $javaSources
if ($LASTEXITCODE -ne 0) { throw "Falló javac." }

Write-Host "Generando classes.dex..."
$classFiles = Get-ChildItem -Path $classesDir -Filter "*.class" -Recurse | ForEach-Object { $_.FullName }
& $d8 --lib $androidJar --min-api 24 --output $dexDir $classFiles
if ($LASTEXITCODE -ne 0) { throw "Falló d8." }

Assert-File (Join-Path $dexDir "classes.dex") "No se generó classes.dex."
& $jar uf $unsignedApk -C $dexDir "classes.dex"
if ($LASTEXITCODE -ne 0) { throw "No se pudo agregar classes.dex al APK." }

Write-Host "Alineando APK..."
& $zipalign -f -p 4 $unsignedApk $alignedApk
if ($LASTEXITCODE -ne 0) { throw "Falló zipalign." }

if (-not (Test-Path $keystore)) {
    Write-Host "Creando keystore de depuración..."
    & $keytool -genkeypair -v `
        -keystore $keystore `
        -storepass canalesarg `
        -keypass canalesarg `
        -alias canalesarg `
        -keyalg RSA `
        -keysize 2048 `
        -validity 10000 `
        -dname "CN=Canales Arg, OU=App, O=Canales Arg, L=Buenos Aires, S=Buenos Aires, C=AR" | Out-Null
    if ($LASTEXITCODE -ne 0) { throw "No se pudo crear el keystore." }
}

Write-Host "Firmando APK..."
& $apksigner sign `
    --ks $keystore `
    --ks-pass "pass:canalesarg" `
    --key-pass "pass:canalesarg" `
    --v1-signing-enabled true `
    --v2-signing-enabled true `
    --out $Output `
    $alignedApk
if ($LASTEXITCODE -ne 0) { throw "Falló apksigner." }

& $apksigner verify --verbose $Output
if ($LASTEXITCODE -ne 0) { throw "La verificación del APK falló." }

Write-Host "APK listo: $Output"
