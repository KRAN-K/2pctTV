package defpackage;

import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o60 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ p60 S;
    public final /* synthetic */ TmdbMovie T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o60(p60 p60Var, TmdbMovie tmdbMovie, int i) {
        super(0);
        this.R = i;
        this.S = p60Var;
        this.T = tmdbMovie;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                this.S.b.invoke(this.T);
                break;
            case 1:
                this.S.g.invoke(this.T);
                break;
            default:
                this.S.g.invoke(this.T);
                break;
        }
        return pu4.a;
    }
}
