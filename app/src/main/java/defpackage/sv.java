package defpackage;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.PremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sv implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    public /* synthetic */ sv(Object obj, int i, Object obj2, int i2, int i3) {
        this.R = i3;
        this.U = obj;
        this.S = i;
        this.V = obj2;
        this.T = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        int i2 = this.T;
        Object obj = this.V;
        int i3 = this.S;
        Object obj2 = this.U;
        switch (i) {
            case 0:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj2;
                BrowseActivity browseActivity = (BrowseActivity) obj;
                int i4 = BrowseActivity.p1;
                xv1.f(linearLayoutManager, "$lm");
                xv1.f(browseActivity, "this$0");
                View viewS = linearLayoutManager.s(i3);
                if (viewS != null && browseActivity.O(i2, viewS)) {
                    browseActivity.k1 = -1;
                    break;
                }
                break;
            default:
                PremiumActivity premiumActivity = (PremiumActivity) obj2;
                int i5 = PremiumActivity.G0;
                premiumActivity.F0 = i3;
                premiumActivity.z0 = (String) ((ArrayList) obj).get(i2);
                premiumActivity.A0 = null;
                premiumActivity.Q();
                break;
        }
    }
}
