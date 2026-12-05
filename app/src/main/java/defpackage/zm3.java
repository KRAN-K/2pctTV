package defpackage;

import android.webkit.WebView;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zm3 extends u02 implements bf1 {
    public final /* synthetic */ WebView R;
    public final /* synthetic */ int S;
    public final /* synthetic */ wh3 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ FrameLayout W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm3(WebView webView, int i, wh3 wh3Var, boolean z, boolean z2, FrameLayout frameLayout) {
        super(0);
        this.R = webView;
        this.S = i;
        this.T = wh3Var;
        this.U = z;
        this.V = z2;
        this.W = frameLayout;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        WebView webView = this.R;
        int scale = (int) (webView.getScale() * webView.getContentHeight());
        int i = this.S;
        int i2 = scale > i ? i : scale;
        wh3 wh3Var = this.T;
        if (i2 > wh3Var.R) {
            wh3Var.R = i2;
            webView.setLayoutParams(new FrameLayout.LayoutParams(-1, i2));
            boolean z = scale > i || (this.U && this.V);
            webView.setFocusable(z);
            webView.setFocusableInTouchMode(z);
            this.W.requestLayout();
        }
        return pu4.a;
    }
}
