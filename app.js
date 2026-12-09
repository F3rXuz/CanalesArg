const channels = [
  {
    id: "canal-2-jujuy",
    logo: "logo-canal-2-jujuy.jpg",
    name: "Canal 2 Jujuy",
    badge: "Canal 2",
    tag: "Jujuy",
    description: "Señal de Jujuy: noticias, actualidad y programación local en vivo.",
    url: "https://www.canal2jujuy.com/",
    streamResolver: "Canal2JujuyOficial",
    accent: "#75c9f2",
    bg: "#ffffff",
  },
  {
    id: "canal-7-jujuy",
    logo: "logo-canal-7-jujuy.jpg",
    name: "Canal 7 Jujuy",
    badge: "Canal 7",
    tag: "Jujuy",
    description: "Señal de Jujuy: noticias, cultura y programación local en vivo.",
    url: "https://www.radiovisionjujuy.com.ar/canal7dejujuy",
    hlsUrl:
      "https://stream.arcast.live/canal7jujuy/ngrp:canal7jujuy_all/playlist.m3u8",
    hlsMaxLevel: true,
    accent: "#ffb347",
    bg: "#ffffff",
  },
  {
    id: "canal-4-jujuy",
    logo: "logo-canal-4-jujuy.png",
    name: "Canal 4 Jujuy",
    badge: "Canal 4",
    tag: "Jujuy",
    description: "Señal local de Jujuy: información y programación regional.",
    url: "https://www.canal4jujuy.com.ar/",
    hlsUrl:
      "https://5cd577a3dd8ec.streamlock.net/CANAL4/smil:CANAL4.smil/playlist.m3u8",
    hlsMaxLevel: true,
    accent: "#4c8dff",
    bg: "#ffffff",
  },
  {
    id: "cronica",
    logo: "logo-cronica.jpg",
    name: "Crónica",
    badge: "Crónica TV",
    tag: "Noticias 24/7",
    description: "Crónica TV en vivo las 24 horas, noticias y cobertura nacional.",
    url: "https://www.cronica.com.ar/",
    youtubeWatchId: "hw4uHyct4vg",
    youtubeUrl: "https://www.youtube.com/embed/hw4uHyct4vg?autoplay=1",
    accent: "#f5a623",
    bg: "#b3001a",
  },
  {
    id: "a24",
    logo: "logo-a24.jpg",
    name: "A24",
    badge: "A24",
    tag: "Noticias 24/7",
    description: "Información continua, actualidad y análisis de A24.",
    url: "https://www.a24.com/",
    youtubeWatchId: "ArKbAx1K-2U",
    youtubeUrl: "https://www.youtube.com/embed/ArKbAx1K-2U?autoplay=1",
    accent: "#ff4f81",
    bg: "#ffffff",
  },
  {
    id: "tn",
    logo: "logo-tn.jpg",
    name: "TN",
    badge: "TN",
    tag: "Noticias 24/7",
    description: "Todo el ciclo noticioso, cobertura en vivo y análisis.",
    url: "https://www.tn.com.ar/",
    youtubeUrl: "https://www.youtube.com/embed/cb12KmMMDJA?autoplay=1",
    accent: "#ff8a3d",
    bg: "#0d1b3a",
  },
  {
    id: "c5n",
    logo: "logo-c5n.jpg",
    name: "C5N",
    badge: "C5N",
    tag: "Noticias 24/7",
    description: "Información continua, entrevistas y cobertura nacional.",
    url: "https://www.c5n.com.ar/",
    youtubeUrl: "https://www.youtube.com/embed/rZtTUCxpPuI?autoplay=1",
    accent: "#e63946",
    bg: "#b3001a",
  },
  {
    id: "la-nacion-mas",
    logo: "logo-la-nacion.jpg",
    name: "LN+",
    badge: "LN+",
    tag: "Noticias y análisis",
    description: "Noticias, entrevistas y análisis de La Nación.",
    url: "https://www.lanacion.com.ar/",
    youtubeUrl: "https://www.youtube.com/embed/FEWZjXJ7M0c?autoplay=1",
    youtubeLiveId: "FEWZjXJ7M0c",
    accent: "#b28cff",
    bg: "#0d1b3a",
  },
  {
    id: "telefe",
    logo: "logo-telefe.jpg",
    name: "Telefe",
    badge: "Telefe",
    tag: "Canal 11",
    description: "Telefe en vivo las 24 horas.",
    url: "https://www.mitelefe.com/telefe-en-vivo",
    youtubeUrl: "https://www.mitelefe.com/telefe-en-vivo#player-container",
    accent: "#4fb0ff",
    bg: "#ffffff",
  },
  {
    id: "eltrece",
    logo: "logo-eltrece.jpg",
    name: "El Trece",
    badge: "Canal 13",
    tag: "El Trece",
    description: "El Trece en vivo: noticias, entretenimiento y programación.",
    url: "https://www.eltrecetv.com.ar/vivo/",
    hlsUrl: "https://live-01-02-eltrece.vodgc.net/eltrecetv_noti/index.m3u8",
    hlsMaxLevel: true,
    hlsNote: "Señal HLS 1080p en vivo.",
    accent: "#ff5f6d",
    bg: "#ffffff",
  },
  {
    id: "elnueve",
    logo: "logo-elnueve.jpg",
    name: "El Nueve",
    badge: "Canal 9",
    tag: "El Nueve",
    description: "El Nueve en vivo las 24 horas.",
    url: "https://www.elnueve.com/",
    youtubeUrl: "https://www.youtube.com/embed/yGLVhAklLyM?autoplay=1",
    accent: "#ffd166",
    bg: "#ffffff",
  },
  {
    id: "america",
    logo: "logo-america.jpg",
    name: "América TV",
    badge: "América",
    tag: "Canal 2",
    description: "América TV en vivo: noticias y programación.",
    url: "https://www.americatv.com.ar/",
    hlsUrl:
      "https://prepublish.f.qaotic.net/a07/americahls-100056/playlist_720p.m3u8",
    hlsMaxLevel: true,
    hlsNote: "Señal HLS 720p en vivo.",
    accent: "#7ae582",
    bg: "#ffffff",
  },
];

