package defpackage;

import org.clipbox.player.tv.TvPremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xq4 extends sj0 {
    public TvPremiumActivity R;
    public Object S;
    public /* synthetic */ Object T;
    public final /* synthetic */ TvPremiumActivity U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xq4(TvPremiumActivity tvPremiumActivity, sj0 sj0Var) {
        super(sj0Var);
        this.U = tvPremiumActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return TvPremiumActivity.w(this.U, this);
    }
}
