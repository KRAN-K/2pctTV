package com.streamflixreborn.streamflix.providers;

import defpackage.bx0;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.tk0;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getMovies$document$1", f = "AnimeWorldProvider.kt", l = {268}, m = "invokeSuspend")
public final class AnimeWorldProvider$getMovies$document$1 extends v54 implements rf1 {
    final /* synthetic */ int $page;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimeWorldProvider$getMovies$document$1(int i, qj0<? super AnimeWorldProvider$getMovies$document$1> qj0Var) {
        super(2, qj0Var);
        this.$page = i;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        AnimeWorldProvider$getMovies$document$1 animeWorldProvider$getMovies$document$1 = new AnimeWorldProvider$getMovies$document$1(this.$page, qj0Var);
        animeWorldProvider$getMovies$document$1.L$0 = obj;
        return animeWorldProvider$getMovies$document$1;
    }

    @Override // defpackage.rf1
    public final Object invoke(AnimeWorldProvider.AnimeWorldService animeWorldService, qj0<? super bx0> qj0Var) {
        return ((AnimeWorldProvider$getMovies$document$1) create(animeWorldService, qj0Var)).invokeSuspend(pu4.a);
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
        AnimeWorldProvider.AnimeWorldService animeWorldService = (AnimeWorldProvider.AnimeWorldService) this.L$0;
        int i2 = this.$page;
        this.label = 1;
        Object movies = animeWorldService.getMovies(i2, this);
        return movies == tk0Var ? tk0Var : movies;
    }
}
