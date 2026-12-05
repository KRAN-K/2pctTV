package defpackage;

import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tp4 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ zc S;
    public final /* synthetic */ TmdbMovie T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tp4(zc zcVar, TmdbMovie tmdbMovie, int i) {
        super(0);
        this.R = i;
        this.S = zcVar;
        this.T = tmdbMovie;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        TmdbMovie tmdbMovie = this.T;
        zc zcVar = this.S;
        switch (i) {
            case 0:
                oo2 oo2Var = oo2.a;
                v01.e(zcVar, oo2.i(zcVar, v01.b(tmdbMovie)) ? R.string.added_to_my_list : R.string.removed_from_my_list);
                break;
            default:
                f91 f91Var = f91.a;
                v01.e(zcVar, f91.f(zcVar, v01.b(tmdbMovie)) ? R.string.added_to_favourites : R.string.removed_from_favourites);
                break;
        }
        return Boolean.TRUE;
    }
}
