package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.Movie;
import defpackage.bx0;
import defpackage.c11;
import defpackage.f11;
import defpackage.kc0;
import defpackage.l46;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.v54;
import defpackage.x26;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider$getHome$featured$1", f = "FilmPalastProvider.kt", l = {83}, m = "invokeSuspend")
public final class FilmPalastProvider$getHome$featured$1 extends v54 implements rf1 {
    final /* synthetic */ bx0 $document;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilmPalastProvider$getHome$featured$1(bx0 bx0Var, qj0<? super FilmPalastProvider$getHome$featured$1> qj0Var) {
        super(2, qj0Var);
        this.$document = bx0Var;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        FilmPalastProvider$getHome$featured$1 filmPalastProvider$getHome$featured$1 = new FilmPalastProvider$getHome$featured$1(this.$document, qj0Var);
        filmPalastProvider$getHome$featured$1.L$0 = obj;
        return filmPalastProvider$getHome$featured$1;
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super List<Movie>> qj0Var) {
        return ((FilmPalastProvider$getHome$featured$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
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
        sk0 sk0Var = (sk0) this.L$0;
        f11 f11VarA0 = this.$document.a0("div.headerslider ul#sliderDla li");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = f11VarA0.get(i2);
            i2++;
            arrayList.add(l46.a(sk0Var, null, new FilmPalastProvider$getHome$featured$1$1$1((c11) obj2, null), 3));
        }
        this.label = 1;
        Object objC = x26.c(arrayList, this);
        return objC == tk0Var ? tk0Var : objC;
    }
}
