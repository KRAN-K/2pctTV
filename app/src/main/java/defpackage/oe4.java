package defpackage;

import org.clipbox.player.api.TmdbExtras;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class oe4 extends sj0 {
    public int R;
    public int S;
    public Object T;
    public String U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public String Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ TmdbExtras b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe4(TmdbExtras tmdbExtras, qj0 qj0Var) {
        super(qj0Var);
        this.b0 = tmdbExtras;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.a0 = obj;
        this.c0 |= Integer.MIN_VALUE;
        return this.b0.personUncached(0, this);
    }
}
