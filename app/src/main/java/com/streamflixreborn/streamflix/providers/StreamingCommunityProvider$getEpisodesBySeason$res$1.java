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
@rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getEpisodesBySeason$res$1", f = "StreamingCommunityProvider.kt", l = {482}, m = "invokeSuspend")
public final class StreamingCommunityProvider$getEpisodesBySeason$res$1 extends v54 implements rf1 {
    final /* synthetic */ String $currentVersion;
    final /* synthetic */ String $seasonId;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StreamingCommunityProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamingCommunityProvider$getEpisodesBySeason$res$1(String str, String str2, StreamingCommunityProvider streamingCommunityProvider, qj0<? super StreamingCommunityProvider$getEpisodesBySeason$res$1> qj0Var) {
        super(2, qj0Var);
        this.$seasonId = str;
        this.$currentVersion = str2;
        this.this$0 = streamingCommunityProvider;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        StreamingCommunityProvider$getEpisodesBySeason$res$1 streamingCommunityProvider$getEpisodesBySeason$res$1 = new StreamingCommunityProvider$getEpisodesBySeason$res$1(this.$seasonId, this.$currentVersion, this.this$0, qj0Var);
        streamingCommunityProvider$getEpisodesBySeason$res$1.L$0 = obj;
        return streamingCommunityProvider$getEpisodesBySeason$res$1;
    }

    @Override // defpackage.rf1
    public final Object invoke(StreamingCommunityProvider.StreamingCommunityService streamingCommunityService, qj0<? super StreamingCommunityProvider.StreamingCommunityService.SeasonRes> qj0Var) {
        return ((StreamingCommunityProvider$getEpisodesBySeason$res$1) create(streamingCommunityService, qj0Var)).invokeSuspend(pu4.a);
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
        String str = this.$seasonId;
        String str2 = this.$currentVersion;
        String lang = this.this$0.getLANG();
        this.label = 1;
        Object seasonDetails$default = StreamingCommunityProvider.StreamingCommunityService.DefaultImpls.getSeasonDetails$default(streamingCommunityService, str, null, str2, lang, null, this, 18, null);
        return seasonDetails$default == tk0Var ? tk0Var : seasonDetails$default;
    }
}
