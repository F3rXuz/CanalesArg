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
  },
  {
    id: "cronica",
    logo: "logo-cronica.jpg",
    name: "Crónica",
    badge: "Crónica TV",
    tag: "Noticias 24/7",
    description: "Crónica TV en vivo las 24 horas, noticias y cobertura nacional.",
    url: "https://www.cronica.com.ar/",
    youtubeUrl: "https://www.youtube.com/embed/hw4uHyct4vg?autoplay=1",
    accent: "#f5a623",
  },
  {
    id: "a24",
    logo: "logo-a24.jpg",
    name: "A24",
    badge: "A24",
    tag: "Noticias 24/7",
    description: "Información continua, actualidad y análisis de A24.",
    url: "https://www.a24.com/",
    hlsUrl:
      "https://g5.vxral-hor.transport.edge-access.net/a12/ngrp:a24-100056_all/a24-100056.m3u8",
    hlsMaxLevel: true,
    accent: "#ff4f81",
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
  zapperList: document.getElementById("zapperList"),
};

let hlsInstance = null;
let currentChannel = channels[0];
let toastTimer = 0;
let statusTimer = 0;
let hiddenSince = 0;

// Selector de canales para control remoto. Se abre con arriba/abajo, recorre
// la lista en bucle y cambia al canal elegido con Enter o al detenerse.
const ZAPPER_COMMIT_MS = 2500;
const zapper = {
  index: 0,
  visible: false,
  built: false,
  commitTimer: 0,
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
}

window.CanalesArgCerrarYouTube = closeYouTube;

function createChannelButton(channel) {
  const button = document.createElement("button");

  button.type = "button";
  button.className = "channel-button";
  button.dataset.channelId = channel.id;
  button.style.setProperty("--accent", channel.accent);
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

  channels.forEach((channel, index) => {
    const item = document.createElement("button");
    item.type = "button";
    item.className = "channel-zapper__item";
    item.dataset.channelId = channel.id;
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
      highlightZapper(index, { scroll: false });
      commitZapper();
    });

    elements.zapperList.append(item);
  });

  zapper.built = true;
}

function highlightZapper(index, { scroll = true } = {}) {
  const items = elements.zapperList.querySelectorAll(".channel-zapper__item");
  if (!items.length) {
    return;
  }

  zapper.index = (index + channels.length) % channels.length;

  items.forEach((item, itemIndex) => {
    const selected = itemIndex === zapper.index;
    item.classList.toggle("is-selected", selected);
    item.setAttribute("aria-selected", String(selected));

    if (selected && scroll) {
      item.scrollIntoView({ block: "nearest" });
    }
  });
}

function resetZapperCommit() {
  clearTimeout(zapper.commitTimer);
  zapper.commitTimer = setTimeout(commitZapper, ZAPPER_COMMIT_MS);
}

function openZapper() {
  if (!isPlayerFullscreen()) {
    return false;
  }

  buildZapper();

  if (!zapper.visible) {
    const currentIndex = channels.indexOf(currentChannel);
    zapper.index = currentIndex >= 0 ? currentIndex : 0;
  }

  elements.channelZapper.hidden = false;
  zapper.visible = true;
  highlightZapper(zapper.index);
  setNativeZapperVisible(true);
  resetZapperCommit();
  return true;
}

function hideZapper() {
  clearTimeout(zapper.commitTimer);
  zapper.commitTimer = 0;

  if (!zapper.visible && elements.channelZapper.hidden) {
    return;
  }

  zapper.visible = false;
  elements.channelZapper.hidden = true;
  setNativeZapperVisible(false);
}

// Arriba/abajo: abre el selector (si hace falta) y mueve la selección en bucle.
function stepZapper(direction) {
  if (!isPlayerFullscreen()) {
    return;
  }

  const wasVisible = zapper.visible;
  if (!openZapper()) {
    return;
  }

  const step = Number(direction) < 0 ? -1 : 1;
  highlightZapper(zapper.index + step);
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
}

initialize();
