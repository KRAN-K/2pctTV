package defpackage;

import android.app.Dialog;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.ui.DefaultTimeBar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.ui.AdPageActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v7 {
    public FrameLayout A;
    public int B;
    public float C;
    public int D;
    public final f8 E;
    public View F;
    public WebChromeClient.CustomViewCallback G;
    public boolean H;
    public final long I;
    public long J;
    public boolean K;
    public long L;
    public long M;
    public final s4 N;
    public final Handler O;
    public final PlayerActivity a;
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;
    public final bf1 f;
    public final f23 g;
    public final f23 h;
    public Dialog i;
    public TextView j;
    public boolean k;
    public final String l;
    public WebView m;
    public boolean n;
    public boolean o;
    public boolean p;
    public long q;
    public r7 r;
    public TextView s;
    public LinearLayout t;
    public long u;
    public boolean v;
    public boolean w;
    public int x;
    public final ArrayList y;
    public LinearLayout z;

    public v7(PlayerActivity playerActivity, String str, int i, int i2, boolean z, b33 b33Var, f23 f23Var, f23 f23Var2) {
        Object objA;
        this.a = playerActivity;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = b33Var;
        this.g = f23Var;
        this.h = f23Var2;
        try {
            String host = Uri.parse(str).getHost();
            if (host != null) {
                objA = host.toLowerCase(Locale.ROOT);
                xv1.e(objA, "toLowerCase(...)");
            } else {
                objA = null;
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        this.l = (String) (objA instanceof dm3 ? null : objA);
        this.y = new ArrayList();
        String str2 = f8.y;
        this.E = d26.f(this.a, e8.POPUP);
        SystemClock.elapsedRealtime();
        this.I = SystemClock.uptimeMillis();
        this.N = new s4(this, 1);
        this.O = new Handler(Looper.getMainLooper());
    }

    public static final void a(v7 v7Var, Uri uri, boolean z) {
        if (v7Var.e) {
            v7Var.i(uri);
            return;
        }
        if (!z) {
            v7Var.h(uri);
            return;
        }
        WebView webView = v7Var.m;
        if (webView != null) {
            webView.loadUrl(uri.toString());
        }
    }

    public static final void j(v7 v7Var, ta0 ta0Var, TextView textView, ImageView imageView, yh3 yh3Var, FrameLayout frameLayout, FrameLayout frameLayout2) {
        if (v7Var.H) {
            return;
        }
        boolean z = v7Var.p;
        if (!z || !v7Var.o) {
            if (z) {
                if (!ta0Var.isIndeterminate()) {
                    ta0Var.setVisibility(4);
                    ta0Var.setIndeterminate(true);
                    ta0Var.setVisibility(0);
                }
                textView.setVisibility(8);
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        if (v7Var.n) {
            return;
        }
        v7Var.n = true;
        ta0Var.setVisibility(8);
        textView.setVisibility(8);
        imageView.setVisibility(0);
        if (v7Var.e) {
            Object obj = yh3Var.R;
            if (obj == null || ((View) obj).isFocused() || !frameLayout.hasFocus()) {
                frameLayout2.requestFocus();
            }
        }
    }

    public static final void k(final v7 v7Var, final long j, final long j2, final ta0 ta0Var, final TextView textView, final FrameLayout frameLayout, final ImageView imageView, final yh3 yh3Var, final FrameLayout frameLayout2) {
        if (v7Var.H) {
            return;
        }
        long jUptimeMillis = j - (SystemClock.uptimeMillis() - j2);
        if (jUptimeMillis <= 0) {
            v7Var.p = true;
            j(v7Var, ta0Var, textView, imageView, yh3Var, frameLayout, frameLayout2);
        } else {
            long j3 = 1000;
            ta0Var.a((int) (j3 - ((jUptimeMillis * j3) / (j >= 1 ? j : 1L))));
            textView.setText(String.valueOf((jUptimeMillis + ((long) 999)) / j3));
            frameLayout.postDelayed(new Runnable() { // from class: i7
                @Override // java.lang.Runnable
                public final void run() {
                    v7 v7Var2 = this.R;
                    xv1.f(v7Var2, "this$0");
                    ta0 ta0Var2 = ta0Var;
                    xv1.f(ta0Var2, "$ring");
                    TextView textView2 = textView;
                    xv1.f(textView2, "$count");
                    FrameLayout frameLayout3 = frameLayout;
                    xv1.f(frameLayout3, "$root");
                    ImageView imageView2 = imageView;
                    xv1.f(imageView2, "$x");
                    yh3 yh3Var2 = yh3Var;
                    xv1.f(yh3Var2, "$vipPill");
                    FrameLayout frameLayout4 = frameLayout2;
                    xv1.f(frameLayout4, "$closeBox");
                    v7.k(v7Var2, j, j2, ta0Var2, textView2, frameLayout3, imageView2, yh3Var2, frameLayout4);
                }
            }, 100L);
        }
    }

    public static final void l(final v7 v7Var, final TextView textView) {
        boolean z = v7Var.H;
        Handler handler = v7Var.O;
        if (z) {
            return;
        }
        if (v7Var.J == 0) {
            final int i = 1;
            handler.postDelayed(new Runnable(v7Var) { // from class: e7
                public final /* synthetic */ v7 S;

                {
                    this.S = v7Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            v7 v7Var2 = this.S;
                            xv1.f(v7Var2, "this$0");
                            TextView textView2 = textView;
                            xv1.f(textView2, "$label");
                            v7.l(v7Var2, textView2);
                            break;
                        default:
                            v7 v7Var3 = this.S;
                            xv1.f(v7Var3, "this$0");
                            TextView textView3 = textView;
                            xv1.f(textView3, "$label");
                            v7.l(v7Var3, textView3);
                            break;
                    }
                }
            }, 250L);
            return;
        }
        textView.setVisibility(0);
        long j = (v7Var.L + ((long) 999)) / ((long) 1000);
        if (j < 0) {
            j = 0;
        }
        textView.setText(v7Var.a.getString(R.string.ad_autoclose_fmt, Integer.valueOf((int) j)));
        if (j > 0) {
            final int i2 = 0;
            handler.postDelayed(new Runnable(v7Var) { // from class: e7
                public final /* synthetic */ v7 S;

                {
                    this.S = v7Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            v7 v7Var2 = this.S;
                            xv1.f(v7Var2, "this$0");
                            TextView textView2 = textView;
                            xv1.f(textView2, "$label");
                            v7.l(v7Var2, textView2);
                            break;
                        default:
                            v7 v7Var3 = this.S;
                            xv1.f(v7Var3, "this$0");
                            TextView textView3 = textView;
                            xv1.f(textView3, "$label");
                            v7.l(v7Var3, textView3);
                            break;
                    }
                }
            }, 250L);
        }
    }

    public static final void m(final v7 v7Var, final WebView webView, final View view) {
        boolean z = v7Var.H;
        PlayerActivity playerActivity = v7Var.a;
        f8 f8Var = v7Var.E;
        long j = v7Var.I;
        if (z || v7Var.m != webView) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (v7Var.o) {
            if (v7Var.K) {
                return;
            }
            if (jUptimeMillis - j > 20000) {
                playerActivity.runOnUiThread(new f7(v7Var, 0));
                return;
            }
            final int i = 0;
            webView.evaluateJavascript("(function(){var vw=innerWidth,vh=innerHeight;if(!vw||!vh)return '';var els=document.querySelectorAll('html *');\n            for(var i=0;i<els.length;i++){var e=els[i];if(e.closest&&e.closest('.rest'))continue;\n            var t=e.tagName;if(t==='BODY'||t==='HEAD'||t==='SCRIPT'||t==='STYLE'||t==='LINK'||t==='META'||t==='NOSCRIPT'||t==='TITLE')continue;\n            var r=e.getBoundingClientRect();if(r.width<2||r.height<2||r.width<vw*0.3||r.height<vh*0.2)continue;\n            var s=getComputedStyle(e);if(s.visibility==='hidden'||s.display==='none'||parseFloat(s.opacity)<0.1)continue;\n            return t+' '+Math.round(r.width)+'x'+Math.round(r.height);}return '';})()", new ValueCallback(v7Var) { // from class: g7
                public final /* synthetic */ v7 b;

                {
                    this.b = v7Var;
                }

                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    String strQ0;
                    int i2 = i;
                    v7 v7Var2 = this.b;
                    int i3 = 1;
                    String str = (String) obj;
                    switch (i2) {
                        case 0:
                            xv1.f(v7Var2, "this$0");
                            strQ0 = str != null ? c24.q0(str, '\"') : null;
                            if ((strQ0 != null ? strQ0 : "").length() > 0) {
                                v7Var2.g();
                                v7Var2.b();
                            }
                            break;
                        default:
                            xv1.f(v7Var2, "this$0");
                            strQ0 = str != null ? c24.q0(str, '\"') : null;
                            String str2 = strQ0 != null ? strQ0 : "";
                            if (str2.length() > 0) {
                                v7Var2.a.runOnUiThread(new g(v7Var2, cd2.p("ad on screen (", str2, ")"), i3));
                                v7Var2.b();
                            }
                            break;
                    }
                }
            });
            view.postDelayed(new Runnable(v7Var) { // from class: h7
                public final /* synthetic */ v7 S;

                {
                    this.S = v7Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            v7 v7Var2 = this.S;
                            xv1.f(v7Var2, "this$0");
                            View view2 = view;
                            xv1.f(view2, "$root");
                            v7.m(v7Var2, webView, view2);
                            break;
                        case 1:
                            v7 v7Var3 = this.S;
                            xv1.f(v7Var3, "this$0");
                            View view3 = view;
                            xv1.f(view3, "$root");
                            v7.m(v7Var3, webView, view3);
                            break;
                        default:
                            v7 v7Var4 = this.S;
                            xv1.f(v7Var4, "this$0");
                            View view4 = view;
                            xv1.f(view4, "$root");
                            v7.m(v7Var4, webView, view4);
                            break;
                    }
                }
            }, 250L);
            return;
        }
        long j2 = v7Var.q;
        if (j2 > 0 && jUptimeMillis - j2 > ((long) f8Var.s) * 1000) {
            playerActivity.runOnUiThread(new g(v7Var, "no ad came", 1));
        } else {
            if (jUptimeMillis - j > ((long) f8Var.t) * 1000) {
                playerActivity.runOnUiThread(new g(v7Var, "waited long enough", 1));
                final int i2 = 1;
                view.postDelayed(new Runnable(v7Var) { // from class: h7
                    public final /* synthetic */ v7 S;

                    {
                        this.S = v7Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                v7 v7Var2 = this.S;
                                xv1.f(v7Var2, "this$0");
                                View view2 = view;
                                xv1.f(view2, "$root");
                                v7.m(v7Var2, webView, view2);
                                break;
                            case 1:
                                v7 v7Var3 = this.S;
                                xv1.f(v7Var3, "this$0");
                                View view3 = view;
                                xv1.f(view3, "$root");
                                v7.m(v7Var3, webView, view3);
                                break;
                            default:
                                v7 v7Var4 = this.S;
                                xv1.f(v7Var4, "this$0");
                                View view4 = view;
                                xv1.f(view4, "$root");
                                v7.m(v7Var4, webView, view4);
                                break;
                        }
                    }
                }, 250L);
                return;
            }
            final int i3 = 1;
            webView.evaluateJavascript("(function(){var vw=innerWidth,vh=innerHeight;if(!vw||!vh)return '';var els=document.querySelectorAll('html *');\n            for(var i=0;i<els.length;i++){var e=els[i];if(e.closest&&e.closest('.rest'))continue;\n            var t=e.tagName;if(t==='BODY'||t==='HEAD'||t==='SCRIPT'||t==='STYLE'||t==='LINK'||t==='META'||t==='NOSCRIPT'||t==='TITLE')continue;\n            var r=e.getBoundingClientRect();if(r.width<2||r.height<2||r.width<vw*0.3||r.height<vh*0.2)continue;\n            var s=getComputedStyle(e);if(s.visibility==='hidden'||s.display==='none'||parseFloat(s.opacity)<0.1)continue;\n            return t+' '+Math.round(r.width)+'x'+Math.round(r.height);}return '';})()", new ValueCallback(v7Var) { // from class: g7
                public final /* synthetic */ v7 b;

                {
                    this.b = v7Var;
                }

                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    String strQ0;
                    int i4 = i3;
                    v7 v7Var2 = this.b;
                    int i5 = 1;
                    String str = (String) obj;
                    switch (i4) {
                        case 0:
                            xv1.f(v7Var2, "this$0");
                            strQ0 = str != null ? c24.q0(str, '\"') : null;
                            if ((strQ0 != null ? strQ0 : "").length() > 0) {
                                v7Var2.g();
                                v7Var2.b();
                            }
                            break;
                        default:
                            xv1.f(v7Var2, "this$0");
                            strQ0 = str != null ? c24.q0(str, '\"') : null;
                            String str2 = strQ0 != null ? strQ0 : "";
                            if (str2.length() > 0) {
                                v7Var2.a.runOnUiThread(new g(v7Var2, cd2.p("ad on screen (", str2, ")"), i5));
                                v7Var2.b();
                            }
                            break;
                    }
                }
            });
            final int i4 = 2;
            view.postDelayed(new Runnable(v7Var) { // from class: h7
                public final /* synthetic */ v7 S;

                {
                    this.S = v7Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i4) {
                        case 0:
                            v7 v7Var2 = this.S;
                            xv1.f(v7Var2, "this$0");
                            View view2 = view;
                            xv1.f(view2, "$root");
                            v7.m(v7Var2, webView, view2);
                            break;
                        case 1:
                            v7 v7Var3 = this.S;
                            xv1.f(v7Var3, "this$0");
                            View view3 = view;
                            xv1.f(view3, "$root");
                            v7.m(v7Var3, webView, view3);
                            break;
                        default:
                            v7 v7Var4 = this.S;
                            xv1.f(v7Var4, "this$0");
                            View view4 = view;
                            xv1.f(view4, "$root");
                            v7.m(v7Var4, webView, view4);
                            break;
                    }
                }
            }, 100L);
        }
    }

    public final void b() {
        g();
        c(true);
        if (!this.w) {
            this.w = true;
            try {
                WebView webView = this.m;
                if (webView != null) {
                    webView.evaluateJavascript("try{window.cbShow&&window.cbShow()}catch(e){}", null);
                }
            } catch (Throwable th) {
                o56.a(th);
            }
        }
        LinearLayout linearLayout = this.t;
        if (linearLayout == null || linearLayout.getVisibility() == 0 || this.H) {
            return;
        }
        linearLayout.setAlpha(0.0f);
        linearLayout.setVisibility(0);
        linearLayout.animate().alpha(1.0f).setDuration(200L).start();
    }

    public final void c(boolean z) {
        int i = this.d;
        if (i <= 0 || this.H) {
            return;
        }
        if (z) {
            if (this.K) {
                return;
            } else {
                this.K = true;
            }
        } else if (this.J != 0) {
            return;
        }
        Handler handler = this.O;
        s4 s4Var = this.N;
        handler.removeCallbacks(s4Var);
        long j = ((long) i) * 1000;
        this.J = SystemClock.uptimeMillis() + j;
        this.L = j;
        this.M = SystemClock.uptimeMillis();
        handler.postDelayed(s4Var, 250L);
    }

    public final void d(boolean z) {
        if (this.H) {
            return;
        }
        if (this.n || z) {
            this.H = true;
            this.O.removeCallbacksAndMessages(null);
            try {
                Dialog dialog = this.i;
                if (dialog != null) {
                    dialog.dismiss();
                }
            } catch (Throwable th) {
                o56.a(th);
            }
            this.i = null;
            try {
                WebView webView = this.m;
                if (webView != null) {
                    webView.stopLoading();
                }
                WebView webView2 = this.m;
                ViewParent parent = webView2 != null ? webView2.getParent() : null;
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(this.m);
                }
                WebView webView3 = this.m;
                if (webView3 != null) {
                    webView3.destroy();
                }
            } catch (Throwable th2) {
                o56.a(th2);
            }
            this.m = null;
            this.g.invoke();
        }
    }

    public final void e(final WebView webView, int i) {
        Object next;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        if (this.H || this.m != webView || i != this.x || this.B == i) {
            return;
        }
        this.B = i;
        LinearLayout linearLayout = this.t;
        if (linearLayout != null && (viewPropertyAnimatorAnimate = linearLayout.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(120L)) != null) {
            duration.start();
        }
        float f = this.C;
        Float fValueOf = Float.valueOf(f);
        if (f <= 0.0f) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : this.a.getResources().getDisplayMetrics().density;
        ArrayList arrayList = this.y;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                double dQ = ((tw1) next).q("s", Double.NaN);
                do {
                    Object next2 = it.next();
                    double dQ2 = ((tw1) next2).q("s", Double.NaN);
                    if (Double.compare(dQ, dQ2) < 0) {
                        next = next2;
                        dQ = dQ2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        tw1 tw1Var = (tw1) next;
        final float fQ = tw1Var != null ? ((float) tw1Var.q("x", Double.NaN)) * fFloatValue : webView.getWidth() / 2.0f;
        final float fQ2 = tw1Var != null ? ((float) tw1Var.q("y", Double.NaN)) * fFloatValue : webView.getHeight() / 2.0f;
        if (tw1Var != null) {
            tw1Var.w("t", "");
        }
        arrayList.size();
        this.u = SystemClock.uptimeMillis() + 8000;
        final long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fQ, fQ2, 0);
        motionEventObtain.setSource(4098);
        webView.dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        webView.postDelayed(new Runnable() { // from class: m7
            @Override // java.lang.Runnable
            public final void run() {
                WebView webView2 = webView;
                xv1.f(webView2, "$wv");
                if (this.R.m == webView2) {
                    long j = jUptimeMillis;
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(j, j + ((long) 60), 1, fQ, fQ2, 0);
                    motionEventObtain2.setSource(4098);
                    webView2.dispatchTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                }
            }
        }, 60L);
        String strW = tw1Var != null ? tw1Var.w("h", "") : null;
        webView.postDelayed(new k7(this, i, strW != null ? strW : "", 0), 3000L);
    }

    public final int f(int i) {
        return (int) (i * this.a.getResources().getDisplayMetrics().density);
    }

    public final void g() {
        TextView textView = this.s;
        if (textView == null) {
            return;
        }
        this.s = null;
        textView.animate().alpha(0.0f).setDuration(180L).withEndAction(new w5(2, textView)).start();
    }

    public final void h(Uri uri) {
        if (xv1.a(uri.getScheme(), "https") || xv1.a(uri.getScheme(), "http")) {
            try {
                this.a.startActivity(new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE"));
            } catch (Throwable th) {
                o56.a(th);
            }
        }
    }

    public final void i(Uri uri) {
        Object objA;
        if (this.v) {
            return;
        }
        this.v = true;
        this.u = 0L;
        boolean zG = o26.g(uri);
        PlayerActivity playerActivity = this.a;
        if (zG) {
            o26.j(playerActivity);
            playerActivity.runOnUiThread(new f7(this, 2));
            return;
        }
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addCategory("android.intent.category.BROWSABLE").addFlags(268435456);
        xv1.e(intentAddFlags, "addFlags(...)");
        try {
            objA = playerActivity.getPackageManager().queryIntentActivities(intentAddFlags, 0);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        Collection collection = (List) objA;
        if (collection == null) {
            collection = j21.R;
        }
        try {
            if (collection.isEmpty()) {
                playerActivity.startActivity(new Intent(playerActivity, (Class<?>) AdPageActivity.class).putExtra("url", uri.toString()));
                uri.getHost();
            } else {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                    String str = activityInfo != null ? activityInfo.packageName : null;
                    if (str == null) {
                        str = "";
                    }
                    if (!c24.w(str, "frameworkpackagestubs", true)) {
                        playerActivity.startActivity(intentAddFlags);
                        uri.getHost();
                    }
                }
                playerActivity.startActivity(new Intent(playerActivity, (Class<?>) AdPageActivity.class).putExtra("url", uri.toString()));
                uri.getHost();
            }
            playerActivity.runOnUiThread(new f7(this, 3));
        } catch (Throwable unused) {
            String string = uri.toString();
            xv1.e(string, "toString(...)");
            LinearLayout linearLayout = this.t;
            ViewParent parent = linearLayout != null ? linearLayout.getParent() : null;
            FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
            if (frameLayout == null) {
                return;
            }
            LinearLayout linearLayout2 = this.z;
            if (linearLayout2 != null) {
                frameLayout.removeView(linearLayout2);
            }
            int iF = f(220);
            LinearLayout linearLayout3 = new LinearLayout(playerActivity);
            linearLayout3.setOrientation(1);
            linearLayout3.setGravity(1);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-233696746);
            gradientDrawable.setCornerRadius(f(24));
            gradientDrawable.setStroke(f(1), 1090519039);
            linearLayout3.setBackground(gradientDrawable);
            linearLayout3.setPadding(f(28), f(22), f(28), f(24));
            linearLayout3.setElevation(f(8));
            linearLayout3.setClickable(true);
            linearLayout3.setFocusable(true);
            linearLayout3.setOnClickListener(new f3(frameLayout, linearLayout3, this, 1));
            TextView textView = new TextView(playerActivity);
            textView.setText(R.string.premium_scan_open_title);
            textView.setTextColor(-1);
            textView.setTextSize(17.0f);
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.bottomMargin = f(16);
            linearLayout3.addView(textView, layoutParams);
            Bitmap bitmapL = o26.l(iF, string);
            if (bitmapL == null) {
                return;
            }
            ImageView imageView = new ImageView(playerActivity);
            imageView.setImageBitmap(bitmapL);
            linearLayout3.addView(imageView, new LinearLayout.LayoutParams(iF, iF));
            TextView textView2 = new TextView(playerActivity);
            textView2.setText(R.string.action_done);
            textView2.setTextColor(DefaultTimeBar.DEFAULT_BUFFERED_COLOR);
            textView2.setTextSize(14.0f);
            textView2.setGravity(17);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.topMargin = f(14);
            linearLayout3.addView(textView2, layoutParams2);
            frameLayout.addView(linearLayout3, new FrameLayout.LayoutParams(-2, -2, 17));
            this.z = linearLayout3;
            xn4.b(linearLayout3, 24.0f, false, 8);
            linearLayout3.requestFocus();
        }
    }
}
