package defpackage;

import org.clipbox.player.ui.VpnActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n25 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ VpnActivity S;

    public /* synthetic */ n25(VpnActivity vpnActivity, int i) {
        this.R = i;
        this.S = vpnActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                VpnActivity vpnActivity = this.S;
                f74 f74Var = VpnActivity.u0;
                boolean z = xn4.a;
                u4 u4Var = vpnActivity.q0;
                if (u4Var != null) {
                    xn4.d(u4Var.a);
                    return;
                } else {
                    xv1.q("binding");
                    throw null;
                }
            default:
                VpnActivity vpnActivity2 = this.S;
                if (vpnActivity2.isFinishing()) {
                    return;
                }
                f74 f74Var2 = VpnActivity.u0;
                vpnActivity2.w(zc6.i(vpnActivity2));
                return;
        }
    }
}
