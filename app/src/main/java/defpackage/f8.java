package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f8 {
    public static volatile String y;
    public static volatile Object z = k21.R;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final String n;
    public final boolean o;
    public final boolean p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final boolean u;
    public final boolean v;
    public final int w;
    public final int x;

    public /* synthetic */ f8() {
        this(true, true, true, true, false, false, "block", "external", true, false, false, false, false, "", true, false, 0, 0, 6, 9, true, true, 30, 3);
    }

    public final void a(WebView webView) {
        xv1.f(webView, "wv");
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(this.c);
        settings.setDomStorageEnabled(this.d);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setGeolocationEnabled(false);
        String str = this.g;
        settings.setSupportMultipleWindows(!xv1.a(str, "block"));
        settings.setJavaScriptCanOpenWindowsAutomatically((xv1.a(str, "block") || this.i) ? false : true);
        settings.setMixedContentMode(this.m ? 2 : 1);
        settings.setMediaPlaybackRequiresUserGesture(!this.f);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setBuiltInZoomControls(false);
        if (Build.VERSION.SDK_INT >= 26) {
            settings.setSafeBrowsingEnabled(this.o);
        }
        if (this.p) {
            settings.setCacheMode(2);
        }
        String str2 = this.n;
        if (!c24.J(str2)) {
            if (str2.equals("nowv")) {
                String userAgentString = settings.getUserAgentString();
                xv1.e(userAgentString, "getUserAgentString(...)");
                settings.setUserAgentString(cd2.r("\\s?Version/\\d+(\\.\\d+)*", "compile(...)", k24.q(userAgentString, "; wv)", ")", false), "", "replaceAll(...)"));
            } else {
                settings.setUserAgentString(str2);
            }
        }
        try {
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, this.e);
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public final boolean b(boolean z2) {
        return z2 || !this.i;
    }

    public final void c(Context context, Uri uri, boolean z2, df1 df1Var) {
        Object objA;
        Object objA2;
        String stringExtra;
        Uri uri2;
        String scheme = uri.getScheme();
        if (scheme != null) {
            String lowerCase = scheme.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            if ((lowerCase.equals("intent") || lowerCase.equals("market")) && this.j && b(z2)) {
                try {
                    objA = lowerCase.equals("intent") ? Intent.parseUri(uri.toString(), 1) : new Intent("android.intent.action.VIEW", uri);
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                if (objA instanceof dm3) {
                    objA = null;
                }
                Intent intent = (Intent) objA;
                if (intent == null) {
                    return;
                }
                intent.addCategory("android.intent.category.BROWSABLE");
                intent.setComponent(null);
                intent.setSelector(null);
                intent.addFlags(268435456);
                if (xv1.a(intent.getPackage(), context.getPackageName())) {
                    return;
                }
                try {
                    context.startActivity(intent);
                    objA2 = pu4.a;
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                if (!(objA2 instanceof dm3) || (stringExtra = intent.getStringExtra("browser_fallback_url")) == null || (uri2 = Uri.parse(stringExtra)) == null) {
                    return;
                }
                Object obj = xv1.a(uri2.getScheme(), "https") ? uri2 : null;
                if (obj != null) {
                    df1Var.invoke(obj);
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8)) {
            return false;
        }
        f8 f8Var = (f8) obj;
        return this.a == f8Var.a && this.b == f8Var.b && this.c == f8Var.c && this.d == f8Var.d && this.e == f8Var.e && this.f == f8Var.f && xv1.a(this.g, f8Var.g) && xv1.a(this.h, f8Var.h) && this.i == f8Var.i && this.j == f8Var.j && this.k == f8Var.k && this.l == f8Var.l && this.m == f8Var.m && xv1.a(this.n, f8Var.n) && this.o == f8Var.o && this.p == f8Var.p && this.q == f8Var.q && this.r == f8Var.r && this.s == f8Var.s && this.t == f8Var.t && this.u == f8Var.u && this.v == f8Var.v && this.w == f8Var.w && this.x == f8Var.x;
    }

    public final int hashCode() {
        return Integer.hashCode(this.x) + cd2.e(this.w, cd2.g(cd2.g(cd2.e(this.t, cd2.e(this.s, cd2.e(this.r, cd2.e(this.q, cd2.g(cd2.g(sc0.c(cd2.g(cd2.g(cd2.g(cd2.g(cd2.g(sc0.c(sc0.c(cd2.g(cd2.g(cd2.g(cd2.g(cd2.g(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31), 31), 31), 31), 31, this.u), 31, this.v), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdWebPolicy(phone=");
        sb.append(this.a);
        sb.append(", tv=");
        sb.append(this.b);
        sb.append(", javaScript=");
        sb.append(this.c);
        sb.append(", storage=");
        sb.append(this.d);
        sb.append(", thirdPartyCookies=");
        sb.append(this.e);
        sb.append(", autoplay=");
        sb.append(this.f);
        sb.append(", popups=");
        sc0.u(sb, this.g, ", clicks=", this.h, ", needGesture=");
        sb.append(this.i);
        sb.append(", appLinks=");
        sb.append(this.j);
        sb.append(", downloads=");
        sb.append(this.k);
        sb.append(", fullscreenVideo=");
        sb.append(this.l);
        sb.append(", mixedContent=");
        sb.append(this.m);
        sb.append(", userAgent=");
        sb.append(this.n);
        sb.append(", safeBrowsing=");
        sb.append(this.o);
        sb.append(", noCache=");
        sb.append(this.p);
        sb.append(", maxPerDay=");
        sc0.t(sb, this.q, ", minGapMin=", this.r, ", noFillS=");
        sc0.t(sb, this.s, ", gateMaxS=", this.t, ", middle=");
        sb.append(this.u);
        sb.append(", bottom=");
        sb.append(this.v);
        sb.append(", fillWaitS=");
        sb.append(this.w);
        sb.append(", retryEmptyMin=");
        sb.append(this.x);
        sb.append(")");
        return sb.toString();
    }

    public f8(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str, String str2, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str3, boolean z13, boolean z14, int i, int i2, int i3, int i4, boolean z15, boolean z16, int i5, int i6) {
        xv1.f(str, "popups");
        xv1.f(str2, "clicks");
        this.a = z2;
        this.b = z3;
        this.c = z4;
        this.d = z5;
        this.e = z6;
        this.f = z7;
        this.g = str;
        this.h = str2;
        this.i = z8;
        this.j = z9;
        this.k = z10;
        this.l = z11;
        this.m = z12;
        this.n = str3;
        this.o = z13;
        this.p = z14;
        this.q = i;
        this.r = i2;
        this.s = i3;
        this.t = i4;
        this.u = z15;
        this.v = z16;
        this.w = i5;
        this.x = i6;
    }
}
