package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.TvShow;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.v54;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.FrenchAnimeProvider$getTvShows$2$vostfrDeferred$1", f = "FrenchAnimeProvider.kt", l = {213}, m = "invokeSuspend")
public final class FrenchAnimeProvider$getTvShows$2$vostfrDeferred$1 extends v54 implements rf1 {
    final /* synthetic */ int $page;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrenchAnimeProvider$getTvShows$2$vostfrDeferred$1(int i, qj0<? super FrenchAnimeProvider$getTvShows$2$vostfrDeferred$1> qj0Var) {
        super(2, qj0Var);
        this.$page = i;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new FrenchAnimeProvider$getTvShows$2$vostfrDeferred$1(this.$page, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super List<TvShow>> qj0Var) {
        return ((FrenchAnimeProvider$getTvShows$2$vostfrDeferred$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return obj;
        }
        o56.d(obj);
        FrenchAnimeProvider frenchAnimeProvider = FrenchAnimeProvider.INSTANCE;
        String strO = t00.o("animes-vostfr/page/", this.$page, "/");
        this.label = 1;
        Object objFetchTvShows = frenchAnimeProvider.fetchTvShows(strO, this);
        return objFetchTvShows == tk0Var ? tk0Var : objFetchTvShows;
    }
}
