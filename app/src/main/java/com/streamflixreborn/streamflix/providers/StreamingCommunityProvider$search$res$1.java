package com.streamflixreborn.streamflix.providers;

import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.tk0;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$search$res$1", f = "StreamingCommunityProvider.kt", l = {311}, m = "invokeSuspend")
public final class StreamingCommunityProvider$search$res$1 extends v54 implements rf1 {
    final /* synthetic */ String $currentVersion;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamingCommunityProvider$search$res$1(String str, qj0<? super StreamingCommunityProvider$search$res$1> qj0Var) {
        super(2, qj0Var);
        this.$currentVersion = str;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        StreamingCommunityProvider$search$res$1 streamingCommunityProvider$search$res$1 = new StreamingCommunityProvider$search$res$1(this.$currentVersion, qj0Var);
        streamingCommunityProvider$search$res$1.L$0 = obj;
        return streamingCommunityProvider$search$res$1;
    }

    @Override // defpackage.rf1
    public final Object invoke(StreamingCommunityProvider.StreamingCommunityService streamingCommunityService, qj0<? super StreamingCommunityProvider.StreamingCommunityService.HomeRes> qj0Var) {
        return ((StreamingCommunityProvider$search$res$1) create(streamingCommunityService, qj0Var)).invokeSuspend(pu4.a);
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
        String str = this.$currentVersion;
        this.label = 1;
        Object home$default = StreamingCommunityProvider.StreamingCommunityService.DefaultImpls.getHome$default(streamingCommunityService, null, str, null, this, 5, null);
        return home$default == tk0Var ? tk0Var : home$default;
    }
}
