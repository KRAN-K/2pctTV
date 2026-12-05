package defpackage;

import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w53 extends u02 implements bf1 {
    public final /* synthetic */ PlayerActivity R;
    public final /* synthetic */ TmdbApi$TmdbEpisode S;
    public final /* synthetic */ wh3 T;
    public final /* synthetic */ Integer U;
    public final /* synthetic */ df1 V;
    public final /* synthetic */ fq4 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w53(PlayerActivity playerActivity, TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, wh3 wh3Var, Integer num, x53 x53Var, fq4 fq4Var) {
        super(0);
        this.R = playerActivity;
        this.S = tmdbApi$TmdbEpisode;
        this.T = wh3Var;
        this.U = num;
        this.V = x53Var;
        this.W = fq4Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    @Override // defpackage.bf1
    public final Object invoke() {
        boolean z;
        float fU;
        mi3 mi3Var = PlayerActivity.b9;
        v01 v01Var = v01.Y;
        wh3 wh3Var = this.T;
        int i = wh3Var.R;
        PlayerActivity playerActivity = this.R;
        TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode = this.S;
        Integer num = this.U;
        if (num != null) {
            j93 j93Var = j93.a;
            if (j93.y(playerActivity, num.intValue(), wh3Var.R, tmdbApi$TmdbEpisode.getNumber())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        boolean z2 = z;
        if (num != null) {
            int iIntValue = num.intValue();
            j93 j93Var2 = j93.a;
            fU = j93.u(playerActivity, iIntValue, wh3Var.R, tmdbApi$TmdbEpisode.getNumber(), tmdbApi$TmdbEpisode.getRuntime());
        } else {
            fU = 0.0f;
        }
        v01Var.B(playerActivity, tmdbApi$TmdbEpisode, i, z2, fU, new t3(this.W, playerActivity, wh3Var, tmdbApi$TmdbEpisode, 3), null, this.V);
        return pu4.a;
    }
}
