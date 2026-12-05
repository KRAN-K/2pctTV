package defpackage;

import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class up4 extends u02 implements bf1 {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ zc S;
    public final /* synthetic */ TmdbMovie T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up4(zc zcVar, TmdbMovie tmdbMovie, String str) {
        super(0);
        this.S = zcVar;
        this.T = tmdbMovie;
        this.U = str;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                String str = this.U.equals("tv") ? "tv" : "movie";
                TmdbMovie tmdbMovie = this.T;
                oi1.G(this.S, tmdbMovie.getTitle(), "https://www.themoviedb.org/" + str + "/" + tmdbMovie.getId());
                return Boolean.FALSE;
            default:
                int id = this.T.getId();
                String str2 = this.U;
                zc zcVar = this.S;
                d24.d(zcVar, id, str2);
                v01.e(zcVar, R.string.removed_from_continue);
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up4(String str, zc zcVar, TmdbMovie tmdbMovie) {
        super(0);
        this.U = str;
        this.S = zcVar;
        this.T = tmdbMovie;
    }
}
