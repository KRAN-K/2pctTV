package com.streamflixreborn.streamflix.providers;

import defpackage.bx0;
import defpackage.dm3;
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
@rn0(c = "com.streamflixreborn.streamflix.providers.JKAnimeProvider$getHome$2$home$1", f = "JKAnimeProvider.kt", l = {78}, m = "invokeSuspend")
public final class JKAnimeProvider$getHome$2$home$1 extends v54 implements rf1 {
    private /* synthetic */ Object L$0;
    int label;

    public JKAnimeProvider$getHome$2$home$1(qj0<? super JKAnimeProvider$getHome$2$home$1> qj0Var) {
        super(2, qj0Var);
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        JKAnimeProvider$getHome$2$home$1 jKAnimeProvider$getHome$2$home$1 = new JKAnimeProvider$getHome$2$home$1(qj0Var);
        jKAnimeProvider$getHome$2$home$1.L$0 = obj;
        return jKAnimeProvider$getHome$2$home$1;
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super bx0> qj0Var) {
        return ((JKAnimeProvider$getHome$2$home$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        tk0 tk0Var = tk0.R;
        int i = this.label;
        try {
            if (i == 0) {
                o56.d(obj);
                JKAnimeProvider jKAnimeProvider = JKAnimeProvider.INSTANCE;
                String baseUrl = jKAnimeProvider.getBaseUrl();
                this.label = 1;
                obj = jKAnimeProvider.getPage(baseUrl, this);
                if (obj == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
            }
            objA = (bx0) obj;
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            return null;
        }
        return objA;
    }
}