const STORAGE_KEY = "canalesArg:selectedChannel";

const elements = {
  topChannels: document.getElementById("topChannels"),
  bottomChannels: document.getElementById("bottomChannels"),
  moreChannels: document.getElementById("moreChannels"),
  playerShell: document.getElementById("playerShell"),
  playerTitle: document.getElementById("playerTitle"),
  playerNote: document.getElementById("playerNote"),
  player: document.getElementById("player"),
  youtubeOverlay: document.getElementById("youtubeOverlay"),
  youtubeFrame: document.getElementById("youtubeFrame"),
  channelToast: document.getElementById("channelToast"),
  signalStatus: document.getElementById("signalStatus"),
  channelZapper: document.getElementById("channelZapper"),
  zapperSurface: document.getElementById("zapperSurface"),
  zapperList: document.getElementById("zapperList"),
  zapperWheel: document.getElementById("zapperWheel"),
  zapperFocus: document.getElementById("zapperFocus"),
};

let hlsInstance = null;
let currentChannel = channels[0];
let toastTimer = 0;
let statusTimer = 0;
let hiddenSince = 0;

// Selector de canales para control remoto. Se abre con arriba/abajo, recorre
// la lista en bucle y cambia al canal elegido con Enter o al detenerse.
const ZAPPER_COMMIT_MS = 2500;
const ZAPPER_DRAG_COMMIT_MS = 1500;
const ZAPPER_COPIES = 3;
const ZAPPER_RECENTER_MS = 240;
const zapper = {
  index: 0,
  cursor: 0,
  visible: false,
  built: false,
  commitTimer: 0,
  recenterTimer: 0,
};

// Estado del arrastre con el dedo sobre la rueda de canales.
const zapperDrag = {
  active: false,
  startY: 0,
  startTransform: 0,
  startCursor: 0,
  step: 0,
  moved: false,
};

// Estado del reproductor HLS. El "watchdog" vigila que el video avance y
// reintenta la carga sin que el usuario tenga que cambiar de canal.
const playerSession = {
  channel: null,
  mode: "",
  recoveryTimer: 0,
  watchdogTimer: 0,
  attempts: 0,
  lastTime: -1,
  lastProgressAt: 0,
  lastKickAt: 0,
};

const RECOVERY_DELAYS = [1000, 2000, 4000, 8000, 15000, 30000, 60000];

function openExternal(url) {
  if (window.CanalesArgAndroid && typeof window.CanalesArgAndroid.openUrl === "function") {
    window.CanalesArgAndroid.openUrl(url);
    return;
  }

  window.open(url, "_blank", "noopener,noreferrer");
}

function setAndroidFullscreen(enabled) {
  if (
    window.CanalesArgAndroid &&
    typeof window.CanalesArgAndroid.setFullscreen === "function"
  ) {
    window.CanalesArgAndroid.setFullscreen(enabled);
  }
}

function hideChannelToast() {
  clearTimeout(toastTimer);
  elements.channelToast.classList.remove("is-visible");
  elements.channelToast.hidden = true;
}

function closeYouTube() {
  if (elements.youtubeOverlay.hidden) {
    updateZapperSurface();
    return;
  }

  elements.youtubeFrame.src = "about:blank";
  elements.youtubeFrame.removeAttribute("data-mode");
  elements.youtubeFrame.removeAttribute("data-base-src");
  elements.youtubeOverlay.hidden = true;
  hideZapper();
  hideChannelToast();
  hideSignalStatus();
  setAndroidFullscreen(false);
  updateZapperSurface();
}

// Obtiene el ID de un video de YouTube a partir de las URLs usadas por la app.
function youtubeIdFromUrl(url) {
  if (!url) {
    return "";
  }

  const match = String(url).match(
    /(?:youtube(?:-nocookie)?\.com\/(?:embed|watch)\/(?:v=)?|youtu\.be\/)([A-Za-z0-9_-]{11})/,
  );

  return match ? match[1] : "";
}

// Recarga la página externa (por ejemplo Telefe) manteniendo el ancla.
function reloadExternalFrame() {
  const frame = elements.youtubeFrame;
  const base = frame.dataset.baseSrc || "";

  if (!base) {
    return;
  }

  const hashIndex = base.indexOf("#");
  const baseUrl = hashIndex >= 0 ? base.slice(0, hashIndex) : base;
  const hash = hashIndex >= 0 ? base.slice(hashIndex) : "";
  const separator = baseUrl.includes("?") ? "&" : "?";

  logPlayerEvent("recargando iframe externo");
  frame.src = `${baseUrl}${separator}_r=${Date.now()}${hash}`;
}

function openYouTube(channel) {
  stopPlayback();
  closeYouTube();
  hideSignalStatus();

  const videoId = channel.youtubeLiveId || youtubeIdFromUrl(channel.youtubeUrl);
  const frame = elements.youtubeFrame;

  frame.title = `${channel.name} en vivo`;
  elements.youtubeOverlay.hidden = false;

  if (videoId) {
    // Todos los vivos de YouTube pasan por la página con API, que sabe
    // detectar cortes y recargar el reproductor sola.
    frame.dataset.mode = "live";
    frame.dataset.baseSrc = "";
    frame.src = `youtube_live.html?id=${encodeURIComponent(videoId)}&name=${encodeURIComponent(channel.name)}&_r=${Date.now()}`;
  } else {
    frame.dataset.mode = "page";
    frame.dataset.baseSrc = channel.youtubeUrl;
    frame.src = channel.youtubeUrl;
  }

  setAndroidFullscreen(true);
  updateZapperSurface();
}

