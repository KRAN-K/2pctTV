package defpackage;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class an3 implements Runnable {
    public final /* synthetic */ k9 R;
    public final /* synthetic */ WebView S;
    public final /* synthetic */ th3 T;
    public final /* synthetic */ th3 U;
    public final /* synthetic */ wh3 V;
    public final /* synthetic */ wh3 W;
    public final /* synthetic */ wm3 X;
    public final /* synthetic */ zm3 Y;

    public an3(k9 k9Var, WebView webView, th3 th3Var, th3 th3Var2, wh3 wh3Var, wh3 wh3Var2, wm3 wm3Var, zm3 zm3Var) {
        this.R = k9Var;
        this.S = webView;
        this.T = th3Var;
        this.U = th3Var2;
        this.V = wh3Var;
        this.W = wh3Var2;
        this.X = wm3Var;
        this.Y = zm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.R.isShowing()) {
            WebView webView = this.S;
            int contentHeight = webView.getContentHeight();
            boolean z = this.T.R;
            wh3 wh3Var = this.W;
            wh3 wh3Var2 = this.V;
            if (z) {
                this.Y.invoke();
            } else if ((this.U.R && contentHeight > 0 && contentHeight == wh3Var2.R) || ((long) wh3Var.R) * 50 >= 1200) {
                this.X.run();
            }
            wh3Var2.R = contentHeight;
            int i = wh3Var.R + 1;
            wh3Var.R = i;
            if (((long) i) * 50 < 15000) {
                webView.postDelayed(this, 50L);
            }
        }
    }
}
