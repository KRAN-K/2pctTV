package defpackage;

import java.util.HashSet;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w63 extends u02 implements bf1 {
    public final /* synthetic */ PlayerActivity R;
    public final /* synthetic */ uw3 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w63(PlayerActivity playerActivity, uw3 uw3Var, boolean z, boolean z2) {
        super(0);
        this.R = playerActivity;
        this.S = uw3Var;
        this.T = z;
        this.U = z2;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        g71 g71Var;
        PlayerActivity playerActivity = this.R;
        if (playerActivity.a2) {
            playerActivity.W1(false);
        } else {
            HashSet hashSet = playerActivity.E5;
            uw3 uw3Var = this.S;
            hashSet.add(Long.valueOf(uw3Var.b));
            playerActivity.n2();
            if (this.T && this.U) {
                playerActivity.e2();
            } else {
                playerActivity.v4(uw3Var.c);
                if (!playerActivity.q2() && (g71Var = playerActivity.t0) != null && !g71Var.s()) {
                    g71Var.f();
                    playerActivity.N5();
                }
            }
        }
        return pu4.a;
    }
}