window.CanalesArgCerrarYouTube = closeYouTube;

function createChannelButton(channel) {
  const button = document.createElement("button");

  button.type = "button";
  button.className = "channel-button";
  button.dataset.channelId = channel.id;
  button.style.setProperty("--accent", channel.accent);
  if (channel.bg) {
    button.style.setProperty("--bg", channel.bg);
    button.style.background = channel.bg;
  }
  button.setAttribute("aria-label", channel.name);

  if (channel.logo) {
    const logo = document.createElement("img");
    logo.className = "channel-logo";
    logo.src = channel.logo;
    logo.alt = "";
    button.classList.add("has-logo");
    button.append(logo);
  }

  button.addEventListener("click", () => selectChannel(channel, { activate: true }));

  return button;
}

function logPlayerEvent(message) {
  console.log("[CanalesArg] " + message);

  try {
    if (
      window.CanalesArgAndroid &&
      typeof window.CanalesArgAndroid.logEvent === "function"
    ) {
      window.CanalesArgAndroid.logEvent(message);
    }
  } catch {
    // La app funciona aunque no exista el puente de log.
  }
}

function showSignalStatus(message) {
  clearTimeout(statusTimer);
  statusTimer = 0;

  if (!message) {
    elements.signalStatus.hidden = true;
    return;
  }

  elements.signalStatus.textContent = message;
  elements.signalStatus.hidden = false;
}

function hideSignalStatus() {
  clearTimeout(statusTimer);
  statusTimer = 0;
  elements.signalStatus.hidden = true;
}

function clearPlayerTimers() {
  clearInterval(playerSession.watchdogTimer);
  clearTimeout(playerSession.recoveryTimer);
  playerSession.watchdogTimer = 0;
  playerSession.recoveryTimer = 0;
}

function destroyHlsEngine() {
  if (hlsInstance) {
    try {
      hlsInstance.destroy();
    } catch {
      // Si ya estaba destruida, se ignora.
    }
    hlsInstance = null;
  }

  playerSession.engine = null;
}

function tryPlay() {
  try {
    const promise = elements.player.play();
    if (promise && typeof promise.catch === "function") {
      promise.catch(() => {});
    }
  } catch {
    // Se reintenta desde el watchdog.
  }
}

function stopPlayback() {
  hideZapper();
  updateZapperSurface();
  playerSession.channel = null;
  playerSession.mode = "";
  playerSession.attempts = 0;
  playerSession.lastTime = -1;
  playerSession.lastKickAt = 0;
  clearPlayerTimers();
  destroyHlsEngine();
  hideSignalStatus();

  elements.player.pause();
  elements.player.removeAttribute("src");
  elements.player.load();
  elements.playerShell.classList.remove("is-fullscreen");
  elements.playerShell.hidden = true;
}

function closePlayer() {
  stopPlayback();
  hideChannelToast();
  setAndroidFullscreen(false);
  updateZapperSurface();
}

window.CanalesArgCerrarPlayer = closePlayer;

function hlsRecoveryDelay(attempts) {
  const index = Math.min(attempts - 1, RECOVERY_DELAYS.length - 1);
  return RECOVERY_DELAYS[Math.max(index, 0)];
}

function loadNativeHls() {
  const channel = playerSession.channel;
  if (!channel) {
    return;
  }

  elements.player.src = channel.hlsUrl;
  playerSession.lastTime = -1;
  playerSession.lastProgressAt = Date.now();
  tryPlay();
}

function buildHlsEngine() {
  const channel = playerSession.channel;
  if (!channel) {
    return;
  }

  destroyHlsEngine();

  const engine = new Hls({
    enableWorker: false,
    capLevelToPlayerSize: !channel.hlsMaxLevel,
    backBufferLength: 30,
    // hls.js reintenta por su cuenta antes de declarar el error fatal.
    manifestLoadingMaxRetry: 6,
    manifestLoadingRetryDelay: 800,
    manifestLoadingMaxRetryTimeout: 8000,
    levelLoadingMaxRetry: 6,
    levelLoadingRetryDelay: 800,
    levelLoadingMaxRetryTimeout: 8000,
    fragLoadingMaxRetry: 6,
    fragLoadingRetryDelay: 800,
    fragLoadingMaxRetryTimeout: 8000,
  });

  hlsInstance = engine;
  playerSession.engine = engine;
  // El reproductor nuevo merece su propio tiempo de arranque antes de que el
  // watchdog lo vuelva a considerar trabado.
  playerSession.lastTime = -1;
  playerSession.lastProgressAt = Date.now();
  playerSession.lastKickAt = 0;

  engine.on(Hls.Events.MANIFEST_PARSED, () => {
    if (engine !== hlsInstance) {
      return;
    }

    if (channel.hlsMaxLevel && engine.levels.length > 0) {
      const best = engine.levels.reduce(
        (index, level, current) =>
          level.height > engine.levels[index].height ? current : index,
        0,
      );
      engine.currentLevel = best;
    }

    tryPlay();
  });

  engine.on(Hls.Events.FRAG_LOADED, () => {
    if (engine !== hlsInstance) {
      return;
    }

    playerSession.lastProgressAt = Date.now();

    if (playerSession.attempts > 0) {
      // Si la señal volvió antes del reintento programado, se cancela para no
      // reconstruir el reproductor sin necesidad.
      clearTimeout(playerSession.recoveryTimer);
      playerSession.recoveryTimer = 0;
      playerSession.attempts = 0;
      elements.playerNote.textContent = channel.hlsNote || "Señal HLS en vivo.";
      hideSignalStatus();
      logPlayerEvent("señal recuperada");
    }
  });

  engine.on(Hls.Events.ERROR, (_event, data) => {
    if (engine !== hlsInstance || !data.fatal) {
      return;
    }

    logPlayerEvent(`error fatal ${data.type}/${data.details}`);
    handlePlayerFailure(data);
  });

  engine.loadSource(channel.hlsUrl);
  engine.attachMedia(elements.player);
}

