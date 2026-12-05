package com.streamflixreborn.streamflix.providers;

import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.RidomoviesProvider$getGenre$2$moviesDeferred$1", f = "RidomoviesProvider.kt", l = {331, 331}, m = "invokeSuspend")
public final class RidomoviesProvider$getGenre$2$moviesDeferred$1 extends v54 implements rf1 {
    final /* synthetic */ String $id;
    final /* synthetic */ int $page;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RidomoviesProvider$getGenre$2$moviesDeferred$1(int i, String str, qj0<? super RidomoviesProvider$getGenre$2$moviesDeferred$1> qj0Var) {
        super(2, qj0Var);
        this.$page = i;
        this.$id = str;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new RidomoviesProvider$getGenre$2$moviesDeferred$1(this.$page, this.$id, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super RidomoviesProvider.Service.MoviesResponse> qj0Var) {
        return ((RidomoviesProvider$getGenre$2$moviesDeferred$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        if (r5 == r0) goto L21;
     */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            tk0 r0 = defpackage.tk0.R
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L15:
            defpackage.o56.d(r5)     // Catch: java.lang.Exception -> L43
            goto L31
        L19:
            defpackage.o56.d(r5)
            int r5 = r4.$page     // Catch: java.lang.Exception -> L43
            if (r5 <= r3) goto L34
            com.streamflixreborn.streamflix.providers.RidomoviesProvider$Service r5 = com.streamflixreborn.streamflix.providers.RidomoviesProvider.access$getService$p()     // Catch: java.lang.Exception -> L43
            java.lang.String r1 = r4.$id     // Catch: java.lang.Exception -> L43
            int r2 = r4.$page     // Catch: java.lang.Exception -> L43
            r4.label = r3     // Catch: java.lang.Exception -> L43
            java.lang.Object r5 = r5.getGenreMoviesPage(r1, r2, r4)     // Catch: java.lang.Exception -> L43
            if (r5 != r0) goto L31
            goto L42
        L31:
            com.streamflixreborn.streamflix.providers.RidomoviesProvider$Service$MoviesResponse r5 = (com.streamflixreborn.streamflix.providers.RidomoviesProvider.Service.MoviesResponse) r5     // Catch: java.lang.Exception -> L43
            return r5
        L34:
            com.streamflixreborn.streamflix.providers.RidomoviesProvider$Service r5 = com.streamflixreborn.streamflix.providers.RidomoviesProvider.access$getService$p()     // Catch: java.lang.Exception -> L43
            java.lang.String r1 = r4.$id     // Catch: java.lang.Exception -> L43
            r4.label = r2     // Catch: java.lang.Exception -> L43
            java.lang.Object r5 = r5.getGenreMovies(r1, r4)     // Catch: java.lang.Exception -> L43
            if (r5 != r0) goto L31
        L42:
            return r0
        L43:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.RidomoviesProvider$getGenre$2$moviesDeferred$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
