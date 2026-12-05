package com.streamflixreborn.streamflix.providers;

import defpackage.bx0;
import defpackage.k24;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.tk0;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.AnimeWorldProvider$search$document$2", f = "AnimeWorldProvider.kt", l = {229}, m = "invokeSuspend")
public final class AnimeWorldProvider$search$document$2 extends v54 implements rf1 {
    final /* synthetic */ int $page;
    final /* synthetic */ String $query;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimeWorldProvider$search$document$2(String str, int i, qj0<? super AnimeWorldProvider$search$document$2> qj0Var) {
        super(2, qj0Var);
        this.$query = str;
        this.$page = i;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        AnimeWorldProvider$search$document$2 animeWorldProvider$search$document$2 = new AnimeWorldProvider$search$document$2(this.$query, this.$page, qj0Var);
        animeWorldProvider$search$document$2.L$0 = obj;
        return animeWorldProvider$search$document$2;
    }

    @Override // defpackage.rf1
    public final Object invoke(AnimeWorldProvider.AnimeWorldService animeWorldService, qj0<? super bx0> qj0Var) {
        return ((AnimeWorldProvider$search$document$2) create(animeWorldService, qj0Var)).invokeSuspend(pu4.a);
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
        String strQ = k24.q(this.$query, " ", "+", false);
        int i2 = this.$page;
        this.label = 1;
        Object objSearch = animeWorldService.search(strQ, i2, this);
        return objSearch == tk0Var ? tk0Var : objSearch;
    }
}