function handlePlayerFailure(data) {
  if (!playerSession.channel) {
    return;
  }

  if (hlsInstance && data && typeof Hls !== "undefined") {
    // Primeros auxilios según el tipo de fallo antes de reintentar la carga.
    try {
      if (data.type === Hls.ErrorTypes.MEDIA_ERROR) {
        hlsInstance.recoverMediaError();
      } else if (data.type === Hls.ErrorTypes.NETWORK_ERROR) {
        hlsInstance.startLoad();
      }
    } catch {
      // Si no se puede recuperar en caliente, schedulePlayerRecovery reconstruye.
    }
  }

  schedulePlayerRecovery();
}

// Programa un reintento con espera creciente. Nunca se rinde: si el corte es
// largo, sigue probando cada minuto hasta que la señal vuelva.
function schedulePlayerRecovery() {
  if (!playerSession.channel || playerSession.recoveryTimer) {
    return;
  }

  playerSession.attempts += 1;
  const attempt = playerSession.attempts;
  const delay = hlsRecoveryDelay(attempt);

  logPlayerEvent(`reintento ${attempt} en ${delay} ms`);
  showSignalStatus(
    attempt <= 1
      ? "Reconectando la señal…"
      : `Señal interrumpida. Reintentando (${attempt})…`,
  );

  playerSession.recoveryTimer = setTimeout(() => {
    playerSession.recoveryTimer = 0;

    if (!playerSession.channel) {
      return;
    }

    // Tras varios fallos seguidos conviene descartar el reproductor y pedir
    // el manifiesto desde cero (por ejemplo si cambió la URL o el token).
    if (attempt >= 3) {
      logPlayerEvent("reconstruyendo reproductor");
      if (playerSession.mode === "native") {
        loadNativeHls();
      } else {
        buildHlsEngine();
      }
      return;
    }

    logPlayerEvent("reintentando carga");
    if (playerSession.mode === "native") {
      loadNativeHls();
    } else if (hlsInstance) {
      try {
        hlsInstance.startLoad();
      } catch {
        buildHlsEngine();
      }
      tryPlay();
    } else {
      buildHlsEngine();
    }
  }, delay);
}

// Si el video deja de avanzar (red caída, segmento colgado, decodificador
// trabado) se empuja la reproducción y, si no reacciona, se reconstruye.
function startPlayerWatchdog() {
  clearInterval(playerSession.watchdogTimer);
  playerSession.lastTime = -1;
  playerSession.lastProgressAt = Date.now();
  playerSession.lastKickAt = 0;

  playerSession.watchdogTimer = setInterval(() => {
    if (!playerSession.channel || elements.playerShell.hidden) {
      return;
    }

    const video = elements.player;
    const now = Date.now();

    if (video.seeking) {
      playerSession.lastProgressAt = now;
      return;
    }

    if (video.currentTime > playerSession.lastTime + 0.05) {
      playerSession.lastTime = video.currentTime;
      playerSession.lastProgressAt = now;
      return;
    }

    const stalledFor = now - playerSession.lastProgressAt;

    if (video.paused || video.ended) {
      tryPlay();
    }

    if (stalledFor < 8000 || playerSession.recoveryTimer) {
      return;
    }

    // Empujón suave: recarga los segmentos sin destruir el reproductor.
    if (!playerSession.lastKickAt || now - playerSession.lastKickAt > 12000) {
      playerSession.lastKickAt = now;
      logPlayerEvent(`watchdog sin avance (${Math.round(stalledFor / 1000)} s)`);

      if (playerSession.mode === "native") {
        loadNativeHls();
      } else if (hlsInstance) {
        try {
          hlsInstance.startLoad();
        } catch {
          // Se resuelve con la reconstrucción de abajo.
        }
        tryPlay();
      }
    }

    // Si sigue congelado, se descarta el reproductor completo.
    if (stalledFor > 25000) {
      playerSession.attempts = Math.max(playerSession.attempts, 3);
      schedulePlayerRecovery();
    }
  }, 3000);
}

function playChannel(channel) {
  stopPlayback();

  playerSession.channel = channel;
  elements.playerShell.hidden = false;
  elements.playerShell.classList.add("is-fullscreen");
  setAndroidFullscreen(true);
  updateZapperSurface();
  elements.playerTitle.textContent = channel.name;
  elements.playerNote.textContent = channel.hlsNote || "Señal HLS en vivo.";

  if (typeof Hls !== "undefined" && Hls.isSupported()) {
    playerSession.mode = "hls";
    buildHlsEngine();
  } else if (elements.player.canPlayType("application/vnd.apple.mpegurl")) {
    playerSession.mode = "native";
    loadNativeHls();
  } else {
    elements.playerNote.textContent = "Este dispositivo no puede reproducir HLS.";
    playerSession.channel = null;
    return;
  }

  startPlayerWatchdog();
}

function resolveLiveYouTubeUrl(channel) {
  if (
    channel.streamResolver &&
    window.CanalesArgAndroid &&
    typeof window.CanalesArgAndroid.resolveYouTubeLive === "function"
  ) {
    try {
      const videoId = window.CanalesArgAndroid.resolveYouTubeLive(
        channel.streamResolver,
      );

      if (videoId) {
        return `https://www.youtube.com/embed/${videoId}?autoplay=1`;
      }
    } catch {
      return "";
    }
  }

  return "";
}

