package defpackage;

import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y13 extends sj0 {
    public PlayerActivity R;
    public long S;
    public long T;
    public /* synthetic */ Object U;
    public final /* synthetic */ PlayerActivity V;
    public int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y13(PlayerActivity playerActivity, sj0 sj0Var) {
        super(sj0Var);
        this.V = playerActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.U = obj;
        this.W |= Integer.MIN_VALUE;
        mi3 mi3Var = PlayerActivity.b9;
        return this.V.L0(0L, this);
    }
}
