package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vv implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;

    public /* synthetic */ vv(Object obj, int i, int i2, int i3) {
        this.R = i3;
        this.U = obj;
        this.S = i;
        this.T = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.R;
        int i2 = this.T;
        int i3 = this.S;
        Object obj = this.U;
        switch (i) {
            case 0:
                BrowseActivity browseActivity = (BrowseActivity) obj;
                int i4 = BrowseActivity.p1;
                xv1.f(browseActivity, "this$0");
                if (browseActivity.isFinishing() || browseActivity.isDestroyed()) {
                    return;
                }
                x4 x4Var = browseActivity.q0;
                if (x4Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                e layoutManager = x4Var.h.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.s1(i3, i2);
                    return;
                }
                return;
            default:
                k54 k54Var = (k54) obj;
                boolean z2 = true;
                if (k54Var.i != i3) {
                    k54Var.i = i3;
                    z = true;
                } else {
                    z = false;
                }
                if (k54Var.h != i2) {
                    k54Var.h = i2;
                } else {
                    z2 = z;
                }
                if (z2) {
                    k54Var.e();
                    return;
                }
                return;
        }
    }
}
