package defpackage;

import org.clipbox.player.tv.TvSearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sr4 extends sj0 {
    public Object R;
    public Object S;
    public String T;
    public yh3 U;
    public /* synthetic */ Object V;
    public final /* synthetic */ TvSearchActivity W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr4(TvSearchActivity tvSearchActivity, sj0 sj0Var) {
        super(sj0Var);
        this.W = tvSearchActivity;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return this.W.e0(0, null, this);
    }
}
