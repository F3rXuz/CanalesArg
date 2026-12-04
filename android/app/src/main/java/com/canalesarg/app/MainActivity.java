package com.canalesarg.app;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainActivity extends Activity {
    private static final String STREAM_ORIGIN = "https://vmf.edge-apps.net/";
    private static final Pattern YOUTUBE_CANONICAL_PATTERN = Pattern.compile(
            "<link rel=\"canonical\" href=\"https://www\\.youtube\\.com/watch\\?v=([A-Za-z0-9_-]{11})\"");
    private static final Pattern YOUTUBE_IS_LIVE_PATTERN = Pattern.compile(
            "\"isLive\"\\s*:\\s*true|\"isLiveNow\"\\s*:\\s*true");
    private static final String APP_HOST = "appassets.androidplatform.net";
    private static final String APP_BASE = "https://" + APP_HOST + "/";
    private static final String USER_AGENT =
            "Mozilla/5.0 (Linux; Android) AppleWebKit/537.36 (KHTML, like Gecko) "
                    + "Chrome/131.0.0.0 Mobile Safari/537.36";
    private static final String DESKTOP_USER_AGENT =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) "
                    + "Chrome/131.0.0.0 Safari/537.36";
    private static final String TELEFE_STAGE_INJECT =
            "<style>"
                    + "html,body{margin:0!important;padding:0!important;background:#000!important;"
                    + "overflow:hidden!important}"
                    + ".tf-player{position:fixed!important;inset:0!important;width:100vw!important;"
                    + "height:100vh!important;background:#000!important;z-index:2147483647!important}"
                    + ".tf-player iframe{position:absolute!important;top:0!important;left:0!important;"
                    + "width:100%!important;height:100%!important;border:0!important}"
                    // Oculta los banners publicitarios del sitio (el flotante inferior
                    // de Adzone y los slots de Google) para que no tapen el video.
                    + "#ad-slot-flotante_1,#ad-slot-flotante_2,"
                    + "[id^=\"ad-slot-\"],[class^=\"ad-slot-\"],[class*=\" ad-slot-\"],"
                    + "[id^=\"google_ads_iframe_\"],#google_ads_top_frame,"
                    + "[class*=\"adzone\"],[id*=\"adzone\"],"
                    + "[class^=\"mow-vast\"],[class*=\" mow-vast\"],"
                    + "ins.adsbygoogle,[id^=\"googlefc\"]{"
                    + "display:none!important;visibility:hidden!important;"
                    + "pointer-events:none!important;height:0!important;min-height:0!important}"
                    + "</style>"
                    + "<script>(function(){"
                    + "var AD_SELECTOR='#ad-slot-flotante_1,#ad-slot-flotante_2,"
                    + "[id^=\"ad-slot-\"],[class^=\"ad-slot-\"],[class*=\" ad-slot-\"],"
                    + "[id^=\"google_ads_iframe_\"],#google_ads_top_frame,"
                    + "[class*=\"adzone\"],[id*=\"adzone\"],"
                    + "[class^=\"mow-vast\"],[class*=\" mow-vast\"],"
                    + "ins.adsbygoogle,[id^=\"googlefc\"]';"
                    + "function hideAds(){"
                    + "var list=document.querySelectorAll(AD_SELECTOR);"
                    + "for(var i=0;i<list.length;i++){"
                    + "list[i].style.setProperty('display','none','important');"
                    + "list[i].style.setProperty('visibility','hidden','important');"
                    + "list[i].style.setProperty('pointer-events','none','important');"
                    + "}"
                    + "}"
                    + "function stage(){"
                    + "hideAds();"
                    + "var pc=document.getElementById('player-container');"
                    + "if(!pc||pc.getAttribute('data-tf-staged'))return;"
                    + "pc.setAttribute('data-tf-staged','1');"
                    + "var node=pc;"
                    + "while(node&&node.parentNode&&node.parentNode!==document.body){"
                    + "var parent=node.parentNode;"
                    + "var siblings=parent.children;"
                    + "for(var i=0;i<siblings.length;i++){"
                    + "if(siblings[i]!==node)siblings[i].style.display='none';"
                    + "}"
                    + "node=parent;"
                    + "}"
                    + "var bodyKids=document.body.children;"
                    + "for(var j=0;j<bodyKids.length;j++){"
                    + "if(bodyKids[j]!==node)bodyKids[j].style.display='none';"
                    + "}"
                    + "pc.className='tf-player';"
                    + "function fill(){"
                    + "var f=pc.querySelector('iframe');"
                    + "if(f){f.style.setProperty('width','100%','important');"
                    + "f.style.setProperty('height','100%','important');"
                    + "f.style.setProperty('position','absolute','important');"
                    + "f.style.setProperty('top','0','important');"
                    + "f.style.setProperty('left','0','important');"
                    + "f.style.setProperty('border','0','important');}"
                    + "}"
                    + "fill();"
                    + "if(window.MutationObserver){"
                    + "new MutationObserver(fill).observe(pc,{childList:true,subtree:true});"
                    + "}"
                    + "window.scrollTo(0,0);"
                    + "}"
                    + "if(document.readyState==='loading'){"
                    + "document.addEventListener('DOMContentLoaded',stage);"
                    + "}else{stage();}"
                    + "setInterval(stage,500);"
                    + "setInterval(hideAds,500);"
                    + "if(window.MutationObserver){"
                    + "new MutationObserver(hideAds).observe(document.documentElement,"
                    + "{childList:true,subtree:true});"
                    + "}"
                    + "})();</script>";
    private static final String MDSTRM_UNMUTE_SCRIPT =
            "<script>(function(){"
                    + "function collect(root,out){"
                    + "if(!root)return out;"
                    + "if(root.querySelectorAll){"
                    + "var list=root.querySelectorAll('video');"
                    + "for(var i=0;i<list.length;i++)out.push(list[i]);"
                    + "var all=root.querySelectorAll('*');"
                    + "for(var j=0;j<all.length;j++){"
                    + "if(all[j].shadowRoot)collect(all[j].shadowRoot,out);"
                    + "}"
                    + "}"
                    + "return out;"
                    + "}"
                    + "function unmute(){"
                    + "var list=collect(document,[]);"
                    + "for(var i=0;i<list.length;i++){"
                    + "var v=list[i];"
                    + "try{"
                    + "if(v.muted)v.muted=false;"
                    + "if(v.volume<0.05)v.volume=1;"
                    + "if(v.paused&&v.play)v.play();"
                    + "}catch(e){}"
                    + "}"
                    + "}"
                    + "unmute();"
                    + "setInterval(unmute,500);"
                    + "})();</script>";

    private static final long MAIN_RETRY_DELAY_MS = 4000;

    private WebView webView;
    private boolean fullscreenActive = false;
    private boolean recoveringRenderer = false;
    private volatile boolean zapperVisible = false;
    private long pausedAt = 0;
    private final Handler uiHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = (WebView) findViewById(R.id.webview);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setUserAgentString(DESKTOP_USER_AGENT);
        android.util.Log.i("CanalesArg", "UA: " + settings.getUserAgentString());
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);

        webView.addJavascriptInterface(new JsBridge(), "CanalesArgAndroid");
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return handleExternalUrl(request.getUrl().toString());
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return handleExternalUrl(url);
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                return interceptRequest(request.getUrl());
            }

            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return interceptRequest(Uri.parse(url));
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request,
                                        WebResourceError error) {
                if (request == null || !request.isForMainFrame()) {
                    return;
                }

                android.util.Log.w("CanalesArg", "Error al cargar la app, reintentando");
                uiHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (webView != null) {
                            webView.loadUrl(APP_BASE + "index.html");
                        }
                    }
                }, MAIN_RETRY_DELAY_MS);
            }

            @Override
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                boolean didCrash = detail != null && detail.didCrash();
                android.util.Log.e("CanalesArg",
                        "WebView finalizada (crash=" + didCrash + "), reiniciando");

                if (recoveringRenderer) {
                    return true;
                }
                recoveringRenderer = true;

                uiHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        recreate();
                    }
                }, 300);

                return true;
            }
        });

        webView.loadUrl(APP_BASE + "index.html");
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (webView == null) {
            return;
        }

        long hiddenMs = pausedAt > 0 ? SystemClock.elapsedRealtime() - pausedAt : 0;
        pausedAt = 0;

        webView.onResume();
        webView.resumeTimers();
        webView.evaluateJavascript(
                "window.CanalesArgAlReanudar && window.CanalesArgAlReanudar(" + hiddenMs + ");",
                null);
    }

    @Override
    protected void onPause() {
        if (webView != null) {
            // Al volver del segundo plano, app.js reanuda la señal sola.
            if (pausedAt == 0) {
                pausedAt = SystemClock.elapsedRealtime();
            }
            webView.onPause();
            webView.pauseTimers();
        }

        super.onPause();
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
            webView = null;
        }

        super.onDestroy();
    }

    private WebResourceResponse interceptRequest(Uri uri) {
        if (uri == null) {
            return null;
        }

        if (APP_HOST.equalsIgnoreCase(uri.getHost())) {
            return serveAsset(uri.getPath());
        }
        return interceptStreamRequest(uri);
    }

    private WebResourceResponse serveAsset(String path) {
        if (path == null || path.isEmpty() || "/".equals(path)) {
            path = "/index.html";
        }

        if (path.contains("..")) {
            return null;
        }

        String assetPath = path.startsWith("/") ? path.substring(1) : path;
        String mimeType = guessMimeType(assetPath);
        Map<String, String> headers = new LinkedHashMap<String, String>();
        headers.put("Access-Control-Allow-Origin", "*");
        headers.put("Cache-Control", "no-store");

        try {
            InputStream body = getAssets().open(assetPath);
            return new WebResourceResponse(mimeType, "utf-8", 200, "OK", headers, body);
        } catch (IOException ignored) {
            return new WebResourceResponse(
                    "text/plain",
                    "utf-8",
                    404,
                    "Not Found",
                    headers,
                    new ByteArrayInputStream("Not found".getBytes()));
        }
    }

    private String guessMimeType(String assetPath) {
        String lower = assetPath.toLowerCase();
        if (lower.endsWith(".html") || lower.endsWith(".htm")) {
            return "text/html";
        }
        if (lower.endsWith(".css")) {
            return "text/css";
        }
        if (lower.endsWith(".js")) {
            return "application/javascript";
        }
        if (lower.endsWith(".json")) {
            return "application/json";
        }
        if (lower.endsWith(".png")) {
            return "image/png";
        }
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) {
            return "image/jpeg";
        }
        if (lower.endsWith(".svg")) {
            return "image/svg+xml";
        }
        return "application/octet-stream";
    }

    private boolean isStreamHost(String host) {
        if (host == null) {
            return false;
        }
        String lower = host.toLowerCase();
        return lower.endsWith("edge-access.net")
                || lower.equals("vmf.edge-apps.net")
                || lower.endsWith(".vmf.edge-apps.net")
                || lower.endsWith(".vodgc.net")
                || lower.equals("vodgc.net")
                || lower.equals("mitelefe.com")
                || lower.equals("www.mitelefe.com")
                || lower.endsWith(".mdstrm.com")
                || lower.equals("mdstrm.com")
                || lower.endsWith(".qaotic.net")
                || lower.equals("qaotic.net")
                || lower.endsWith(".lambda-url.us-east-1.on.aws");
    }

    private WebResourceResponse interceptStreamRequest(Uri uri) {
        if (uri == null || !isStreamHost(uri.getHost())) {
            return null;
        }

        String host = uri.getHost() == null ? "" : uri.getHost().toLowerCase();
        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection) new URL(uri.toString()).openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(15000);
            connection.setReadTimeout(30000);
            connection.setInstanceFollowRedirects(true);
            if (host.endsWith(".vodgc.net") || host.equals("vodgc.net")) {
                connection.setRequestProperty("Origin", "https://www.eltrecetv.com.ar");
                connection.setRequestProperty("Referer", "https://www.eltrecetv.com.ar/vivo/");
            } else if (host.contains("mitelefe") || host.endsWith(".mdstrm.com")
                    || host.equals("mdstrm.com") || host.endsWith(".lambda-url.us-east-1.on.aws")) {
                connection.setRequestProperty("Origin", "https://www.mitelefe.com");
                connection.setRequestProperty("Referer", "https://www.mitelefe.com/telefe-en-vivo");
            } else {
                connection.setRequestProperty("Origin", STREAM_ORIGIN);
                connection.setRequestProperty("Referer", STREAM_ORIGIN);
            }
            connection.setRequestProperty("User-Agent", USER_AGENT);
            connection.setRequestProperty("Accept", "*/*");

            int status = connection.getResponseCode();
            InputStream body = status >= 200 && status < 400
                    ? connection.getInputStream()
                    : connection.getErrorStream();

            String contentType = connection.getContentType();
            if (contentType == null || contentType.isEmpty()) {
                contentType = "application/octet-stream";
            } else {
                int separator = contentType.indexOf(';');
                if (separator > 0) {
                    contentType = contentType.substring(0, separator).trim();
                }
            }

            if (body != null && contentType.startsWith("text/html")
                    && (isTelefeLivePage(connection, host) || isMdstrmPlayerPage(connection, host))) {
                boolean telefePage = isTelefeLivePage(connection, host);
                boolean mdstrmPage = isMdstrmPlayerPage(connection, host);
                ByteArrayOutputStream buffer = new ByteArrayOutputStream();
                byte[] chunk = new byte[8192];
                int read;
                while ((read = body.read(chunk)) != -1) {
                    buffer.write(chunk, 0, read);
                }
                body.close();
                byte[] data = buffer.toByteArray();
                String text = new String(data, StandardCharsets.UTF_8);
                if (telefePage && text.contains("player-container")) {
                    data = injectTelefeStage(data);
                } else if (mdstrmPage && text.contains("MDSTRM.OPTIONS")) {
                    data = prepareMdstrmPlayer(data);
                }
                body = new ByteArrayInputStream(data);
            }

            Map<String, String> responseHeaders = new LinkedHashMap<String, String>();
            responseHeaders.put("Access-Control-Allow-Origin", "*");
            responseHeaders.put("Access-Control-Allow-Headers", "Origin, Referer, Range, Accept-Encoding");
            responseHeaders.put("Access-Control-Expose-Headers", "Content-Length, Content-Range");
            responseHeaders.put("Cache-Control", "no-store");

            return new WebResourceResponse(
                    contentType,
                    connection.getContentEncoding(),
                    status,
                    connection.getResponseMessage(),
                    responseHeaders,
                    body);
        } catch (Exception ignored) {
            // Si falla la petición interceptada, WebView reintenta con su cliente por defecto.
            if (connection != null) {
                connection.disconnect();
            }
            return null;
        }
    }

    private boolean isTelefeLivePage(HttpURLConnection connection, String host) {
        if (host == null || !host.contains("mitelefe")) {
            return false;
        }
        try {
            String path = connection.getURL().getPath();
            return path != null && path.contains("telefe-en-vivo");
        } catch (Exception ignored) {
            return false;
        }
    }

    private boolean isMdstrmPlayerPage(HttpURLConnection connection, String host) {
        if (host == null) {
            return false;
        }
        String lower = host.toLowerCase();
        if (!lower.equals("mdstrm.com") && !lower.endsWith(".mdstrm.com")) {
            return false;
        }
        try {
            String path = connection.getURL().getPath();
            return path != null && path.contains("/live-stream/");
        } catch (Exception ignored) {
            return false;
        }
    }

    private byte[] prepareMdstrmPlayer(byte[] html) {
        String text = new String(html, StandardCharsets.UTF_8);
        text = text.replaceAll("\"volume\"\\s*:\\s*0(?:\\.0+)?(?=\\s*[,}])", "\"volume\":1");
        int index = text.lastIndexOf("</body>");
        if (index < 0) {
            index = text.lastIndexOf("</html>");
        }
        if (index < 0) {
            index = text.length();
        }
        return (text.substring(0, index) + MDSTRM_UNMUTE_SCRIPT + text.substring(index))
                .getBytes(StandardCharsets.UTF_8);
    }

    private byte[] injectTelefeStage(byte[] html) {
        String text = new String(html, StandardCharsets.UTF_8);
        int index = text.lastIndexOf("</body>");
        if (index < 0) {
            index = text.lastIndexOf("</html>");
        }
        if (index < 0) {
            index = text.length();
        }
        return (text.substring(0, index) + TELEFE_STAGE_INJECT + text.substring(index))
                .getBytes(StandardCharsets.UTF_8);
    }

    private void setImmersiveFullscreen(boolean enabled) {
        fullscreenActive = enabled;

        if (!enabled) {
            zapperVisible = false;
        }

        View decorView = getWindow().getDecorView();

        if (enabled) {
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
            decorView.setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        } else {
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
            decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_VISIBLE);
        }
    }

    private boolean handleExternalUrl(String url) {
        if (url == null || url.startsWith("file:///android_asset/") || url.startsWith(APP_BASE)) {
            return false;
        }

        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            return true;
        }

        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        } catch (Exception ignored) {
            // Si no hay navegador instalado, se mantiene la pantalla actual.
        }

        return true;
    }

    private String readAll(InputStream input) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        byte[] chunk = new byte[4096];
        int read;
        while ((read = input.read(chunk)) != -1) {
            buffer.write(chunk, 0, read);
        }
        return new String(buffer.toByteArray(), StandardCharsets.UTF_8);
    }

    private String resolveYouTubeLiveId(String handle) {
        if (handle == null || !handle.matches("[A-Za-z0-9_.-]{1,40}")) {
            return "";
        }

        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection) new URL(
                    "https://www.youtube.com/@" + handle + "/live?hl=es").openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(8000);
            connection.setReadTimeout(8000);
            connection.setInstanceFollowRedirects(true);
            connection.setRequestProperty("User-Agent", DESKTOP_USER_AGENT);
            connection.setRequestProperty("Accept-Language", "es-AR,es;q=0.9");
            connection.setRequestProperty("Accept", "text/html,application/xhtml+xml");

            if (connection.getResponseCode() != 200) {
                return "";
            }

            String html = readAll(connection.getInputStream());

            Matcher canonical = YOUTUBE_CANONICAL_PATTERN.matcher(html);
            if (canonical.find() && YOUTUBE_IS_LIVE_PATTERN.matcher(html).find()) {
                return canonical.group(1);
            }

            return "";
        } catch (Exception ignored) {
            return "";
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    public class JsBridge {
        @JavascriptInterface
        public void logChannel(String name) {
            android.util.Log.i("CanalesArg", "Canal activo: " + name);
        }

        @JavascriptInterface
        public void logEvent(String message) {
            android.util.Log.i("CanalesArg", "Señal: " + message);
        }

        @JavascriptInterface
        public String resolveYouTubeLive(String handle) {
            return resolveYouTubeLiveId(handle);
        }

        @JavascriptInterface
        public void openUrl(final String url) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    handleExternalUrl(url);
                }
            });
        }

        @JavascriptInterface
        public void setFullscreen(final boolean enabled) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    setImmersiveFullscreen(enabled);
                }
            });
        }

        @JavascriptInterface
        public void setZapperVisible(boolean visible) {
            zapperVisible = visible;
        }
    }

    private void stepZapper(int direction) {
        if (webView == null) {
            return;
        }

        webView.evaluateJavascript(
                "window.CanalesArgZapperPaso && window.CanalesArgZapperPaso(" + direction + ");",
                null);
    }

    private void enterZapper() {
        if (webView == null) {
            return;
        }

        webView.evaluateJavascript(
                "window.CanalesArgZapperEnter && window.CanalesArgZapperEnter();",
                null);
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (fullscreenActive) {
            int keyCode = event.getKeyCode();

            if (keyCode == KeyEvent.KEYCODE_DPAD_UP
                    || keyCode == KeyEvent.KEYCODE_DPAD_DOWN) {
                if (event.getAction() == KeyEvent.ACTION_DOWN && event.getRepeatCount() == 0) {
                    stepZapper(keyCode == KeyEvent.KEYCODE_DPAD_UP ? -1 : 1);
                }
                return true;
            }

            if (zapperVisible
                    && (keyCode == KeyEvent.KEYCODE_DPAD_CENTER
                            || keyCode == KeyEvent.KEYCODE_ENTER
                            || keyCode == KeyEvent.KEYCODE_NUMPAD_ENTER)) {
                if (event.getAction() == KeyEvent.ACTION_DOWN && event.getRepeatCount() == 0) {
                    enterZapper();
                }
                return true;
            }
        }

        return super.dispatchKeyEvent(event);
    }

    @Override
    public void onBackPressed() {
        if (zapperVisible) {
            webView.evaluateJavascript(
                    "window.CanalesArgCerrarZapper && window.CanalesArgCerrarZapper();", null);
            return;
        }

        if (fullscreenActive) {
            webView.evaluateJavascript(
                    "window.CanalesArgCerrarYouTube && window.CanalesArgCerrarYouTube();"
                            + "window.CanalesArgCerrarPlayer && window.CanalesArgCerrarPlayer();",
                    null);
            return;
        }

        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
