package com.streamflixreborn.streamflix.providers;

import defpackage.bf1;
import defpackage.u02;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class StreamingCommunityProvider$resolveFinalBaseUrl$client$1 extends u02 implements bf1 {
    final /* synthetic */ StreamingCommunityProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamingCommunityProvider$resolveFinalBaseUrl$client$1(StreamingCommunityProvider streamingCommunityProvider) {
        super(0);
        this.this$0 = streamingCommunityProvider;
    }

    @Override // defpackage.bf1
    public final String invoke() {
        return this.this$0.getLanguage();
    }
}
