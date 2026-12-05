package defpackage;

import org.clipbox.player.tv.TvCategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mm4 extends sj0 {
    public TvCategoryActivity R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ TvCategoryActivity U;
    public int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm4(TvCategoryActivity tvCategoryActivity, sj0 sj0Var) {
        super(sj0Var);
        this.U = tvCategoryActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.T = obj;
        this.V |= Integer.MIN_VALUE;
        return this.U.f0(this);
    }
}
