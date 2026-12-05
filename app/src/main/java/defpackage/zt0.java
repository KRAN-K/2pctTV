package defpackage;

import android.content.DialogInterface;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zt0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zt0(bf1 bf1Var) {
        this.R = 4;
        this.S = (u02) bf1Var;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [bf1, u02] */
    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.R;
        Object obj = this.S;
        switch (i) {
            case 0:
                DetailActivity detailActivity = (DetailActivity) obj;
                int i2 = DetailActivity.P0;
                xv1.f(detailActivity, "this$0");
                detailActivity.z0 = false;
                break;
            case 1:
                bf1 bf1Var = (bf1) obj;
                if (bf1Var != null) {
                    bf1Var.invoke();
                }
                break;
            case 2:
                ((kb3) obj).invoke();
                break;
            case 3:
                WebView webView = (WebView) obj;
                xv1.f(webView, "$web");
                ViewParent parent = webView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                webView.destroy();
                break;
            default:
                ((u02) obj).invoke();
                break;
        }
    }

    public /* synthetic */ zt0(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }
}
