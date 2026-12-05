package defpackage;

import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.clipbox.player.ui.ServerGateActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ps3 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ServerGateActivity S;

    public /* synthetic */ ps3(ServerGateActivity serverGateActivity, int i) {
        this.R = i;
        this.S = serverGateActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ServerGateActivity serverGateActivity = this.S;
                int i = ServerGateActivity.t0;
                boolean z = xn4.a;
                qc0 qc0Var = serverGateActivity.q0;
                if (qc0Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                FrameLayout frameLayout = (FrameLayout) qc0Var.S;
                xv1.e(frameLayout, "getRoot(...)");
                xn4.h(frameLayout, 0.0f, 6);
                if (c96.c(serverGateActivity)) {
                    qc0 qc0Var2 = serverGateActivity.q0;
                    if (qc0Var2 != null) {
                        ((LinearLayout) qc0Var2.W).requestFocus();
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                return;
            case 1:
                ServerGateActivity serverGateActivity2 = this.S;
                int i2 = ServerGateActivity.t0;
                if (serverGateActivity2.s0) {
                    qc0 qc0Var3 = serverGateActivity2.q0;
                    if (qc0Var3 != null) {
                        ((ImageView) qc0Var3.T).animate().translationY(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(pa.b(340L)).setInterpolator(new AccelerateInterpolator(1.4f)).withEndAction(new ps3(serverGateActivity2, 2)).start();
                        return;
                    } else {
                        xv1.q("binding");
                        throw null;
                    }
                }
                return;
            case 2:
                ServerGateActivity serverGateActivity3 = this.S;
                int i3 = ServerGateActivity.t0;
                xv1.f(serverGateActivity3, "this$0");
                serverGateActivity3.x();
                return;
            default:
                ServerGateActivity serverGateActivity4 = this.S;
                qc0 qc0Var4 = serverGateActivity4.q0;
                if (qc0Var4 == null) {
                    xv1.q("binding");
                    throw null;
                }
                ((LinearLayout) qc0Var4.W).setFocusableInTouchMode(true);
                qc0 qc0Var5 = serverGateActivity4.q0;
                if (qc0Var5 != null) {
                    ((LinearLayout) qc0Var5.W).requestFocus();
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
        }
    }
}
