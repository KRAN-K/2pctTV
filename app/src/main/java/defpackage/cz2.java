package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cz2 extends rh {
    public final /* synthetic */ nj W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz2(PlayerActivity playerActivity, nj njVar) {
        super(2, playerActivity);
        this.W = njVar;
    }

    @Override // defpackage.rh
    public final np0 c(PlayerActivity playerActivity) {
        pf0 pf0Var;
        j93 j93Var = j93.a;
        if (j93.v(playerActivity).getBoolean("dolby_passthrough", false)) {
            pf0Var = new pf0(playerActivity);
        } else {
            pf0Var = new pf0();
            fj fjVar = fj.c;
            fjVar.getClass();
            pf0Var.T = fjVar;
        }
        nj njVar = this.W;
        if (njVar != null) {
            pf0Var.U = new ah2(new o94(njVar));
        }
        return pf0Var.a();
    }
}
