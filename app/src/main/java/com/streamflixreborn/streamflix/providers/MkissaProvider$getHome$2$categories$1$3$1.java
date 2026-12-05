package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.adapters.AppAdapter;
import defpackage.df1;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rn0;
import defpackage.tk0;
import defpackage.v54;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider$getHome$2$categories$1$3$1", f = "MkissaProvider.kt", l = {311}, m = "invokeSuspend")
public final class MkissaProvider$getHome$2$categories$1$3$1 extends v54 implements df1 {
    final /* synthetic */ MkissaProvider.HomeTag $tag;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MkissaProvider$getHome$2$categories$1$3$1(MkissaProvider.HomeTag homeTag, qj0<? super MkissaProvider$getHome$2$categories$1$3$1> qj0Var) {
        super(1, qj0Var);
        this.$tag = homeTag;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(qj0<?> qj0Var) {
        return new MkissaProvider$getHome$2$categories$1$3$1(this.$tag, qj0Var);
    }

    @Override // defpackage.df1
    public final Object invoke(qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        return ((MkissaProvider$getHome$2$categories$1$3$1) create(qj0Var)).invokeSuspend(pu4.a);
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
        MkissaProvider mkissaProvider = MkissaProvider.INSTANCE;
        String slug = this.$tag.getSlug();
        String name = this.$tag.getName();
        String tagType = this.$tag.getTagType();
        this.label = 1;
        Object objTagShows = mkissaProvider.tagShows(slug, name, tagType, 20, 1, this);
        return objTagShows == tk0Var ? tk0Var : objTagShows;
    }
}
