package defpackage;

import android.view.View;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x53 extends u02 implements df1 {
    public final /* synthetic */ PlayerActivity R;
    public final /* synthetic */ int S;
    public final /* synthetic */ wh3 T;
    public final /* synthetic */ TmdbApi$TmdbEpisode U;
    public final /* synthetic */ View V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Integer Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ fq4 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x53(PlayerActivity playerActivity, int i, wh3 wh3Var, TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, View view, int i2, int i3, Integer num, boolean z, fq4 fq4Var) {
        super(1);
        this.R = playerActivity;
        this.S = i;
        this.T = wh3Var;
        this.U = tmdbApi$TmdbEpisode;
        this.V = view;
        this.W = i2;
        this.X = i3;
        this.Y = num;
        this.Z = z;
        this.a0 = fq4Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        j93 j93Var = j93.a;
        wh3 wh3Var = this.T;
        int i = wh3Var.R;
        int number = this.U.getNumber();
        PlayerActivity playerActivity = this.R;
        j93.X(playerActivity, this.S, i, number, zBooleanValue);
        PlayerActivity.K4(wh3Var, this.W, this.X, this.Y, playerActivity, this.Z, this.a0, this.V, this.U);
        return pu4.a;
    }
}