function activateChannel(channel) {
  if (
    window.CanalesArgAndroid &&
    typeof window.CanalesArgAndroid.logChannel === "function"
  ) {
    window.CanalesArgAndroid.logChannel(channel.name);
  }

  if (channel.streamResolver) {
    const liveUrl = resolveLiveYouTubeUrl(channel);

    if (liveUrl) {
      openYouTube({ ...channel, youtubeUrl: liveUrl });
      return true;
    }

    // El canal no está transmitiendo: se avisa con el toast, pero sin salir
    // de la pantalla completa ni cortar la señal que se está viendo.
    showChannelToast(`${channel.name}: no hay transmisión en vivo ahora`);
    return false;
  }

  // Crónica y A24 no permiten el embed de YouTube: se abre el vivo público en el
  // WebView principal. Mostramos una cortina negra antes de cerrar el reproductor
  // actual para no volver visualmente a la pantalla principal mientras carga.
  if (channel.youtubeWatchId) {
    if (
      window.CanalesArgAndroid &&
      typeof window.CanalesArgAndroid.openYouTubeWatch === "function"
    ) {
      showWatchTransitionCover(channel.name);
      stopPlayback();
      closeYouTube();
      hideSignalStatus();
      setAndroidFullscreen(true);
      window.CanalesArgAndroid.openYouTubeWatch(channel.youtubeWatchId);
      return true;
    }

    showChannelToast(`${channel.name}: no se pudo abrir la señal`);
    return false;
  }

  if (channel.youtubeUrl) {
    openYouTube(channel);
    return true;
  }

  if (channel.hlsUrl) {
    closeYouTube();
    playChannel(channel);
    return true;
  }

  openExternal(channel.url);
  return false;
}

function selectChannel(channel, { activate = false } = {}) {
  currentChannel = channel;

  document.querySelectorAll(".channel-button").forEach((button) => {
    const isSelected = button.dataset.channelId === channel.id;
    button.classList.toggle("is-active", isSelected);
    button.setAttribute("aria-pressed", String(isSelected));
  });

  try {
    localStorage.setItem(STORAGE_KEY, channel.id);
  } catch {
    // El almacenamiento puede estar deshabilitado; la app sigue funcionando.
  }

  if (activate) {
    activateChannel(channel);
  }
}

function showChannelToast(name) {
  elements.channelToast.textContent = name;
  elements.channelToast.hidden = false;
  elements.channelToast.classList.add("is-visible");

  clearTimeout(toastTimer);
  toastTimer = setTimeout(() => {
    elements.channelToast.classList.remove("is-visible");
    toastTimer = setTimeout(() => {
      elements.channelToast.hidden = true;
    }, 220);
  }, 2000);
}

function isPlayerFullscreen() {
  return !elements.youtubeOverlay.hidden || !elements.playerShell.hidden;
}

// Superficie táctil de pantalla completa: en un celular, tocar la pantalla
// abre o cierra el selector sin cambiar nada más.
function updateZapperSurface() {
  if (!elements.zapperSurface) {
    return;
  }

  elements.zapperSurface.hidden = !isPlayerFullscreen();
}

function setNativeZapperVisible(visible) {
  try {
    if (
      window.CanalesArgAndroid &&
      typeof window.CanalesArgAndroid.setZapperVisible === "function"
    ) {
      window.CanalesArgAndroid.setZapperVisible(visible);
    }
  } catch {
    // La app sigue funcionando aunque no exista el puente.
  }
}

function buildZapper() {
  if (zapper.built || !elements.zapperList) {
    return;
  }

  // Se dibujan tres copias de la lista. La del medio es la que se usa; las
  // otras dos permiten que la rueda siga girando al llegar al principio o al
  // final sin que el canal seleccionado se mueva del centro.
  for (let copy = 0; copy < ZAPPER_COPIES; copy += 1) {
    channels.forEach((channel, index) => {
      const item = document.createElement("button");
      item.type = "button";
      item.className = "channel-zapper__item";
      item.dataset.channelId = channel.id;
      item.dataset.channelIndex = String(index);
      item.dataset.position = String(copy * channels.length + index);
      item.style.setProperty("--accent", channel.accent);
      item.setAttribute("role", "option");
      item.setAttribute("aria-label", channel.name);

      const number = document.createElement("span");
      number.className = "channel-zapper__number";
      number.textContent = String(index + 1).padStart(2, "0");

      const text = document.createElement("span");
      text.className = "channel-zapper__text";

      const name = document.createElement("span");
      name.className = "channel-zapper__name";
      name.textContent = channel.name;

      const tag = document.createElement("span");
      tag.className = "channel-zapper__tag";
      tag.textContent = channel.tag;

      text.append(name, tag);
      item.append(number, text);

      item.addEventListener("click", () => {
        // Si venía de un arrastre, este clic se descarta: el usuario estaba
        // moviendo la rueda, no eligiendo ese canal.
        if (zapperDrag.moved) {
          zapperDrag.moved = false;
          return;
        }

        zapper.cursor = Number(item.dataset.position);
        zapper.index = index;
        updateZapperSelection({ animate: true });
        commitZapper();
      });

      elements.zapperList.append(item);
    });
  }

  // Al terminar la animación se salta a la posición equivalente dentro de la
  // copia del medio: las tres copias son idénticas, así que no se nota.
  elements.zapperList.addEventListener("transitionend", (event) => {
    if (event.propertyName === "transform") {
      scheduleZapperRecenter();
    }
  });

  zapper.built = true;

  // Si el navegador no dispara transitionend (por ejemplo con movimiento
  // reducido) igual se recentra la rueda después de la animación.
  elements.zapperList.addEventListener("transitionrun", () => {
    clearTimeout(zapper.recenterTimer);
    zapper.recenterTimer = setTimeout(scheduleZapperRecenter, ZAPPER_RECENTER_MS);
  });
}

