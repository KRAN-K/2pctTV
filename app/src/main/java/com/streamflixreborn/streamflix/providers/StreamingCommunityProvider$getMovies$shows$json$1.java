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
@rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getMovies$shows$json$1", f = "StreamingCommunityProvider.kt", l = {350}, m = "invokeSuspend")
public final class StreamingCommunityProvider$getMovies$shows$json$1 extends v54 implements rf1 {
    /* synthetic */ Object L$0;
    int label;

    public StreamingCommunityProvider$getMovies$shows$json$1(qj0<? super StreamingCommunityProvider$getMovies$shows$json$1> qj0Var) {
        super(2, qj0Var);
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        StreamingCommunityProvider$getMovies$shows$json$1 streamingCommunityProvider$getMovies$shows$json$1 = new StreamingCommunityProvider$getMovies$shows$json$1(qj0Var);
        streamingCommunityProvider$getMovies$shows$json$1.L$0 = obj;
        return streamingCommunityProvider$getMovies$shows$json$1;
    }

    @Override // defpackage.rf1
    public final Object invoke(StreamingCommunityProvider.StreamingCommunityService streamingCommunityService, qj0<? super bx0> qj0Var) {
        return ((StreamingCommunityProvider$getMovies$shows$json$1) create(streamingCommunityService, qj0Var)).invokeSuspend(pu4.a);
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
        StreamingCommunityProvider.StreamingCommunityService streamingCommunityService = (StreamingCommunityProvider.StreamingCommunityService) this.L$0;
        this.label = 1;
        Object moviesHtml = streamingCommunityService.getMoviesHtml(this);
        return moviesHtml == tk0Var ? tk0Var : moviesHtml;
    }
}
