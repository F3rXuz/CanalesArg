# Canales Arg — versión Android

Este proyecto genera un APK que muestra la misma interfaz web de `CanalesArg` dentro de un `WebView` nativo.

## Estructura

- `app/src/main/java/com/canalesarg/app/MainActivity.java`: actividad Android con el WebView.
- `app/src/main/assets`: copia de `index.html`, `styles.css`, `app.js` y `hls.min.js` de la app web.
- `app/src/main/res`: manifiesto, tema, layout e íconos del launcher.
- `build_apk.ps1`: script que copia los archivos web, compila y firma el APK.

## Compilación

El script usa un JDK 17 y Android SDK portable ubicados en `%LOCALAPPDATA%\CanalesArg\android-tools`.

```powershell
powershell -ExecutionPolicy Bypass -File .\build_apk.ps1
```

El APK resultante queda en:

```text
app\build\outputs\apk\CanalesArg.apk
```

## Requisitos

- JDK 17.
- Android SDK command-line tools.
- Android platform 35 y build-tools 35.0.0.

El script instala automáticamente la plataforma y las build-tools si faltan. La firma usa `debug.keystore` en esta carpeta, para que las actualizaciones conserven la misma firma.

## Stream de Canal 7

`MainActivity` intercepta las peticiones a `edge-access.net` y `vmf.edge-apps.net`, y agrega:

```text
Origin: https://vmf.edge-apps.net/
Referer: https://vmf.edge-apps.net/
```

El reproductor `hls.js` lee el playlist, solicita la key AES-128 indicada en `#EXT-X-KEY` y descifra los segmentos. Las respuestas interceptadas incluyen CORS para que WebView pueda usarlas.
