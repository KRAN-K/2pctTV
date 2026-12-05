package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p33 extends sj0 {
    public PlayerActivity R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ PlayerActivity U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p33(PlayerActivity playerActivity, sj0 sj0Var) {
        super(sj0Var);
        this.U = playerActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        mi3 mi3Var = PlayerActivity.b9;
        return this.U.u3(null, null, 0, this);
    }
}
