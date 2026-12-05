package defpackage;

import java.util.List;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.ui.DetailActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ju0 extends u02 implements bf1 {
    public final /* synthetic */ DetailActivity R;
    public final /* synthetic */ TmdbApi$TmdbEpisode S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ List W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju0(int i, int i2, int i3, List list, TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, DetailActivity detailActivity) {
        super(0);
        this.R = detailActivity;
        this.S = tmdbApi$TmdbEpisode;
        this.T = i;
        this.U = i2;
        this.V = i3;
        this.W = list;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        DetailActivity.D(this.T, this.U, this.V, this.W, this.S, this.R);
        return pu4.a;
    }
}