function syncZapperSelection() {
  const items = elements.zapperList.children;
  let selected = items[zapper.cursor];

  // Si se pulsó muchas veces seguidas y se salió de la lista, se vuelve a la
  // copia del medio con el mismo canal: el contenido es idéntico.
  if (!selected) {
    zapper.cursor = channels.length + zapper.index;
    selected = items[zapper.cursor];
  }

  if (!selected) {
    return;
  }

  for (let position = 0; position < items.length; position += 1) {
    const active = position === zapper.cursor;
    items[position].classList.toggle("is-selected", active);
    items[position].setAttribute("aria-selected", String(active));
  }

  const channel = channels[zapper.index];

  if (channel && elements.zapperFocus) {
    elements.zapperFocus.style.setProperty("--focus-accent", channel.accent);
  }
}

// Coloca la rueda para que el canal marcado quede siempre en el centro.
// La rueda se desplaza; el resaltado (#zapperFocus) queda fijo en el medio.
function positionZapper(animate) {
  const list = elements.zapperList;
  const wheel = list ? list.parentElement : null;
  const selected = list ? list.children[zapper.cursor] : null;

  if (!list || !wheel || !selected) {
    return;
  }

  const itemHeight = selected.offsetHeight;

  // La marca del centro usa el mismo alto que un canal.
  const focus = elements.zapperFocus;
  if (focus && itemHeight) {
    focus.style.setProperty("--zapper-item-h", `${itemHeight}px`);
  }

  // El canal marcado va siempre a la misma distancia del inicio de la lista
  // (offsetTop incluye el espacio entre canales), así queda clavado en el
  // centro de la rueda.
  const target =
    selected.offsetTop + itemHeight / 2 - wheel.clientHeight / 2;

  if (!animate) {
    list.style.transition = "none";
    list.style.transform = `translateY(${-target}px)`;
    void list.offsetHeight;
    list.style.transition = "";
    return;
  }

  list.style.transform = `translateY(${-target}px)`;
}

// Al salir de la copia del medio, se salta a la posición equivalente sin que
// se note: el contenido de las tres copias es idéntico. El salto se hace al
// terminar la animación para que no se vea ningún movimiento raro.
function scheduleZapperRecenter() {
  clearTimeout(zapper.recenterTimer);
  zapper.recenterTimer = 0;

  const total = channels.length;

  if (zapper.cursor >= total && zapper.cursor < total * 2) {
    return;
  }

  zapper.recenterTimer = setTimeout(() => {
    const shift = zapper.cursor < total ? total : -total;
    zapper.cursor += shift;
    syncZapperSelection();
    positionZapper(false);
  }, ZAPPER_RECENTER_MS);
}

function updateZapperSelection({ animate = true } = {}) {
  syncZapperSelection();
  positionZapper(animate);
  scheduleZapperRecenter();
}

// --- Arrastre táctil de la rueda de canales ---
// En el celular la lista se mueve con el dedo: el canal que queda en la
// marca del centro es el que va quedando marcado.

function zapperCurrentTransform() {
  const list = elements.zapperList;
  const match = /translateY\((-?\d+(?:\.\d+)?)px\)/.exec(
    (list && list.style.transform) || "",
  );
  return match ? Number(match[1]) : 0;
}

// Desplaza la rueda sin animación, para que siga al dedo en el acto.
function zapperSetTransform(value) {
  const list = elements.zapperList;
  if (!list) {
    return;
  }

  list.style.transition = "none";
  list.style.transform = `translateY(${value}px)`;
  void list.offsetHeight;
  list.style.transition = "";
}

function zapperApplyCursor(cursor) {
  if (cursor === zapper.cursor) {
    return;
  }

  zapper.cursor = cursor;
  zapper.index = ((cursor % channels.length) + channels.length) % channels.length;
  syncZapperSelection();
}

function startZapperDrag(clientY) {
  if (!isPlayerFullscreen() || !elements.zapperList) {
    return;
  }

  const items = elements.zapperList.children;
  if (!items.length) {
    return;
  }

  if (!zapper.visible && !openZapper()) {
    return;
  }

  // Mientras se arrastra no se cambia de canal solo.
  clearTimeout(zapper.commitTimer);
  clearTimeout(zapper.recenterTimer);
  zapper.commitTimer = 0;
  zapper.recenterTimer = 0;

  zapperDrag.active = true;
  zapperDrag.moved = false;
  zapperDrag.startY = clientY;
  zapperDrag.startTransform = zapperCurrentTransform();
  zapperDrag.startCursor = zapper.cursor;
  zapperDrag.step =
    items.length > 1
      ? items[1].offsetTop - items[0].offsetTop
      : items[0].offsetHeight;

  if (!(zapperDrag.step > 0)) {
    zapperDrag.step = items[0].offsetHeight;
  }
}

function moveZapperDrag(clientY) {
  if (!zapperDrag.active) {
    return;
  }

  const delta = clientY - zapperDrag.startY;
  if (Math.abs(delta) > 6) {
    zapperDrag.moved = true;
  }

  zapperSetTransform(zapperDrag.startTransform + delta);

  if (zapperDrag.step > 0) {
    const total = elements.zapperList.children.length;
    const steps = Math.round(-delta / zapperDrag.step);
    zapperApplyCursor(
      Math.max(0, Math.min(total - 1, zapperDrag.startCursor + steps)),
    );
  }
}

function endZapperDrag() {
  if (!zapperDrag.active) {
    return;
  }

  zapperDrag.active = false;

  // Centra el canal que quedó marcado.
  updateZapperSelection({ animate: true });

  if (zapperDrag.moved) {
    // Al soltar el arrastre, el canal marcado se abre solo tras un instante.
    resetZapperCommit(ZAPPER_DRAG_COMMIT_MS);
  } else {
    clearTimeout(zapper.commitTimer);
    zapper.commitTimer = 0;
  }
}

