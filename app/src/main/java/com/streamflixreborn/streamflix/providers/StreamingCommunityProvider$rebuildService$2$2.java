package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.utils.UserPreferences;
import defpackage.df1;
import defpackage.pu4;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class StreamingCommunityProvider$rebuildService$2$2 extends u02 implements df1 {
    final /* synthetic */ StreamingCommunityProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamingCommunityProvider$rebuildService$2$2(StreamingCommunityProvider streamingCommunityProvider) {
        super(1);
        this.this$0 = streamingCommunityProvider;
    }

    @Override // defpackage.df1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return pu4.a;
    }

    public final void invoke(String str) {
        xv1.f(str, "nd");
        this.this$0._domain = str;
        UserPreferences.INSTANCE.setStreamingcommunityDomain(str);
    }
}
