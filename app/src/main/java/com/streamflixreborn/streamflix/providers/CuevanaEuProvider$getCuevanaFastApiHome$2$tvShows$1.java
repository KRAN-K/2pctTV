package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.TvShow;
import defpackage.df1;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.u02;
import defpackage.v54;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getCuevanaFastApiHome$2$tvShows$1", f = "CuevanaEuProvider.kt", l = {1343}, m = "invokeSuspend")
public final class CuevanaEuProvider$getCuevanaFastApiHome$2$tvShows$1 extends v54 implements rf1 {
    int label;

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.CuevanaEuProvider$getCuevanaFastApiHome$2$tvShows$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass1 extends u02 implements df1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // defpackage.df1
        public final TvShow invoke(CuevanaEuProvider.FastApiSinglePost fastApiSinglePost) {
            xv1.f(fastApiSinglePost, TranslateLanguage.ITALIAN);
            return CuevanaEuProvider.INSTANCE.fastApiPostToTvShow(fastApiSinglePost);
        }
    }

    public CuevanaEuProvider$getCuevanaFastApiHome$2$tvShows$1(qj0<? super CuevanaEuProvider$getCuevanaFastApiHome$2$tvShows$1> qj0Var) {
        super(2, qj0Var);
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new CuevanaEuProvider$getCuevanaFastApiHome$2$tvShows$1(qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super Category> qj0Var) {
        return ((CuevanaEuProvider$getCuevanaFastApiHome$2$tvShows$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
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
        CuevanaEuProvider cuevanaEuProvider = CuevanaEuProvider.INSTANCE;
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        this.label = 1;
        Object fastApiHomeCategory$default = CuevanaEuProvider.getFastApiHomeCategory$default(cuevanaEuProvider, "Series Online", "/listing/tvshows", "tvshows", 6, null, anonymousClass1, this, 16, null);
        return fastApiHomeCategory$default == tk0Var ? tk0Var : fastApiHomeCategory$default;
    }
}
