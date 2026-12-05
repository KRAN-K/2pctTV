package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.webkit.WebView;
import com.streamflixreborn.streamflix.utils.WebViewResolver;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class as1 implements Runnable {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ as1(bs1 bs1Var, ws1 ws1Var, Matrix matrix, ws1 ws1Var2, Rect rect, ur1 ur1Var, wz wzVar) {
        this.S = bs1Var;
        this.T = ws1Var;
        this.V = matrix;
        this.U = ws1Var2;
        this.W = rect;
        this.X = ur1Var;
        this.Y = wzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                bs1 bs1Var = (bs1) this.S;
                ws1 ws1Var = (ws1) this.T;
                Matrix matrix = (Matrix) this.V;
                ws1 ws1Var2 = (ws1) this.U;
                Rect rect = (Rect) this.W;
                ur1 ur1Var = (ur1) this.X;
                wz wzVar = (wz) this.Y;
                if (!bs1Var.j0) {
                    wzVar.b(new ke0("ImageAnalysis is detached"));
                    return;
                }
                fu3 fu3Var = new fu3(ws1Var2, null, new zl(ws1Var.D().a(), ws1Var.D().b(), bs1Var.V ? 0 : bs1Var.S, matrix));
                if (!rect.isEmpty()) {
                    Rect rect2 = new Rect(rect);
                    if (!rect2.intersect(0, 0, fu3Var.W, fu3Var.X)) {
                        rect2.setEmpty();
                    }
                    synchronized (fu3Var.U) {
                        break;
                    }
                }
                ur1Var.d(fu3Var);
                wzVar.a(null);
                return;
            default:
                WebViewResolver.checkChallengeStatus$lambda$6$lambda$5((WebViewResolver) this.S, (WebView) this.T, (String) this.U, (tf1) this.V, (e40) this.W, (String) this.X, (tf1) this.Y);
                return;
        }
    }

    public /* synthetic */ as1(WebViewResolver webViewResolver, WebView webView, String str, tf1 tf1Var, e40 e40Var, String str2, tf1 tf1Var2) {
        this.S = webViewResolver;
        this.T = webView;
        this.U = str;
        this.V = tf1Var;
        this.W = e40Var;
        this.X = str2;
        this.Y = tf1Var2;
    }
}
