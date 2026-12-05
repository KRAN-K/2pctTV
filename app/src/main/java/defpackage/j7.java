package defpackage;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j7 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ v7 S;
    public final /* synthetic */ WebView T;
    public final /* synthetic */ int U;

    public /* synthetic */ j7(v7 v7Var, WebView webView, int i, int i2) {
        this.R = i2;
        this.S = v7Var;
        this.T = webView;
        this.U = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                v7 v7Var = this.S;
                xv1.f(v7Var, "this$0");
                WebView webView = this.T;
                xv1.f(webView, "$wv");
                v7Var.e(webView, this.U);
                break;
            default:
                v7 v7Var2 = this.S;
                xv1.f(v7Var2, "this$0");
                WebView webView2 = this.T;
                xv1.f(webView2, "$wv");
                v7Var2.e(webView2, this.U);
                break;
        }
    }
}