function setupZapperDrag() {
  const wheel = elements.zapperWheel;
  if (!wheel) {
    return;
  }

  wheel.addEventListener(
    "touchstart",
    (event) => {
      if (!event.touches.length) {
        return;
      }
      startZapperDrag(event.touches[0].clientY);
    },
    { passive: true },
  );

  wheel.addEventListener(
    "touchmove",
    (event) => {
      if (!zapperDrag.active || !event.touches.length) {
        return;
      }
      // Evita que el teléfono haga scroll de la página mientras se gira.
      event.preventDefault();
      moveZapperDrag(event.touches[0].clientY);
    },
    { passive: false },
  );

  wheel.addEventListener("touchend", () => endZapperDrag(), { passive: true });
  wheel.addEventListener("touchcancel", () => endZapperDrag(), { passive: true });

  // También con mouse, para probarlo en la PC.
  wheel.addEventListener("mousedown", (event) => {
    if (event.button !== 0) {
      return;
    }
    startZapperDrag(event.clientY);
  });

  window.addEventListener("mousemove", (event) => {
    if (zapperDrag.active) {
      moveZapperDrag(event.clientY);
    }
  });

  window.addEventListener("mouseup", () => {
    if (zapperDrag.active) {
      endZapperDrag();
    }
  });
}

setupZapperDrag();

function resetZapperCommit(delay = ZAPPER_COMMIT_MS) {
  clearTimeout(zapper.commitTimer);
  zapper.commitTimer = setTimeout(commitZapper, delay);
}

function openZapper() {
  if (!isPlayerFullscreen()) {
    return false;
  }

  buildZapper();

  if (!zapper.visible) {
    const currentIndex = channels.indexOf(currentChannel);
    zapper.index = currentIndex >= 0 ? currentIndex : 0;
    zapper.cursor = channels.length + zapper.index;
  }

  elements.channelZapper.hidden = false;
  zapper.visible = true;
  updateZapperSelection({ animate: false });
  setNativeZapperVisible(true);
  return true;
}

function hideZapper() {
  clearTimeout(zapper.commitTimer);
  clearTimeout(zapper.recenterTimer);
  zapper.commitTimer = 0;
  zapper.recenterTimer = 0;

  if (!zapper.visible && elements.channelZapper.hidden) {
    return;
  }

  zapper.visible = false;
  elements.channelZapper.hidden = true;
  setNativeZapperVisible(false);
}

// Arriba/abajo: abre el selector (si hace falta) y mueve la rueda en bucle.
function stepZapper(direction) {
  if (!isPlayerFullscreen()) {
    return;
  }

  const wasVisible = zapper.visible;
  if (!openZapper()) {
    return;
  }

  const step = Number(direction) < 0 ? -1 : 1;
  zapper.cursor += step;
  zapper.index =
    (zapper.index + step + channels.length) % channels.length;
  updateZapperSelection({ animate: true });
  resetZapperCommit();

  if (!wasVisible) {
    logPlayerEvent("selector de canales abierto");
  }
}

// Enter: entra al canal marcado sin esperar.
function commitZapper() {
  clearTimeout(zapper.commitTimer);
  zapper.commitTimer = 0;

  if (!zapper.visible) {
    return;
  }

  const channel = channels[zapper.index];
  if (!channel) {
    hideZapper();
    return;
  }

  if (currentChannel === channel) {
    hideZapper();
    showChannelToast(channel.name);
    return;
  }

  selectChannel(channel);
  const activated = activateChannel(channel);

  if (activated) {
    hideZapper();
    showChannelToast(channel.name);
  }
  // Si el canal no está al aire, el selector queda abierto para elegir otro.
}

function reloadLiveFrame() {
  const frame = elements.youtubeFrame;

  try {
    const url = new URL(frame.src);
    url.searchParams.set("_r", String(Date.now()));
    logPlayerEvent("recargando YouTube");
    frame.src = url.toString();
  } catch {
    frame.src = frame.src;
  }
}

// Al volver del segundo plano (o de apagar la pantalla) se reanuda la señal:
// los temporizadores del WebView se congelan y los vivos suelen quedar mudos.
function resumeAfterBackground(hiddenMs) {
  if (!elements.youtubeOverlay.hidden) {
    const frame = elements.youtubeFrame;
    const mode = frame.dataset.mode;

    if (mode === "live") {
      try {
        frame.contentWindow.postMessage(
          { source: "canalesarg", type: "resume" },
          "*",
        );
      } catch {
        // Si el iframe no responde, se recarga abajo.
      }

      if (hiddenMs > 45000) {
        reloadLiveFrame();
      }
    } else if (hiddenMs > 8000) {
      // Páginas externas (Telefe): no hay forma de saber su estado, así que
      // tras un rato en segundo plano se recargan directamente.
      reloadExternalFrame();
    }

    return;
  }

  if (elements.playerShell.hidden || !playerSession.channel) {
    return;
  }

  playerSession.lastTime = -1;
  playerSession.lastProgressAt = Date.now() - 6000;
  tryPlay();

  if (hiddenMs > 30000) {
    playerSession.attempts = Math.max(playerSession.attempts, 2);
    schedulePlayerRecovery();
  } else if (playerSession.mode === "native") {
    loadNativeHls();
  } else if (hlsInstance) {
    try {
      hlsInstance.startLoad();
    } catch {
      // El watchdog reconstruye si hace falta.
    }
  }
}

window.CanalesArgAlReanudar = function (hiddenMsFromNative) {
  // Android informa cuánto estuvo la app en pausa: es más confiable que
  // hiddenSince, porque los temporizadores del WebView se congelan.
  const elapsed = Number(hiddenMsFromNative);
  const hiddenMs =
    Number.isFinite(elapsed) && elapsed > 0
      ? elapsed
      : hiddenSince
        ? Date.now() - hiddenSince
        : 0;

  hiddenSince = 0;
  resumeAfterBackground(hiddenMs);
};

