package defpackage;

import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import org.clipbox.player.ui.PremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l93 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ PremiumActivity S;

    public /* synthetic */ l93(PremiumActivity premiumActivity, int i) {
        this.R = i;
        this.S = premiumActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                PremiumActivity premiumActivity = this.S;
                int i = PremiumActivity.G0;
                d5 d5Var = premiumActivity.q0;
                if (d5Var != null) {
                    ((LinearLayout) d5Var.j.a).requestFocus();
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            default:
                PremiumActivity premiumActivity2 = this.S;
                int i2 = PremiumActivity.G0;
                boolean z = xn4.a;
                d5 d5Var2 = premiumActivity2.q0;
                if (d5Var2 == null) {
                    xv1.q("binding");
                    throw null;
                }
                CoordinatorLayout coordinatorLayout = d5Var2.a;
                xv1.e(coordinatorLayout, "getRoot(...)");
                xn4.h(coordinatorLayout, 0.0f, 6);
                if (premiumActivity2.K()) {
                    d5 d5Var3 = premiumActivity2.q0;
                    if (d5Var3 != null) {
                        xn4.d(d5Var3.q);
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                d5 d5Var4 = premiumActivity2.q0;
                if (d5Var4 != null) {
                    xn4.d(d5Var4.a);
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
        }
    }
}
