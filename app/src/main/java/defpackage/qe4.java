package defpackage;

import org.clipbox.player.api.TmdbExtras;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qe4 extends sj0 {
    public String R;
    public /* synthetic */ Object S;
    public final /* synthetic */ TmdbExtras T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe4(TmdbExtras tmdbExtras, qj0 qj0Var) {
        super(qj0Var);
        this.T = tmdbExtras;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        this.S = obj;
        this.U |= Integer.MIN_VALUE;
        return this.T.trailerYoutubeKey(0, null, this);
    }
}
