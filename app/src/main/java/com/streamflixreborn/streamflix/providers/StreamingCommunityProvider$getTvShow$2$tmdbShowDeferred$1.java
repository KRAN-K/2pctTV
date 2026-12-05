package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.utils.TmdbUtils;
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
@rn0(c = "com.streamflixreborn.streamflix.providers.StreamingCommunityProvider$getTvShow$2$tmdbShowDeferred$1", f = "StreamingCommunityProvider.kt", l = {458}, m = "invokeSuspend")
public final class StreamingCommunityProvider$getTvShow$2$tmdbShowDeferred$1 extends v54 implements rf1 {
    final /* synthetic */ StreamingCommunityProvider.StreamingCommunityService.Show $title;
    int label;
    final /* synthetic */ StreamingCommunityProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamingCommunityProvider$getTvShow$2$tmdbShowDeferred$1(StreamingCommunityProvider.StreamingCommunityService.Show show, StreamingCommunityProvider streamingCommunityProvider, qj0<? super StreamingCommunityProvider$getTvShow$2$tmdbShowDeferred$1> qj0Var) {
        super(2, qj0Var);
        this.$title = show;
        this.this$0 = streamingCommunityProvider;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new StreamingCommunityProvider$getTvShow$2$tmdbShowDeferred$1(this.$title, this.this$0, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super TvShow> qj0Var) {
        return ((StreamingCommunityProvider$getTvShow$2$tmdbShowDeferred$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.label;
        if (i == 0) {
            o56.d(obj);
            Integer tmdbId = this.$title.getTmdbId();
            if (tmdbId == null) {
                return null;
            }
            StreamingCommunityProvider streamingCommunityProvider = this.this$0;
            int iIntValue = tmdbId.intValue();
            TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
            String language = streamingCommunityProvider.getLanguage();
            this.label = 1;
            obj = tmdbUtils.getTvShowById(iIntValue, language, this);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        return (TvShow) obj;
    }
}
