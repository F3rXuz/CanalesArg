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
import android.webkit.WebChromeClient;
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

    // El vivo de Crónica tiene restringido el embed de YouTube, pero la página
    // pública de YouTube lo reproduce. Este script deja el reproductor a pantalla
    // completa, sin el resto de la interfaz, y se asegura de que el video avance.
    private static final String WATCH_MODE_SCRIPT =
            "(function(){"
                    + "if(window.__canalesWatch){return;}"
                    + "window.__canalesWatch=true;"
                    + "var css='html,body{background:#000!important;overflow:hidden!important;}'"
                    + "+'#masthead-container,#guide,#secondary,#below,#comments,#related,"
                    + "#chat,#chat-container,ytd-watch-metadata,ytd-comments,"
                    + "ytd-merch-shelf-renderer,ytd-live-chat-frame,"
                    + "ytd-mini-guide-renderer,tp-yt-app-drawer{display:none!important;}'"
                    + "+'ytd-app{--ytd-toolbar-height:0px!important;padding-top:0!important;"
                    + "background:#000!important;}'"
                    + "+'#page-manager,ytd-watch-flexy,ytd-watch-flexy #columns,"
                    + "ytd-watch-flexy #primary,#primary-inner{display:block!important;"
                    + "margin:0!important;padding:0!important;max-width:none!important;"
                    + "width:100vw!important;background:#000!important;}'"
                    + "+'#player-container-outer,#player-container-inner,"
                    + "#player-container,ytd-player,#movie_player{position:fixed!important;"
                    + "top:0!important;left:0!important;width:100vw!important;"
                    + "height:100vh!important;max-width:none!important;"
                    + "max-height:100vh!important;margin:0!important;padding:0!important;"
                    + "z-index:2147483000!important;background:#000!important;}'"
                    + "+'.html5-video-container{width:100vw!important;height:100vh!important;"
                    + "top:0!important;left:0!important;}'"
                    + "+'.html5-video-container video{width:100vw!important;"
                    + "height:100vh!important;left:0!important;top:0!important;"
                    + "object-fit:contain!important;}'"
                    + "+'.ytp-ad-marker,.ytp-ad-marker-container,.ytp-heat-map-container,"
                    + ".ytp-chapter-container,.ytp-chapter-marker{display:none!important;}'"
                    + "+'.ytp-ad-player-overlay,.ytp-ad-module,.ytp-ad-overlay-container,"
                    + ".ytp-ad-overlay-slot,.ytp-ad-branding-overlay,.ytp-ad-companion-slot,"
                    + ".ytp-ad-text-overlay,.ytp-ad-image-overlay,.ytp-ad-simple-overlay,"
                    + ".ytp-ad-skip-button-container{display:none!important;}'"
                    + "+'.ytp-ad-button.ytp-skip-ad-button{display:none!important;}'"
                    + "+'.ytp-ad-overlay-close-button{display:none!important;}'"
                    + "+'.ytp-ad-badge{display:none!important;}'"
                    + "+'.ytp-ad-player-overlay-layout{display:none!important;}'"
                    + "+'.ytp-ad-progress-bar-container{display:none!important;}'"
                    + "+'.ytp-ad-preview-container,.ytp-ad-persistent-progress-bar-container,"
                    + ".ytp-ad-underlay,.ytp-ad-message-overlay{display:none!important;}';"
                    + "var style=null,bootCover=null,bootStarted=Date.now();"
                    + "function ensureStyle(){"
                    + "var parent=document.head||document.documentElement;"
                    + "var old=document.getElementById('canales-watch-style');"
                    + "if(old){style=old;}"
                    + "if(style&&!style.isConnected){style=null;}"
                    + "if(!style&&parent){"
                    + "style=document.createElement('style');"
                    + "style.id='canales-watch-style';"
                    + "parent.appendChild(style);"
                    + "}"
                    + "if(style&&style.textContent!==css){style.textContent=css;}"
                    + "if(!bootCover&&parent&&(Date.now()-bootStarted)<4500){"
                    + "var oldCov=document.getElementById('canales-watch-boot-cover');"
                    + "if(oldCov){bootCover=oldCov;}"
                    + "else{"
                    + "bootCover=document.createElement('div');"
                    + "bootCover.id='canales-watch-boot-cover';"
                    + "bootCover.style.cssText='position:fixed;inset:0;z-index:2147483350;background:#000;pointer-events:none;';"
                    + "parent.appendChild(bootCover);"
                    + "}"
                    + "}"
                    + "}"
                    + "function clearBootCover(){"
                    + "if(bootCover&&bootCover.parentNode){bootCover.parentNode.removeChild(bootCover);}"
                    + "bootCover=null;"
                    + "}"
                    + "ensureStyle();"
                    + "setInterval(ensureStyle,1500);"
                    + "function clickLabels(labels){"
                    + "var nodes=document.querySelectorAll("
                    + "'button,yt-button-renderer,a,tp-yt-paper-button,ytd-button-renderer');"
                    + "for(var i=0;i<nodes.length;i++){"
                    + "var el=nodes[i];"
                    + "var txt=(el.innerText||el.textContent||'').toLowerCase();"
                    + "for(var j=0;j<labels.length;j++){"
                    + "if(txt.indexOf(labels[j])>=0){"
                    + "try{el.click();}catch(e){}"
                    + "return true;"
                    + "}"
                    + "}"
                    + "}"
                    + "return false;"
                    + "}"
                    + "var KEY='canalesWatchRecovery';"
                    + "function loadState(){"
                    + "var s={};"
                    + "try{s=JSON.parse(sessionStorage.getItem(KEY)||'{}')||{};}catch(e){s={};}"
                    + "if(typeof s.n!=='number'){s.n=0;}"
                    + "if(typeof s.t!=='number'){s.t=0;}"
                    + "return s;"
                    + "}"
                    + "function saveState(s){"
                    + "try{sessionStorage.setItem(KEY,JSON.stringify(s));}catch(e){}"
                    + "}"
                    + "function visible(el){"
                    + "if(!el){return false;}"
                    + "if(el.offsetWidth>0||el.offsetHeight>0){return true;}"
                    + "var r=el.getBoundingClientRect();"
                    + "return r.width>0&&r.height>0;"
                    + "}"
                    + "function playerError(){"
                    + "var box=document.querySelector('.ytp-error');"
                    + "if(visible(box)){"
                    + "var txt=(box.innerText||box.textContent||'');"
                    + "if(txt.trim().length>0){return true;}"
                    + "}"
                    + "var v=document.querySelector('video');"
                    + "if(v&&v.error){return true;}"
                    + "return false;"
                    + "}"
                    + "var goodSince=0,lastTime=-1,stuckSince=0,adSince=0;"
                    + "function reloadPlayer(){"
                    + "var s=loadState();"
                    + "var now=Date.now();"
                    + "if(now-s.t<20000){return false;}"
                    + "if(s.n>=6){return false;}"
                    + "s.n++;"
                    + "s.t=now;"
                    + "saveState(s);"
                    + "try{location.reload();}catch(e){}"
                    + "return true;"
                    + "}"
                    + "function isAdPlaying(){"
                    + "var player=document.querySelector('#movie_player,.html5-video-player');"
                    + "if(player&&(player.classList.contains('ad-showing')||player.classList.contains('ad-interrupting'))){return true;}"
                    + "var v=document.querySelector('video');"
                    + "if(v&&(v.classList.contains('ad-showing'))){return true;}"
                    + "var adBadge=document.querySelector('.ytp-ad-preview-container,.ytp-ad-simple-ad-badge,.ytp-ad-duration-remaining,.ytp-ad-skip-ad-slot,.ytp-ad-preview-text,.ytp-ad-text');"
                    + "if(adBadge&&visible(adBadge)){return true;}"
                    + "var adOverlay=document.querySelector('.ytp-ad-player-overlay,.ytp-ad-module,.ytp-ad-overlay-container,.ytp-ad-overlay-slot');"
                    + "if(adOverlay&&visible(adOverlay)){return true;}"
                    + "var adText=document.querySelector('.ytp-ad-simple-ad-badge__text,.ytp-ad-badge__text');"
                    + "if(adText&&visible(adText)){var t=(adText.innerText||adText.textContent||'').toLowerCase(); if(t.indexOf('ad')>=0||t.indexOf('anuncio')>=0){return true;}}"
                    + "return false;"
                    + "}"
                    + "function realClick(el){"
                    + "try{el.click();}catch(e){}"
                    + "try{el.dispatchEvent(new MouseEvent('click',{bubbles:true,cancelable:true,view:window}));}catch(e){}"
                    + "try{el.dispatchEvent(new PointerEvent('pointerup',{bubbles:true,cancelable:true,view:window}));}catch(e){}"
                    + "}"
                    + "function trySkipAd(){"
                    + "var player=document.getElementById('movie_player');"
                    + "try{if(player&&typeof player.skipAd==='function'){player.skipAd();}}catch(e){}"
                    + "try{if(player&&typeof player.cancelPlayback==='function'){player.cancelPlayback();}}catch(e){}"
                    + "var selectors=['.ytp-skip-ad-button','.ytp-ad-skip-button','.ytp-ad-skip-button-modern',"
                    + "'.ytp-ad-overlay-close-button','.ytp-ad-skip-button-container button',"
                    + "'.ytp-ad-button.ytp-skip-ad-button','button.ytp-ad-skip-button-modern',"
                    + "'.ytp-ad-skip-button-slot button','.ytp-skip-ad-button__button',"
                    + "'.ytp-skip-ad-button__icon','[id^=\"skip-button\"] button','[id^=\"skip-button\"]'];"
                    + "for(var i=0;i<selectors.length;i++){"
                    + "var els=document.querySelectorAll(selectors[i]);"
                    + "for(var j=0;j<els.length;j++){if(visible(els[j])){realClick(els[j]);}}"
                    + "}"
                    + "var adBtns=document.querySelectorAll('.ytp-ad-button[aria-label*=\"Skip\" i],"
                    + ".ytp-ad-button[aria-label*=\"Omitir\" i],.ytp-ad-button[aria-label*=\"Saltar\" i],"
                    + ".ytp-ad-button[aria-label*=\"Cerrar\" i],.ytp-ad-button[aria-label*=\"Close\" i]');"
                    + "for(var k=0;k<adBtns.length;k++){realClick(adBtns[k]);}"
                    + "var allBtns=document.querySelectorAll('button,div[role=\"button\"],span[role=\"button\"]');"
                    + "for(var m=0;m<allBtns.length;m++){"
                    + "var t=(allBtns[m].innerText||allBtns[m].textContent||allBtns[m].getAttribute('aria-label')||'').trim().toLowerCase();"
                    + "if((t==='omitir'||t==='saltar'||t==='skip'||t==='skip ad'||t==='skip ads'||t==='saltar anuncio'"
                    + "||t==='omitir anuncio'||t==='omitir anuncios'||t.indexOf('skip')===0||t.indexOf('omitir')===0||t.indexOf('saltar')===0)"
                    + "&&visible(allBtns[m])){realClick(allBtns[m]);}"
                    + "}"
                    + "return false;"
                    + "}"
                    + "function tick(){"
                    + "clickLabels(['continuar de todos modos','i understand',"
                    + "'aceptar todo','accept all','rechazar todo','reject all']);"
                    + "var v=document.querySelector('video');"
                    + "var adNow=isAdPlaying();"
                    + "if(adNow){"
                    + "if(!adSince){adSince=Date.now();}"
                    + "if(v){try{v.muted=true; v.playbackRate=16; if(v.duration && isFinite(v.duration) && v.duration>0 && v.currentTime < v.duration-0.5){v.currentTime = Math.max(v.currentTime, v.duration-0.5);} }catch(e){}}"
                    + "trySkipAd();"
                    + "var overlays=document.querySelectorAll('.ytp-ad-player-overlay,"
                    + ".ytp-ad-module,.ytp-ad-overlay-container,.ytp-ad-overlay-slot,"
                    + ".ytp-ad-branding-overlay,.ytp-ad-companion-slot,"
                    + ".ytp-ad-text-overlay,.ytp-ad-image-overlay,.ytp-ad-simple-overlay,"
                    + ".ytp-ad-underlay,.ytp-ad-message-overlay');"
                    + "for(var i=0;i<overlays.length;i++){"
                    + "try{overlays[i].style.display='none';overlays[i].style.visibility='hidden';overlays[i].style.opacity='0';}catch(e){}}"
                    + "if(adSince && (Date.now()-adSince)>18000){"
                    + "var s=loadState(); if(s.n>2){s.n=2;saveState(s);}" // allow reload on long ad
                    + "adSince=Date.now(); reloadPlayer(); return;"
                    + "}"
                    + "}else{"
                    + "adSince=0;"
                    + "if(v){"
                    + "try{"
                    + "if(v.playbackRate!==1){v.playbackRate=1;}"
                    + "if(v.muted){v.muted=false;}"
                    + "if(v.volume<0.05){v.volume=1;}"
                    + "if(v.paused){v.play();}"
                    + "}catch(e){}"
                    + "}"
                    + "var playBtn=document.querySelector('.ytp-play-button');"
                    + "if(playBtn){"
                    + "var label=(playBtn.getAttribute('aria-label')"
                    + "||playBtn.getAttribute('title')||'').toLowerCase();"
                    + "if(label.indexOf('reproducir')>=0||label.indexOf('play')>=0){"
                    + "try{playBtn.click();}catch(e){}"
                    + "}"
                    + "}"
                    + "var big=document.querySelector('.ytp-large-play-button');"
                    + "if(big&&(big.offsetWidth>0||big.offsetHeight>0)){"
                    + "try{big.click();}catch(e){}"
                    + "}"
                    + "}"
                    + "var now=Date.now();"
                    + "if((v&&!v.paused&&!v.error&&v.readyState>=2&&v.videoWidth>0)||(now-bootStarted>4500)){"
                    + "clearBootCover();"
                    + "}"
                    + "if(v&&!v.paused&&!v.error&&v.currentTime>lastTime+0.2){"
                    + "lastTime=v.currentTime;"
                    + "stuckSince=0;"
                    + "if(!goodSince){goodSince=now;}"
                    + "if(now-goodSince>20000){"
                    + "var s=loadState();"
                    + "if(s.n>0){s.n=0;s.t=0;saveState(s);}"
                    + "}"
                    + "}else if(v&&!v.paused&&!v.error&&v.currentTime>0){"
                    + "if(!stuckSince){stuckSince=now;}"
                    + "}else{"
                    + "stuckSince=0;"
                    + "}"
                    + "if(playerError()||(stuckSince>0&&now-stuckSince>30000)){"
                    + "reloadPlayer();"
                    + "}"
                    + "}"
                    + "tick();"
                    + "setInterval(tick,400);"
                    + "})();";

    // Selector de canales superpuesto para el modo watch (A24 y Crónica) con el
    // mismo scroll táctil y de control remoto que el resto de los canales.
    private static final String WATCH_ZAPPER_SCRIPT =
            "(function(){"
                    + "if(window.__canalesWatchZapper){return;}"
                    + "window.__canalesWatchZapper=true;"
                    + "var CHANNELS=["
                    + "{id:'canal-2-jujuy',name:'Canal 2 Jujuy',tag:'Jujuy',accent:'#75c9f2'},"
                    + "{id:'canal-7-jujuy',name:'Canal 7 Jujuy',tag:'Jujuy',accent:'#ffb347'},"
                    + "{id:'canal-4-jujuy',name:'Canal 4 Jujuy',tag:'Jujuy',accent:'#4c8dff'},"
                    + "{id:'cronica',name:'Crónica',tag:'Noticias 24/7',accent:'#f5a623',vid:'hw4uHyct4vg'},"
                    + "{id:'a24',name:'A24',tag:'Noticias 24/7',accent:'#ff4f81',vid:'ArKbAx1K-2U'},"
                    + "{id:'tn',name:'TN',tag:'Noticias 24/7',accent:'#ff8a3d'},"
                    + "{id:'c5n',name:'C5N',tag:'Noticias 24/7',accent:'#e63946'},"
                    + "{id:'la-nacion-mas',name:'LN+',tag:'Noticias y análisis',accent:'#b28cff'},"
                    + "{id:'telefe',name:'Telefe',tag:'Canal 11',accent:'#4fb0ff'},"
                    + "{id:'eltrece',name:'El Trece',tag:'El Trece',accent:'#ff5f6d'},"
                    + "{id:'elnueve',name:'El Nueve',tag:'El Nueve',accent:'#ffd166'},"
                    + "{id:'america',name:'América TV',tag:'Canal 2',accent:'#7ae582'}"
                    + "];"
                    + "var COPIES=3,COMMIT_MS=2500,DRAG_COMMIT_MS=1500,RECENTER_MS=240;"
                    + "var css="
                    + "'#canales-watch-zapper-surface{position:fixed;inset:0;z-index:2147483400;background:transparent;border:0;padding:0;margin:0;pointer-events:auto;touch-action:manipulation;}'"
                    + "+'#canales-watch-zapper-backdrop{position:fixed;inset:0;z-index:2147483450;background:transparent;}'"
                    + "+'#canales-watch-zapper{position:fixed;inset:0 auto 0 0;z-index:2147483500;display:flex;align-items:stretch;width:min(390px,88vw);padding:6px 0 6px 14px;background:transparent;pointer-events:none;font-family:system-ui,-apple-system,sans-serif;box-sizing:border-box;}'"
                    + "+'#canales-watch-zapper[hidden],#canales-watch-zapper-surface[hidden],#canales-watch-zapper-backdrop[hidden]{display:none!important;}'"
                    + "+'.cwz-panel{display:flex;flex-direction:column;width:100%;height:calc(100vh - 12px);max-height:calc(100vh - 12px);padding:16px;border:1px solid rgba(148,163,184,0.34);border-radius:22px;background:rgba(4,10,20,0.68);box-shadow:0 28px 80px rgba(0,0,0,0.45);backdrop-filter:blur(14px);pointer-events:auto;box-sizing:border-box;}'"
                    + "+'.cwz-wheel{position:relative;flex:1 1 auto;height:auto;min-height:0;overflow:hidden;touch-action:none;overscroll-behavior:contain;-webkit-mask-image:linear-gradient(180deg,transparent 0,rgba(0,0,0,0.25) 9%,#000 30%,#000 70%,rgba(0,0,0,0.25) 91%,transparent 100%);mask-image:linear-gradient(180deg,transparent 0,rgba(0,0,0,0.25) 9%,#000 30%,#000 70%,rgba(0,0,0,0.25) 91%,transparent 100%);}'"
                    + "+'.cwz-focus{position:absolute;top:50%;left:0;z-index:2;width:100%;height:var(--cwz-item-h,58px);transform:translateY(-50%);border-radius:14px;background:linear-gradient(90deg,rgba(117,201,242,0.28),rgba(117,201,242,0.10));box-shadow:inset 4px 0 0 var(--cwz-accent,#75c9f2);pointer-events:none;}'"
                    + "+'.cwz-list{position:relative;z-index:1;display:flex;flex-direction:column;gap:4px;transform:translateY(0);will-change:transform;}'"
                    + "+'.cwz-item{display:flex;align-items:center;gap:14px;width:100%;min-height:58px;padding:10px 14px;border:0;border-radius:16px;background:transparent;color:#cbd5e1;font:inherit;text-align:left;cursor:pointer;box-sizing:border-box;}'"
                    + "+'.cwz-item.is-selected{color:#fff;}'"
                    + "+'.cwz-num{flex:0 0 auto;min-width:34px;color:#64748b;font-size:16px;font-weight:800;font-variant-numeric:tabular-nums;}'"
                    + "+'.cwz-item.is-selected .cwz-num{color:var(--cwz-accent,#75c9f2);}'"
                    + "+'.cwz-text{min-width:0;display:flex;flex-direction:column;}'"
                    + "+'.cwz-name{display:block;overflow:hidden;font-size:22px;font-weight:700;text-overflow:ellipsis;white-space:nowrap;line-height:1.2;}'"
                    + "+'.cwz-tag{display:block;overflow:hidden;color:#94a3b8;font-size:13px;text-overflow:ellipsis;white-space:nowrap;line-height:1.2;}'"
                    + "+'@media (max-width:700px){.cwz-item{min-height:74px;padding:14px 12px;}.cwz-name{font-size:18px;}}';"
                    + "var style=null,root=null,surface=null,backdrop=null,wheel=null,focusBar=null,list=null;"
                    + "var state={visible:false,index:0,cursor:CHANNELS.length,offset:0,commitTimer:0,recenterTimer:0,wheelAcc:0};"
                    + "var drag={active:false,pointerId:null,startY:0,startOffset:0,moved:false,targetItem:null};"
                    + "function currentIndexFromUrl(){"
                    + "var vid=window.__canalesWatchVideoId||'';"
                    + "if(!vid){try{vid=new URLSearchParams(location.search).get('v')||'';}catch(e){}}"
                    + "for(var i=0;i<CHANNELS.length;i++){if(CHANNELS[i].vid===vid){return i;}}"
                    + "return 3;"
                    + "}"
                    + "function notifyVisible(v){"
                    + "try{if(window.CanalesArgAndroid&&window.CanalesArgAndroid.setZapperVisible){window.CanalesArgAndroid.setZapperVisible(!!v);}}catch(e){}"
                    + "}"
                    + "function ensureDom(){"
                    + "if(document.head){"
                    + "if(!style||!style.isConnected){"
                    + "style=document.getElementById('canales-watch-zapper-style');"
                    + "if(!style){style=document.createElement('style');style.id='canales-watch-zapper-style';document.head.appendChild(style);}"
                    + "}"
                    + "if(style.textContent!==css){style.textContent=css;}"
                    + "}"
                    + "var host=document.body||document.documentElement;"
                    + "if(!host){return false;}"
                    + "if(!surface||!surface.isConnected){"
                    + "surface=document.getElementById('canales-watch-zapper-surface');"
                    + "if(!surface){"
                    + "surface=document.createElement('button');"
                    + "surface.id='canales-watch-zapper-surface';"
                    + "surface.type='button';"
                    + "surface.setAttribute('aria-label','Mostrar lista de canales');"
                    + "surface.addEventListener('touchstart',function(){openZapper();},{passive:true});"
                    + "surface.addEventListener('pointerdown',function(e){if(e.button===0){openZapper();}});"
                    + "surface.addEventListener('click',function(){openZapper();});"
                    + "host.appendChild(surface);"
                    + "}"
                    + "}"
                    + "if(!backdrop||!backdrop.isConnected){"
                    + "backdrop=document.getElementById('canales-watch-zapper-backdrop');"
                    + "if(!backdrop){"
                    + "backdrop=document.createElement('div');"
                    + "backdrop.id='canales-watch-zapper-backdrop';"
                    + "backdrop.hidden=true;"
                    + "backdrop.addEventListener('click',function(){hideZapper();});"
                    + "backdrop.addEventListener('touchstart',function(){hideZapper();},{passive:true});"
                    + "host.appendChild(backdrop);"
                    + "}"
                    + "}"
                    + "if(!root||!root.isConnected){"
                    + "root=document.getElementById('canales-watch-zapper');"
                    + "if(!root){"
                    + "root=document.createElement('aside');"
                    + "root.id='canales-watch-zapper';"
                    + "root.hidden=true;"
                    + "var panel=document.createElement('div');panel.className='cwz-panel';"
                    + "wheel=document.createElement('div');wheel.className='cwz-wheel';"
                    + "focusBar=document.createElement('div');focusBar.className='cwz-focus';"
                    + "list=document.createElement('div');list.className='cwz-list';"
                    + "for(var c=0;c<COPIES;c++){"
                    + "for(var i=0;i<CHANNELS.length;i++){"
                    + "(function(ch,idx,copy){"
                    + "var btn=document.createElement('button');btn.type='button';btn.className='cwz-item';"
                    + "btn.dataset.index=String(idx);btn.dataset.cursor=String(copy*CHANNELS.length+idx);"
                    + "var num=document.createElement('span');num.className='cwz-num';"
                    + "num.textContent=String(idx+1).padStart(2,'0');"
                    + "var txt=document.createElement('span');txt.className='cwz-text';"
                    + "var nm=document.createElement('span');nm.className='cwz-name';nm.textContent=ch.name;"
                    + "var tg=document.createElement('span');tg.className='cwz-tag';tg.textContent=ch.tag;"
                    + "txt.appendChild(nm);txt.appendChild(tg);"
                    + "btn.appendChild(num);btn.appendChild(txt);"
                    + "btn.addEventListener('click',function(){if(!drag.moved){selectCursor(Number(btn.dataset.cursor));commitZapper();}});"
                    + "list.appendChild(btn);"
                    + "})(CHANNELS[i],i,c);"
                    + "}"
                    + "}"
                    + "wheel.appendChild(focusBar);wheel.appendChild(list);panel.appendChild(wheel);root.appendChild(panel);"
                    + "bindWheel();host.appendChild(root);"
                    + "}else{"
                    + "wheel=root.querySelector('.cwz-wheel');focusBar=root.querySelector('.cwz-focus');list=root.querySelector('.cwz-list');"
                    + "}"
                    + "}"
                    + "return true;"
                    + "}"
                    + "function itemMetrics(){"
                    + "var first=list&&list.children[0];"
                    + "var second=list&&list.children[1];"
                    + "var h=first?first.offsetHeight:58;"
                    + "var step=second&&first?(second.offsetTop-first.offsetTop):(h+4);"
                    + "return{h:h||58,step:step||62};"
                    + "}"
                    + "function applyOffset(offset,animate){"
                    + "state.offset=offset;"
                    + "list.style.transition=animate?'transform 180ms cubic-bezier(0.22,1,0.36,1)':'none';"
                    + "list.style.transform='translateY('+offset+'px)';"
                    + "}"
                    + "function markSelected(cursor,idx){"
                    + "var ch=CHANNELS[idx]||CHANNELS[0];"
                    + "if(focusBar){focusBar.style.setProperty('--cwz-accent',ch.accent);}"
                    + "var items=list.children;"
                    + "for(var i=0;i<items.length;i++){"
                    + "var on=i===cursor;"
                    + "items[i].classList.toggle('is-selected',on);"
                    + "if(on){items[i].style.setProperty('--cwz-accent',ch.accent);}"
                    + "}"
                    + "}"
                    + "function position(animate){"
                    + "var items=list.children;"
                    + "var sel=items[state.cursor];"
                    + "if(!sel||!wheel){return;}"
                    + "var m=itemMetrics();"
                    + "if(focusBar){focusBar.style.setProperty('--cwz-item-h',m.h+'px');}"
                    + "var off=wheel.clientHeight/2-(sel.offsetTop+m.h/2);"
                    + "markSelected(state.cursor,state.index);"
                    + "applyOffset(off,animate);"
                    + "clearTimeout(state.recenterTimer);"
                    + "if(state.cursor<CHANNELS.length||state.cursor>=CHANNELS.length*2){"
                    + "state.recenterTimer=setTimeout(function(){"
                    + "state.cursor=CHANNELS.length+state.index;"
                    + "position(false);"
                    + "},animate?RECENTER_MS:0);"
                    + "}"
                    + "}"
                    + "function selectCursor(c){"
                    + "state.cursor=Math.max(0,Math.min(CHANNELS.length*COPIES-1,c));"
                    + "state.index=((state.cursor%CHANNELS.length)+CHANNELS.length)%CHANNELS.length;"
                    + "}"
                    + "function resetCommit(ms){"
                    + "clearTimeout(state.commitTimer);"
                    + "state.commitTimer=setTimeout(commitZapper,ms||COMMIT_MS);"
                    + "}"
                    + "function openZapper(){"
                    + "if(!ensureDom()){return false;}"
                    + "if(state.visible){resetCommit(COMMIT_MS);return true;}"
                    + "state.index=currentIndexFromUrl();"
                    + "state.cursor=CHANNELS.length+state.index;"
                    + "root.hidden=false;backdrop.hidden=false;surface.hidden=true;"
                    + "state.visible=true;"
                    + "notifyVisible(true);"
                    + "position(false);"
                    + "resetCommit(COMMIT_MS);"
                    + "return true;"
                    + "}"
                    + "function hideZapper(){"
                    + "clearTimeout(state.commitTimer);clearTimeout(state.recenterTimer);"
                    + "state.commitTimer=0;state.recenterTimer=0;drag.active=false;"
                    + "if(!state.visible){return;}"
                    + "state.visible=false;"
                    + "if(root){root.hidden=true;}"
                    + "if(backdrop){backdrop.hidden=true;}"
                    + "if(surface){surface.hidden=false;}"
                    + "notifyVisible(false);"
                    + "}"
                    + "function stepZapper(dir){"
                    + "var step=Number(dir)<0?-1:1;"
                    + "var was=state.visible;"
                    + "if(!openZapper()){return;}"
                    + "if(was){"
                    + "state.cursor+=step;"
                    + "state.index=(state.index+step+CHANNELS.length)%CHANNELS.length;"
                    + "position(true);"
                    + "}"
                    + "resetCommit(COMMIT_MS);"
                    + "}"
                    + "function commitZapper(){"
                    + "clearTimeout(state.commitTimer);state.commitTimer=0;"
                    + "if(!state.visible){return;}"
                    + "var ch=CHANNELS[state.index];"
                    + "var activeIdx=currentIndexFromUrl();"
                    + "hideZapper();"
                    + "if(!ch||state.index===activeIdx){return;}"
                    + "try{"
                    + "var host=document.body||document.documentElement;"
                    + "if(host&&!document.getElementById('canales-watch-loading')){"
                    + "var cov=document.createElement('div');"
                    + "cov.id='canales-watch-loading';"
                    + "cov.style.cssText='position:fixed;inset:0;z-index:2147483600;background:#000;color:#cbd5e1;display:flex;align-items:center;justify-content:center;font-family:system-ui,-apple-system,sans-serif;font-size:17px;font-weight:600;';"
                    + "cov.textContent='Cargando '+ch.name+'…';"
                    + "host.appendChild(cov);"
                    + "}"
                    + "}catch(e){}"
                    + "if(ch.vid){"
                    + "try{if(window.CanalesArgAndroid&&window.CanalesArgAndroid.openYouTubeWatch){window.CanalesArgAndroid.openYouTubeWatch(ch.vid);}}catch(e){}"
                    + "return;"
                    + "}"
                    + "try{if(window.CanalesArgAndroid&&window.CanalesArgAndroid.selectWatchChannel){window.CanalesArgAndroid.selectWatchChannel(ch.id);}}catch(e){}"
                    + "}"
                    + "function startDrag(y,target){"
                    + "if(!state.visible){return;}"
                    + "clearTimeout(state.commitTimer);clearTimeout(state.recenterTimer);"
                    + "drag.active=true;drag.startY=y;drag.startOffset=state.offset;drag.moved=false;drag.targetItem=target;"
                    + "}"
                    + "function moveDrag(y){"
                    + "if(!drag.active||!list||!wheel){return;}"
                    + "var dy=y-drag.startY;"
                    + "if(Math.abs(dy)>8){drag.moved=true;}"
                    + "var nextOff=drag.startOffset+dy;"
                    + "applyOffset(nextOff,false);"
                    + "var m=itemMetrics();"
                    + "var centerY=wheel.clientHeight/2-nextOff;"
                    + "var est=Math.round((centerY-m.h/2)/m.step);"
                    + "selectCursor(est);"
                    + "markSelected(state.cursor,state.index);"
                    + "}"
                    + "function endDrag(){"
                    + "if(!drag.active){return;}"
                    + "drag.active=false;"
                    + "if(!drag.moved&&drag.targetItem){"
                    + "selectCursor(Number(drag.targetItem.dataset.cursor));"
                    + "commitZapper();"
                    + "return;"
                    + "}"
                    + "position(true);"
                    + "resetCommit(DRAG_COMMIT_MS);"
                    + "}"
                    + "function bindWheel(){"
                    + "wheel.addEventListener('touchstart',function(e){if(e.touches&&e.touches[0]){startDrag(e.touches[0].clientY,e.target.closest('.cwz-item'));}},{passive:true});"
                    + "wheel.addEventListener('touchmove',function(e){if(drag.active&&e.touches&&e.touches[0]){e.preventDefault();moveDrag(e.touches[0].clientY);}},{passive:false});"
                    + "wheel.addEventListener('touchend',function(){endDrag();},{passive:true});"
                    + "wheel.addEventListener('touchcancel',function(){endDrag();},{passive:true});"
                    + "wheel.addEventListener('mousedown',function(e){if(e.button===0){e.preventDefault();startDrag(e.clientY,e.target.closest('.cwz-item'));}});"
                    + "window.addEventListener('mousemove',function(e){if(drag.active){moveDrag(e.clientY);}});"
                    + "window.addEventListener('mouseup',function(){endDrag();});"
                    + "wheel.addEventListener('wheel',function(e){"
                    + "e.preventDefault();"
                    + "state.wheelAcc+=e.deltaY;"
                    + "if(Math.abs(state.wheelAcc)>=40){"
                    + "stepZapper(state.wheelAcc>0?1:-1);"
                    + "state.wheelAcc=0;"
                    + "}"
                    + "},{passive:false});"
                    + "}"
                    + "window.CanalesArgZapperPaso=stepZapper;"
                    + "window.CanalesArgZapperEnter=commitZapper;"
                    + "window.CanalesArgCerrarZapper=hideZapper;"
                    + "ensureDom();"
                    + "setInterval(ensureDom,2000);"
                    + "})();";

    private static final long MAIN_RETRY_DELAY_MS = 4000;

    private WebView webView;
    private boolean fullscreenActive = false;
    private boolean recoveringRenderer = false;
    private volatile boolean zapperVisible = false;
    private volatile boolean watchMode = false;
    private String watchVideoId = "";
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
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                // YouTube tarda en disparar onPageFinished: se inyecta el modo
                // pantalla completa apenas hay DOM para no mostrar su interfaz.
                if (watchMode && newProgress >= 1 && webView != null) {
                    injectWatchScripts(webView, webView.getUrl());
                }
            }
        });
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String url = request.getUrl().toString();
                if (watchMode) {
                    return handleWatchModeNavigation(url);
                }
                return handleExternalUrl(url);
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (watchMode) {
                    return handleWatchModeNavigation(url);
                }
                return handleExternalUrl(url);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                if (watchMode) {
                    injectWatchScripts(view, url);
                }
            }

            @Override
            public void onPageStarted(WebView view, String url, android.graphics.Bitmap favicon) {
                if (watchMode) {
                    injectWatchScripts(view, url);
                }
            }

            @Override
            public void onPageCommitVisible(WebView view, String url) {
                if (watchMode) {
                    injectWatchScripts(view, url);
                }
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

                android.util.Log.w("CanalesArg", "Error al cargar " + request.getUrl()
                        + " (" + (error == null ? "?" : error.getErrorCode())
                        + " " + (error == null ? "?" : error.getDescription()) + ")");
                android.util.Log.w("CanalesArg", "Error al cargar la app, reintentando");
                uiHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        if (webView == null) {
                            return;
                        }
                        if (watchMode && watchVideoId != null && !watchVideoId.isEmpty()) {
                            // No se saca al usuario de pantalla completa: se reintenta el vivo.
                            webView.loadUrl("https://www.youtube.com/watch?v=" + watchVideoId
                                    + "&has_verified=1&autoplay=1&hl=es");
                        } else {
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
        if (watchMode && shouldSkipWatchClutter(uri)) {
            return new WebResourceResponse(
                    "application/json",
                    "utf-8",
                    200,
                    "OK",
                    new LinkedHashMap<String, String>(),
                    new ByteArrayInputStream(new byte[0]));
        }
        return interceptStreamRequest(uri);
    }

    private boolean shouldSkipWatchClutter(Uri uri) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (host == null) {
            return false;
        }
        String h = host.toLowerCase(java.util.Locale.US);
        if (h.contains("doubleclick.net")
                || h.contains("googlesyndication.com")
                || h.contains("googleadservices.com")) {
            return true;
        }
        if (path != null && (h.endsWith("youtube.com") || h.endsWith("youtubei.googleapis.com"))) {
            return path.startsWith("/youtubei/v1/next")
                    || path.startsWith("/youtubei/v1/guide")
                    || path.startsWith("/youtubei/v1/browse")
                    || path.startsWith("/youtubei/v1/live_chat")
                    || path.startsWith("/youtubei/v1/log_event")
                    || path.startsWith("/api/stats/")
                    || path.startsWith("/ptracking")
                    || path.startsWith("/pagead/");
        }
        return false;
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

    private boolean handleWatchModeNavigation(String url) {
        if (url == null) {
            return true;
        }

        if (url.startsWith(APP_BASE) || url.startsWith("file:///android_asset/")) {
            return false;
        }

        Uri uri = Uri.parse(url);
        String host = uri.getHost() == null ? "" : uri.getHost().toLowerCase();
        if (host.endsWith("youtube.com") || host.equals("youtu.be")
                || host.endsWith("google.com") || host.endsWith("googlevideo.com")) {
            String video = uri.getQueryParameter("v");
            if (video == null || video.equals(watchVideoId)) {
                return false;
            }
        }

        // Mientras se ve el vivo no se sale de la app por un clic accidental.
        return true;
    }

    // Abre el vivo público de YouTube en el WebView principal. Se usa para los
    // canales cuyo embed está bloqueado (por ejemplo Crónica).
    private void openYouTubeWatch(String videoId) {
        if (videoId == null || !videoId.matches("[A-Za-z0-9_-]{11}")) {
            return;
        }

        watchVideoId = videoId;
        watchMode = true;
        zapperVisible = false;
        setImmersiveFullscreen(true);

        android.util.Log.i("CanalesArg", "Abriendo vivo de YouTube: " + videoId);

        if (webView != null) {
            webView.setFocusable(true);
            webView.setFocusableInTouchMode(true);
            webView.requestFocus();
            webView.loadUrl("https://www.youtube.com/watch?v=" + videoId
                    + "&has_verified=1&autoplay=1&hl=es");
        }
    }

    private void injectWatchScripts(WebView view, String url) {
        if (view == null || url == null || !url.contains("youtube.com/watch")) {
            return;
        }
        String safeVid = watchVideoId == null ? "" : watchVideoId.replaceAll("[^A-Za-z0-9_-]", "");
        view.evaluateJavascript(
                "window.__canalesWatchVideoId='" + safeVid + "';" + WATCH_MODE_SCRIPT + WATCH_ZAPPER_SCRIPT,
                null);
    }

    private void exitYouTubeWatch() {
        watchMode = false;
        watchVideoId = "";
        if (webView != null) {
            webView.loadUrl(APP_BASE + "index.html");
        }
        setImmersiveFullscreen(false);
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
        public void openYouTubeWatch(final String videoId) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    MainActivity.this.openYouTubeWatch(videoId);
                }
            });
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

        @JavascriptInterface
        public void selectWatchChannel(final String channelId) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (channelId == null || channelId.isEmpty()) {
                        return;
                    }
                    if ("cronica".equals(channelId)) {
                        MainActivity.this.openYouTubeWatch("hw4uHyct4vg");
                        return;
                    }
                    if ("a24".equals(channelId)) {
                        MainActivity.this.openYouTubeWatch("ArKbAx1K-2U");
                        return;
                    }
                    watchMode = false;
                    watchVideoId = "";
                    zapperVisible = false;
                    setImmersiveFullscreen(true);
                    if (webView != null) {
                        webView.loadUrl(APP_BASE + "index.html?channel="
                                + Uri.encode(channelId));
                    }
                }
            });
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
        if (watchMode) {
            int keyCode = event.getKeyCode();
            if (keyCode == KeyEvent.KEYCODE_DPAD_UP
                    || keyCode == KeyEvent.KEYCODE_DPAD_DOWN
                    || keyCode == KeyEvent.KEYCODE_CHANNEL_UP
                    || keyCode == KeyEvent.KEYCODE_CHANNEL_DOWN) {
                if (event.getAction() == KeyEvent.ACTION_DOWN && event.getRepeatCount() == 0) {
                    int step = (keyCode == KeyEvent.KEYCODE_DPAD_UP
                            || keyCode == KeyEvent.KEYCODE_CHANNEL_UP) ? -1 : 1;
                    stepZapper(step);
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
            // Dejamos que el resto de teclas sigan su curso (BACK lo maneja onBackPressed).
        }

        if (fullscreenActive && !watchMode) {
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

        if (watchMode) {
            exitYouTubeWatch();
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