document.addEventListener("visibilitychange", () => {
  if (document.hidden) {
    hiddenSince = Date.now();
    return;
  }

  const hiddenMs = hiddenSince ? Date.now() - hiddenSince : 0;
  hiddenSince = 0;

  if (hiddenMs > 4000) {
    resumeAfterBackground(hiddenMs);
  }
});

// Mensajes de la página de YouTube (mismo origen) para mostrar el estado.
window.addEventListener("message", (event) => {
  const data = event.data;

  if (!data || typeof data !== "object" || data.source !== "canalesarg") {
    return;
  }

  if (data.type === "reconnecting") {
    showSignalStatus("Reconectando la señal…");
  } else if (data.type === "recovered") {
    hideSignalStatus();
  }
});

elements.player.addEventListener("error", () => {
  if (playerSession.channel) {
    logPlayerEvent("error de video");
    schedulePlayerRecovery();
  }
});

elements.player.addEventListener("playing", () => {
  if (!playerSession.channel) {
    return;
  }

  hideSignalStatus();

  if (playerSession.attempts > 0) {
    clearTimeout(playerSession.recoveryTimer);
    playerSession.recoveryTimer = 0;
    playerSession.attempts = 0;
    logPlayerEvent("reproducción restablecida");
  }
});

window.CanalesArgCambiarCanal = stepZapper;
window.CanalesArgZapperPaso = stepZapper;
window.CanalesArgZapperEnter = commitZapper;
window.CanalesArgCerrarZapper = hideZapper;
window.CanalesArgCambiarDesdeWatch = function (direction) {
  const step = Number(direction) < 0 ? -1 : 1;
  const currentIndex = channels.indexOf(currentChannel);
  const base = currentIndex >= 0 ? currentIndex : 0;
  const next = (base + step + channels.length) % channels.length;
  const channel = channels[next];
  if (channel) {
    selectChannel(channel, { activate: true });
  }
};

// Con pantalla táctil, tocar la pantalla debe mostrar el selector en el
// primer toque. Algunos teléfonos se comen el "click" (micro-movimientos del
// dedo, controles del video, etc.), por eso se atiende también touchstart.
function showZapperFromTouch() {
  if (!isPlayerFullscreen()) {
    return;
  }

  openZapper();
}

elements.zapperSurface.addEventListener("click", showZapperFromTouch);
elements.zapperSurface.addEventListener("touchstart", showZapperFromTouch, {
  passive: true,
});
elements.zapperSurface.addEventListener("pointerdown", (event) => {
  if (event.button === 0) {
    showZapperFromTouch();
  }
});

// Si cambia el tamaño de la ventana (rotación, teclado, otra TV) se vuelve a
// centrar la rueda sin animación para que el canal siga en el medio.
window.addEventListener("resize", () => {
  if (zapper.visible) {
    positionZapper(false);
  }
});

// Al volver de segundo plano los tamaños pueden cambiar (rotación, otra
// densidad): se vuelve a centrar el canal marcado.
document.addEventListener("visibilitychange", () => {
  if (!document.hidden && zapper.visible) {
    requestAnimationFrame(() => positionZapper(false));
  }
});

// En la versión web (o con teclado conectado) también responde a las flechas.
document.addEventListener("keydown", (event) => {
  if (!isPlayerFullscreen()) {
    return;
  }

  if (event.key === "ArrowUp" || event.key === "ArrowDown") {
    event.preventDefault();
    stepZapper(event.key === "ArrowUp" ? -1 : 1);
  } else if (event.key === "Enter" && zapper.visible) {
    event.preventDefault();
    commitZapper();
  } else if (event.key === "Escape" && zapper.visible) {
    event.preventDefault();
    hideZapper();
  }
});

function showWatchTransitionCover(channelName) {
  let cover = document.getElementById("watchTransitionCover");
  if (!cover) {
    cover = document.createElement("div");
    cover.id = "watchTransitionCover";
    cover.className = "watch-transition-cover";
    document.body.appendChild(cover);
  }
  cover.textContent = channelName ? `Cargando ${channelName}…` : "Cargando señal…";
  cover.hidden = false;
}

function initialize() {
  channels
    .slice(0, 4)
    .forEach((channel) => elements.topChannels.append(createChannelButton(channel)));

  channels
    .slice(4, 8)
    .forEach((channel) => elements.bottomChannels.append(createChannelButton(channel)));

  channels
    .slice(8, 12)
    .forEach((channel) => elements.moreChannels.append(createChannelButton(channel)));

  let savedChannel = null;

  try {
    const savedId = localStorage.getItem(STORAGE_KEY);
    savedChannel = channels.find((channel) => channel.id === savedId);
  } catch {
    // Si no hay acceso a localStorage, se muestra la señal por defecto.
  }

  selectChannel(savedChannel ?? channels[0]);

  const params = new URLSearchParams(window.location.search);
  const requestedId = params.get("channel");
  if (requestedId) {
    const requested = channels.find((channel) => channel.id === requestedId);
    if (requested) {
      selectChannel(requested, { activate: true });
      document.documentElement.classList.remove("is-direct-channel");
      try {
        history.replaceState(null, "", window.location.pathname);
      } catch {
        // ignore
      }
      return;
    }
  }
  document.documentElement.classList.remove("is-direct-channel");

  const zap = parseInt(params.get("zap"), 10);
  if (zap === 1 || zap === -1) {
    // Cuando venimos de watch mode (A24/Crónica), saltamos al canal siguiente/anterior y lo abrimos.
    const currentIndex = channels.indexOf(savedChannel ?? channels[0]);
    const base = currentIndex >= 0 ? currentIndex : 0;
    const next = (base + zap + channels.length) % channels.length;
    const channel = channels[next];
    if (channel) {
      selectChannel(channel, { activate: true });
      try {
        history.replaceState(null, "", window.location.pathname);
      } catch {
        // ignore
      }
    }
  }
}

initialize();
