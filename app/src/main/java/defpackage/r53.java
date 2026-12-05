package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r53 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ fq4 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r53(PlayerActivity playerActivity, fq4 fq4Var, int i) {
        super(0);
        this.R = i;
        this.S = playerActivity;
        this.T = fq4Var;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.S;
                if (!playerActivity.isFinishing() && !playerActivity.isDestroyed()) {
                    this.T.a();
                    c5 c5Var = playerActivity.q0;
                    if (c5Var == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var.a.post(new vz2(27, playerActivity));
                }
                return pu4.a;
            default:
                PlayerActivity playerActivity2 = this.S;
                if (!playerActivity2.isFinishing() && !playerActivity2.isDestroyed()) {
                    playerActivity2.F0 = true;
                    this.T.a();
                    c5 c5Var2 = playerActivity2.q0;
                    if (c5Var2 == null) {
                        xv1.q("binding");
                        throw null;
                    }
                    c5Var2.a.post(new vz2(29, playerActivity2));
                }
                return pu4.a;
        }
    }
}
