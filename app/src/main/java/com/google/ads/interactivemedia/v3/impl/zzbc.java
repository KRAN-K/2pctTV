package com.google.ads.interactivemedia.v3.impl;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Handler;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.internal.zzen;
import com.google.ads.interactivemedia.v3.internal.zzeo;
import com.google.ads.interactivemedia.v3.internal.zzqk;
import defpackage.bd6;
import defpackage.cd2;
import defpackage.o35;
import defpackage.sc0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"SetJavaScriptEnabled", "NewApi"})
public final class zzbc {
    private WebView zza;
    private final Handler zzb;
    private final Uri zzc;
    private zzaz zzd;
    private zzen zze = new zzen();

    private zzbc(Handler handler, WebView webView, Uri uri) {
        this.zzb = handler;
        this.zza = webView;
        this.zzc = uri;
    }

    public static zzbc zzb(Handler handler, WebView webView, Uri uri) {
        zzbc zzbcVar = new zzbc(handler, webView, uri);
        webView.setBackgroundColor(0);
        webView.getSettings().setMixedContentMode(0);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        if (bd6.d("WEB_MESSAGE_LISTENER")) {
            Uri uri2 = zzbcVar.zzc;
            String strF = sc0.f(uri2.getScheme(), "://", uri2.getHost());
            if (uri2.getPort() != -1) {
                strF = cd2.m(uri2.getPort(), strF, ":");
            }
            o35.b(zzbcVar.zza, "androidWebViewCompatSender", zzqk.zzm(strF), new zzay(zzbcVar));
        }
        webView.setWebViewClient(new zzbb(zzbcVar));
        webView.setWebChromeClient(new WebChromeClient());
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        cookieManager.setAcceptThirdPartyCookies(webView, true);
        return zzbcVar;
    }

    public final WebView zza() {
        return this.zza;
    }

    public final void zzc() {
        this.zzb.post(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzaw
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd();
            }
        });
    }

    public final /* synthetic */ void zzd() {
        WebView webView = this.zza;
        if (webView != null) {
            webView.destroy();
            this.zza = null;
        }
        this.zzd = null;
        this.zze = null;
    }

    public final /* synthetic */ void zze(JavaScriptMessage javaScriptMessage) {
        zzen zzenVar;
        if (this.zza == null || (zzenVar = this.zze) == null) {
            zzeo.zzd("Attempted to send bridge message after cleanup: ".concat(javaScriptMessage.toString()));
            return;
        }
        String strZzc = zzenVar.zzc(javaScriptMessage);
        zzeo.zzc("Sending Javascript msg: " + javaScriptMessage.toString() + "; URL: " + strZzc);
        WebView webView = this.zza;
        if (webView == null) {
            zzeo.zzd("WebView not available at evaluateJavascript");
            return;
        }
        try {
            webView.evaluateJavascript(strZzc, null);
        } catch (IllegalStateException unused) {
            this.zza.loadUrl(strZzc);
        }
    }

    public final void zzf(String str) {
        WebView webView = this.zza;
        if (webView == null) {
            zzeo.zza("WebView not available at loadHostPage");
        } else {
            webView.loadUrl(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    public final void zzg(String str, String str2) {
        JavaScriptMessage javaScriptMessageZza;
        zzen zzenVar = this.zze;
        if (zzenVar == null) {
            zzeo.zzd("Received JS Message after JavaScriptWebView destroyed");
            return;
        }
        try {
            int iHashCode = str2.hashCode();
            if (iHashCode != 48) {
                if (iHashCode == 52 && str2.equals("4")) {
                    javaScriptMessageZza = zzenVar.zzb(str);
                } else {
                    javaScriptMessageZza = null;
                }
            } else if (str2.equals("0")) {
                javaScriptMessageZza = zzenVar.zza(str);
            } else {
                javaScriptMessageZza = null;
            }
            zzeo.zzc("Received Javascript msg: ".concat(String.valueOf(javaScriptMessageZza)));
            zzaz zzazVar = this.zzd;
            if (zzazVar == null) {
                zzeo.zzd("Received JS Message after destroyed.");
            } else {
                zzazVar.zzl(javaScriptMessageZza);
            }
        } catch (IllegalArgumentException unused) {
            zzeo.zzd("Invalid internal message. Make sure the Google IMA SDK library is up to date. Message: " + str + ", Message Type: " + str2);
        } catch (Exception e) {
            zzeo.zzb("Invalid internal message. Message could not be be parsed: " + str + ", Message Type: " + str2, e);
        }
    }

    public final void zzh(zzaz zzazVar) {
        this.zzd = zzazVar;
    }

    public final void zzi(final JavaScriptMessage javaScriptMessage) {
        this.zzb.post(new Runnable() { // from class: com.google.ads.interactivemedia.v3.impl.zzax
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zze(javaScriptMessage);
            }
        });
    }
}
