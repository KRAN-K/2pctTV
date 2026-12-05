package defpackage;

import android.webkit.WebView;
import android.widget.TextView;
import org.clipbox.player.ui.AdPageActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w6 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ AdPageActivity S;

    public /* synthetic */ w6(AdPageActivity adPageActivity, int i) {
        this.R = i;
        this.S = adPageActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        AdPageActivity adPageActivity = this.S;
        switch (i) {
            case 0:
                int i2 = AdPageActivity.D0;
                TextView textView = adPageActivity.u0;
                if (textView != null) {
                    textView.animate().alpha(0.0f).setDuration(400L).withEndAction(new w6(adPageActivity, 2)).start();
                    return;
                } else {
                    xv1.q("hint");
                    throw null;
                }
            case 1:
                int i3 = AdPageActivity.D0;
                WebView webView = adPageActivity.q0;
                if (webView == null) {
                    xv1.q("web");
                    throw null;
                }
                adPageActivity.w0 = webView.getWidth() / 2.0f;
                WebView webView2 = adPageActivity.q0;
                if (webView2 == null) {
                    xv1.q("web");
                    throw null;
                }
                float height = webView2.getHeight() / 2.0f;
                WebView webView3 = adPageActivity.q0;
                if (webView3 == null) {
                    xv1.q("web");
                    throw null;
                }
                float top = height + webView3.getTop();
                adPageActivity.x0 = top;
                z6 z6Var = adPageActivity.r0;
                if (z6Var == null) {
                    xv1.q("pointer");
                    throw null;
                }
                z6Var.V = adPageActivity.w0;
                z6Var.W = top;
                z6Var.invalidate();
                return;
            default:
                int i4 = AdPageActivity.D0;
                TextView textView2 = adPageActivity.u0;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    return;
                } else {
                    xv1.q("hint");
                    throw null;
                }
        }
    }
}
