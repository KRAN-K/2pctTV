package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bn3 extends WebViewClient {
    public final /* synthetic */ th3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ bf1 d;
    public final /* synthetic */ yh3 e;

    public bn3(th3 th3Var, boolean z, Activity activity, bf1 bf1Var, yh3 yh3Var) {
        this.a = th3Var;
        this.b = z;
        this.c = activity;
        this.d = bf1Var;
        this.e = yh3Var;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.a.R = true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest != null ? webResourceRequest.getUrl() : null;
        if (url == null) {
            return true;
        }
        boolean z = this.b;
        Activity activity = this.c;
        if (z) {
            try {
                k9 k9Var = (k9) this.e.R;
                if (k9Var != null) {
                    k9Var.dismiss();
                }
            } catch (Throwable th) {
                o56.a(th);
            }
            String host = url.getHost();
            if (host == null) {
                host = "";
            }
            String strS = c24.S(host, "www.");
            if (strS.equals("t.me") || k24.m(strS, "telegram.me", false) || k24.m(strS, "telegram.org", false)) {
                strS = "Telegram";
            } else if (k24.m(strS, "signal.group", false) || k24.m(strS, "signal.me", false)) {
                strS = "Signal";
            } else if (c24.w(strS, "discord", false)) {
                strS = "Discord";
            } else if (c24.w(strS, "whatsapp", false)) {
                strS = "WhatsApp";
            } else if (c24.J(strS)) {
                strS = url.toString();
                xv1.e(strS, "toString(...)");
            }
            String string = url.toString();
            xv1.e(string, "toString(...)");
            if (oi1.q(activity, strS, string, this.d)) {
                return true;
            }
        }
        String string2 = url.toString();
        xv1.e(string2, "toString(...)");
        String string3 = c24.p0(string2).toString();
        if (string3.length() == 0) {
            return true;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string3));
            intent.addFlags(268435456);
            activity.startActivity(intent);
            return true;
        } catch (Throwable th2) {
            o56.a(th2);
            return true;
        }
    }
}
