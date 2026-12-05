package com.streamflixreborn.streamflix.providers;

import defpackage.bx0;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.v54;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider$getHome$2$1$moviesAsync$1", f = "Cine24hProvider.kt", l = {83}, m = "invokeSuspend")
public final class Cine24hProvider$getHome$2$1$moviesAsync$1 extends v54 implements rf1 {
    int label;

    public Cine24hProvider$getHome$2$1$moviesAsync$1(qj0<? super Cine24hProvider$getHome$2$1$moviesAsync$1> qj0Var) {
        super(2, qj0Var);
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new Cine24hProvider$getHome$2$1$moviesAsync$1(qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super bx0> qj0Var) {
        return ((Cine24hProvider$getHome$2$1$moviesAsync$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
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
        Cine24hProvider cine24hProvider = Cine24hProvider.INSTANCE;
        String strP = t00.p(cine24hProvider.getBaseUrl(), "/estrenos/?type=movies");
        this.label = 1;
        Object document = cine24hProvider.getDocument(strP, this);
        return document == tk0Var ? tk0Var : document;
    }
}
