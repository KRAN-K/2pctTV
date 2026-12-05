package com.streamflixreborn.streamflix.providers;

import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getTvShow$2$resDeferred$1", f = "StreamingCommunityProvider.kt", l = {433, 435}, m = "invokeSuspend")
public final class StreamingCommunityProvider$getTvShow$2$resDeferred$1 extends v54 implements rf1 {
    final /* synthetic */ String $id;
    int label;
    final /* synthetic */ StreamingCommunityProvider this$0;

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getTvShow$2$resDeferred$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getTvShow$2$resDeferred$1$1", f = "StreamingCommunityProvider.kt", l = {435}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends v54 implements rf1 {
        final /* synthetic */ String $currentVersion;
        final /* synthetic */ String $id;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StreamingCommunityProvider this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, StreamingCommunityProvider streamingCommunityProvider, qj0<? super AnonymousClass1> qj0Var) {
            super(2, qj0Var);
            this.$id = str;
            this.$currentVersion = str2;
            this.this$0 = streamingCommunityProvider;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$id, this.$currentVersion, this.this$0, qj0Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.rf1
        public final Object invoke(StreamingCommunityProvider.StreamingCommunityService streamingCommunityService, qj0<? super StreamingCommunityProvider.StreamingCommunityService.HomeRes> qj0Var) {
            return ((AnonymousClass1) create(streamingCommunityService, qj0Var)).invokeSuspend(pu4.a);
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
            String str = this.$id;
            String str2 = this.$currentVersion;
            String lang = this.this$0.getLANG();
            this.label = 1;
            Object details$default = StreamingCommunityProvider.StreamingCommunityService.DefaultImpls.getDetails$default(streamingCommunityService, str, null, str2, lang, null, this, 18, null);
            return details$default == tk0Var ? tk0Var : details$default;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamingCommunityProvider$getTvShow$2$resDeferred$1(StreamingCommunityProvider streamingCommunityProvider, String str, qj0<? super StreamingCommunityProvider$getTvShow$2$resDeferred$1> qj0Var) {
        super(2, qj0Var);
        this.this$0 = streamingCommunityProvider;
        this.$id = str;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new StreamingCommunityProvider$getTvShow$2$resDeferred$1(this.this$0, this.$id, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super StreamingCommunityProvider.StreamingCommunityService.HomeRes> qj0Var) {
        return ((StreamingCommunityProvider$getTvShow$2$resDeferred$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r8 == r0) goto L19;
     */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getTvShow$2$resDeferred$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
