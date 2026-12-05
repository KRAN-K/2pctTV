package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wm3 implements Runnable {
    public final /* synthetic */ th3 R;
    public final /* synthetic */ Activity S;
    public final /* synthetic */ zm3 T;
    public final /* synthetic */ wh3 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ WebView W;
    public final /* synthetic */ FrameLayout X;
    public final /* synthetic */ v13 Y;
    public final /* synthetic */ k9 Z;
    public final /* synthetic */ bf1 a0;

    public /* synthetic */ wm3(th3 th3Var, Activity activity, zm3 zm3Var, wh3 wh3Var, int i, WebView webView, FrameLayout frameLayout, v13 v13Var, k9 k9Var, bf1 bf1Var) {
        this.R = th3Var;
        this.S = activity;
        this.T = zm3Var;
        this.U = wh3Var;
        this.V = i;
        this.W = webView;
        this.X = frameLayout;
        this.Y = v13Var;
        this.Z = k9Var;
        this.a0 = bf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View decorView;
        bf1 bf1Var;
        Activity activity = this.S;
        xv1.f(activity, "$activity");
        th3 th3Var = this.R;
        if (th3Var.R) {
            return;
        }
        th3Var.R = true;
        boolean zIsFinishing = activity.isFinishing();
        k9 k9Var = this.Z;
        if (zIsFinishing || activity.isDestroyed()) {
            try {
                k9Var.dismiss();
                return;
            } catch (Throwable th) {
                o56.a(th);
                return;
            }
        }
        this.T.invoke();
        wh3 wh3Var = this.U;
        if (wh3Var.R <= 0) {
            wh3Var.R = this.V / 2;
            this.W.setLayoutParams(new FrameLayout.LayoutParams(-1, wh3Var.R));
            wh3Var.R = 0;
            this.X.requestLayout();
        }
        this.Y.invoke(Float.valueOf(1.0f));
        Context context = k9Var.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context)) {
            int i = gv0.a;
            gv0.g(k9Var);
            Window window = k9Var.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                decorView.post(new ev1(k9Var, 1));
            }
        } else {
            int i2 = gv0.a;
            Window window2 = k9Var.getWindow();
            gv0.l(window2 != null ? window2.getDecorView() : null);
        }
        if (!k9Var.isShowing() || (bf1Var = this.a0) == null) {
            return;
        }
        bf1Var.invoke();
    }
}
