package defpackage;

import android.view.View;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b63 extends u02 implements bf1 {
    public final /* synthetic */ PlayerActivity R;
    public final /* synthetic */ View S;
    public final /* synthetic */ c63 T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b63(PlayerActivity playerActivity, View view, c63 c63Var, boolean z) {
        super(0);
        this.R = playerActivity;
        this.S = view;
        this.T = c63Var;
        this.U = z;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        PlayerActivity playerActivity = this.R;
        playerActivity.G0 = null;
        playerActivity.H0 = null;
        this.S.removeCallbacks(this.T);
        if (this.U && !playerActivity.F0) {
            c5 c5Var = playerActivity.q0;
            if (c5Var == null) {
                xv1.q("binding");
                throw null;
            }
            c5Var.a.postDelayed(new vz2(28, playerActivity), 350L);
        }
        if (playerActivity.E0 && !playerActivity.F0) {
            playerActivity.E0 = false;
            if (!playerActivity.q2()) {
                g71 g71Var = playerActivity.t0;
                if (g71Var != null) {
                    g71Var.f();
                }
                playerActivity.N5();
            }
        }
        return pu4.a;
    }
}
