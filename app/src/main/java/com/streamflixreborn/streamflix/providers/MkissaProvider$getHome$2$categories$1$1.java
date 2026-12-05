package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.adapters.AppAdapter;
import defpackage.df1;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rn0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.v54;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.MkissaProvider$getHome$2$categories$1$1", f = "MkissaProvider.kt", l = {304}, m = "invokeSuspend")
public final class MkissaProvider$getHome$2$categories$1$1 extends v54 implements df1 {
    int label;

    public MkissaProvider$getHome$2$categories$1$1(qj0<? super MkissaProvider$getHome$2$categories$1$1> qj0Var) {
        super(1, qj0Var);
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(qj0<?> qj0Var) {
        return new MkissaProvider$getHome$2$categories$1$1(qj0Var);
    }

    @Override // defpackage.df1
    public final Object invoke(qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        return ((MkissaProvider$getHome$2$categories$1$1) create(qj0Var)).invokeSuspend(pu4.a);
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
        Map mapV = t00.v("sortBy", "Recent");
        this.label = 1;
        Object objSearchShows$default = MkissaProvider.searchShows$default(mkissaProvider, mapV, 20, 1, null, null, this, 24, null);
        return objSearchShows$default == tk0Var ? tk0Var : objSearchShows$default;
    }
}
