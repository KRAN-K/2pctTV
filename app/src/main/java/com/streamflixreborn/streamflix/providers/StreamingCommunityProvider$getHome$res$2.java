package com.streamflixreborn.streamflix.providers;

import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.tk0;
import defpackage.v54;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getHome$res$2", f = "StreamingCommunityProvider.kt", l = {218}, m = "invokeSuspend")
public final class StreamingCommunityProvider$getHome$res$2 extends v54 implements rf1 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StreamingCommunityProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamingCommunityProvider$getHome$res$2(StreamingCommunityProvider streamingCommunityProvider, qj0<? super StreamingCommunityProvider$getHome$res$2> qj0Var) {
        super(2, qj0Var);
        this.this$0 = streamingCommunityProvider;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        StreamingCommunityProvider$getHome$res$2 streamingCommunityProvider$getHome$res$2 = new StreamingCommunityProvider$getHome$res$2(this.this$0, qj0Var);
        streamingCommunityProvider$getHome$res$2.L$0 = obj;
        return streamingCommunityProvider$getHome$res$2;
    }

    @Override // defpackage.rf1
    public final Object invoke(StreamingCommunityProvider.StreamingCommunityService streamingCommunityService, qj0<? super StreamingCommunityProvider.StreamingCommunityService.HomeRes> qj0Var) {
        return ((StreamingCommunityProvider$getHome$res$2) create(streamingCommunityService, qj0Var)).invokeSuspend(pu4.a);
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
        String str = this.this$0.version;
        xv1.c(str);
        this.label = 1;
        Object home$default = StreamingCommunityProvider.StreamingCommunityService.DefaultImpls.getHome$default(streamingCommunityService, null, str, null, this, 5, null);
        return home$default == tk0Var ? tk0Var : home$default;
    }
}
