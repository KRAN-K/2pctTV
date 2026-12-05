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
@rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider$getHome$document$1", f = "AnimeWorldProvider.kt", l = {65}, m = "invokeSuspend")
public final class AnimeWorldProvider$getHome$document$1 extends v54 implements rf1 {
    /* synthetic */ Object L$0;
    int label;

    public AnimeWorldProvider$getHome$document$1(qj0<? super AnimeWorldProvider$getHome$document$1> qj0Var) {
        super(2, qj0Var);
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        AnimeWorldProvider$getHome$document$1 animeWorldProvider$getHome$document$1 = new AnimeWorldProvider$getHome$document$1(qj0Var);
        animeWorldProvider$getHome$document$1.L$0 = obj;
        return animeWorldProvider$getHome$document$1;
    }

    @Override // defpackage.rf1
    public final Object invoke(AnimeWorldProvider.AnimeWorldService animeWorldService, qj0<? super bx0> qj0Var) {
        return ((AnimeWorldProvider$getHome$document$1) create(animeWorldService, qj0Var)).invokeSuspend(pu4.a);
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
        this.label = 1;
        Object home = animeWorldService.getHome(this);
        return home == tk0Var ? tk0Var : home;
    }
}
