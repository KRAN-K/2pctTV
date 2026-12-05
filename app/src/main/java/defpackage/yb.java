package defpackage;

import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yb extends sj0 {
    public Object R;
    public Object S;
    public MovieInfo T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ bc X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(bc bcVar, sj0 sj0Var) {
        super(sj0Var);
        this.X = bcVar;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.b(null, null, this);
    }
}
