package defpackage;

import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.clipbox.player.R;
import org.clipbox.player.ui.AdPageActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q6 {
    public static volatile long r;
    public final zc a;
    public final boolean b;
    public final boolean c;
    public final LinearLayout d;
    public final WebView e;
    public final j6 f;
    public boolean g;
    public u02 h;
    public final f8 i;
    public boolean j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final d6 o;
    public final e6 p;
    public final Rect q;

    public q6(zc zcVar, String str, boolean z, boolean z2) {
        this.a = zcVar;
        this.b = z;
        this.c = z2;
        SystemClock.uptimeMillis();
        String str2 = f8.y;
        f8 f8VarF = d26.f(zcVar, e8.BANNER);
        this.i = f8VarF;
        WebView webView = new WebView(zcVar);
        this.e = webView;
        int i = 0;
        webView.addOnAttachStateChangeListener(new i6(this, i));
        LinearLayout linearLayout = new LinearLayout(zcVar);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setPadding(0, e(z ? 24 : 20), 0, e(z ? 40 : 24));
        this.d = linearLayout;
        TextView textView = new TextView(zcVar);
        textView.setText(R.string.ad_label);
        textView.setTextColor(-2130706433);
        textView.setTextSize(z ? 12.0f : 11.0f);
        textView.setLetterSpacing(0.08f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = e(6);
        linearLayout.addView(textView, layoutParams);
        j6 j6Var = new j6(this, zcVar);
        j6Var.setBackgroundColor(352321535);
        j6Var.setOutlineProvider(new k6(this, i));
        j6Var.setClipToOutline(true);
        this.f = j6Var;
        j6Var.addView(webView, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMarginStart(e(16));
        layoutParams2.setMarginEnd(e(16));
        linearLayout.addView(j6Var, layoutParams2);
        linearLayout.setAlpha(0.0f);
        j6Var.setFocusable(false);
        webView.setBackgroundColor(0);
        f8VarF.a(webView);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setDownloadListener(new f6(this, i));
        webView.setWebChromeClient(new m6(this, i));
        webView.setWebViewClient(new p6(this, i));
        webView.setFocusable(false);
        webView.setFocusableInTouchMode(false);
        webView.loadUrl(str);
        this.n = true;
        this.o = new d6(this, i);
        this.p = new e6(this, 0);
        this.q = new Rect();
    }

    public static final void a(q6 q6Var, Uri uri) {
        if (xv1.a(uri.getScheme(), "https") || xv1.a(uri.getScheme(), "http")) {
            if (!q6Var.b && !xv1.a(q6Var.i.h, "inapp")) {
                q6Var.f(uri);
                return;
            }
            q6Var.k = 0L;
            q6Var.l = true;
            int i = AdPageActivity.D0;
            c26.b(q6Var.a, uri);
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [bf1, u02] */
    public static final void b(q6 q6Var) {
        if (q6Var.g) {
            return;
        }
        q6Var.g = true;
        r = (((long) q6Var.i.x) * 60000) + SystemClock.elapsedRealtime();
        q6Var.d.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = q6Var.d.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = 0;
            q6Var.d.setLayoutParams(layoutParams);
        }
        ?? r6 = q6Var.h;
        if (r6 != 0) {
            r6.invoke();
        }
    }

    public final void c(ViewGroup viewGroup) {
        xv1.f(viewGroup, "host");
        LinearLayout linearLayout = this.d;
        if (linearLayout.getParent() == viewGroup) {
            return;
        }
        ViewParent parent = linearLayout.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            viewGroup2.removeView(linearLayout);
        }
        viewGroup.addView(linearLayout, new ViewGroup.LayoutParams(-1, -2));
    }

    public final void d() {
        WebView webView = this.e;
        LinearLayout linearLayout = this.d;
        try {
            ViewParent parent = linearLayout.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(linearLayout);
            }
            webView.stopLoading();
            webView.destroy();
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public final int e(int i) {
        return (int) (i * this.a.getResources().getDisplayMetrics().density);
    }

    public final void f(Uri uri) {
        try {
            this.a.startActivity(new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE"));
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public final void g(boolean z) {
        if (z == this.n) {
            return;
        }
        this.n = z;
        WebView webView = this.e;
        try {
            if (z) {
                webView.onResume();
            } else {
                webView.onPause();
            }
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public final void h() {
        WebView webView = this.e;
        boolean z = false;
        boolean z2 = webView.isAttachedToWindow() && this.d.getVisibility() == 0 && webView.getGlobalVisibleRect(this.q);
        if (!this.m && !this.g && (z2 || !this.j)) {
            z = true;
        }
        g(z);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    public final boolean i() {
        boolean z;
        zc zcVar = this.a;
        if (!this.g && mj3.d(zcVar).T && !j93.a.A(zcVar)) {
            boolean z2 = this.c;
            String str = f8.y;
            f8 f8VarF = d26.f(zcVar, e8.BANNER);
            if (c96.c(zcVar) ? f8VarF.b : f8VarF.a) {
                if (z2 ? f8VarF.u : f8VarF.v) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }
}
