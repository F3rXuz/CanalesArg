# Canales Arg

Aplicación con accesos rápidos a 12 canales argentinos: 4 botones en la fila superior, 4 en la inferior y 4 en la tercera fila. Incluye versión web y proyecto Android para generar un APK.

## Descargar e instalar

- APK listo para instalar: [`dist/CanalesArg-1.6.apk`](dist/CanalesArg-1.6.apk).
- Requiere Android 7.0 o superior y conexión a internet para ver las señales.
- En Android TV o celular: copiar el APK al dispositivo, abrirlo y permitir la instalación de apps desconocidas cuando lo solicite.

## Uso web

Abrí `index.html` en un navegador. A24, Canal 4 Jujuy, Canal 7 Jujuy, El Trece y América TV reproducen su stream HLS a pantalla completa dentro de la app con `hls.js`; TN, C5N, Crónica, LN+ y El Nueve abren su video de YouTube a pantalla completa; las demás señales abren su sitio oficial en una pestaña nueva.

Los streams HLS de A24, Canal 4 Jujuy, Canal 7 Jujuy, El Trece y América TV piden sus segmentos directamente al servidor de origen de cada canal. En Android, Canal 2 Jujuy abre su transmisión en vivo de YouTube: la app resuelve el video activo del canal al seleccionarlo y lo reproduce a pantalla completa. Si Canal 2 no está transmitiendo, avisa que no hay un vivo disponible en lugar de abrir una grabación anterior. Telefe abre la señal oficial de mitelefe.com. En la versión web, ambos abren el sitio oficial.

## Reconexión automática

Si una señal se corta, la app la recupera sola, sin cambiar de canal ni volver a la pantalla principal:

- **HLS** (A24, Canal 4, Canal 7, El Trece y América): un vigilante detecta cuando el video deja de avanzar, recarga los segmentos y, si hace falta, reconstruye el reproductor con el manifiesto desde cero. Los reintentos tienen espera creciente (1 s, 2 s, 4 s… hasta 60 s) y no se detienen hasta que la señal vuelve.
- **YouTube** (TN, C5N, Crónica, LN+, El Nueve y Canal 2): la página del reproductor revisa el estado del vivo, reintenta la carga y recrea el reproductor si quedó trabado.
- **Telefe**: al volver del segundo plano o de apagar la pantalla, el iframe se recarga para retomar la transmisión.
- Al volver a la app, `onResume` avisa a la interfaz para reanudar la reproducción; si el proceso de la WebView se cerró, la actividad se reinicia sola.

Durante la reconexión se muestra un aviso en pantalla («Reconectando la señal…») que desaparece al restablecerse el vivo.

## Uso Android

Entrá a `android/` y ejecutá `build_apk.ps1` para generar `android/app/build/outputs/apk/CanalesArg.apk`. La app abre la misma interfaz dentro de un WebView servida desde un origen HTTPS interno (para que YouTube acepte el reproductor embebido) y los enlaces externos se abren en el navegador del sistema.

## Instalar en el Android de la PC (WSA)

Si tenés Windows Subsystem for Android instalado, ejecutá `instalar_wsa.ps1` (clic derecho → Ejecutar con PowerShell, o `powershell -ExecutionPolicy Bypass -File instalar_wsa.ps1`). El script busca `adb`, inicia WSA si hace falta, se conecta en `127.0.0.1:58526`, instala el APK más reciente de `dist/` y abre la app.

Opciones: `-Apk <ruta>` para elegir un APK, `-NoLaunch` para no abrirla y `-Pause` para que la ventana no se cierre al terminar.

## Canales incluidos

**Fila superior:** Canal 2 Jujuy, Canal 7 Jujuy, Canal 4 Jujuy y Crónica.

**Fila inferior:** A24, TN, C5N y LN+. El segundo botón (TN) y el tercero (C5N) reproducen la señal en vivo.

**Fila 3:** Telefe, El Trece (Canal 13), El Nueve (Canal 9) y América TV.

Los botones muestran únicamente la imagen de cada canal, sin textos superpuestos. Las imágenes se ajustan dentro del botón para que el logo se vea completo.

En pantalla completa, con el control remoto, las flechas **arriba** y **abajo** abren un selector de canales a la izquierda y lo recorren en bucle. El canal marcado queda siempre en el centro de la lista y la rueda se desplaza por detrás. El canal se reproduce al presionar **Enter** o al detenerse 2,5 segundos; **Atrás** cierra el selector sin salir del canal.

En celular o tableta, tocar la pantalla durante la reproducción a pantalla completa abre el mismo selector para elegir canal, desde el primer toque. La lista se mueve arrastrando con el dedo y el canal marcado queda siempre en el centro. Al soltar el arrastre, el canal marcado se abre solo al cabo de 1,5 segundos. También se puede tocar un canal para abrirlo. El botón atrás cierra el selector sin salir del canal.

No requiere dependencias ni servidor: usa HTML, CSS y JavaScript nativos.
