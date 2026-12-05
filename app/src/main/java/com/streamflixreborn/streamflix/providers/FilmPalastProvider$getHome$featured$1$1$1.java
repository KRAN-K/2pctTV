package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.utils.TmdbUtils;
import defpackage.c11;
import defpackage.c24;
import defpackage.f11;
import defpackage.i24;
import defpackage.ic0;
import defpackage.k24;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.v54;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.FilmPalastProvider$getHome$featured$1$1$1", f = "FilmPalastProvider.kt", l = {71}, m = "invokeSuspend")
public final class FilmPalastProvider$getHome$featured$1$1$1 extends v54 implements rf1 {
    final /* synthetic */ c11 $li;
    double D$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilmPalastProvider$getHome$featured$1$1$1(c11 c11Var, qj0<? super FilmPalastProvider$getHome$featured$1$1$1> qj0Var) {
        super(2, qj0Var);
        this.$li = c11Var;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new FilmPalastProvider$getHome$featured$1$1$1(this.$li, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super Movie> qj0Var) {
        return ((FilmPalastProvider$getHome$featured$1$1$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        double dDoubleValue;
        Object movie$default;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Double dG;
        String strD0;
        String str6;
        tk0 tk0Var = tk0.R;
        int i = this.label;
        if (i == 0) {
            o56.d(obj);
            String strL = this.$li.a0("span.title.rb").l();
            String strE = this.$li.a0("a.moviSliderPlay").e("href");
            xv1.c(strE);
            String strH0 = c24.h0(strE, "/");
            String strE2 = this.$li.a0("a img").e("src");
            xv1.c(strE2);
            if (k24.u(strE2, "/", false)) {
                strE2 = "https://filmpalast.to".concat(strE2);
            }
            String str7 = strE2;
            String strL2 = this.$li.a0("div.moviedescription").l();
            String strL3 = this.$li.a0("span.releasedate b").l();
            f11 f11VarA0 = this.$li.a0("span.views b");
            xv1.e(f11VarA0, "select(...)");
            c11 c11Var = (c11) ic0.c0(f11VarA0);
            String string = (c11Var == null || (strD0 = c11Var.d0()) == null || (str6 = (String) c24.a0(strD0, new String[]{"/"}, 0, 6).get(1)) == null) ? null : c24.p0(str6).toString();
            dDoubleValue = (string == null || (dG = i24.g(string)) == null) ? 0.0d : dG.doubleValue();
            TmdbUtils tmdbUtils = TmdbUtils.INSTANCE;
            xv1.c(strL);
            String language = FilmPalastProvider.INSTANCE.getLanguage();
            this.L$0 = strL;
            this.L$1 = strH0;
            this.L$2 = str7;
            this.L$3 = strL2;
            this.L$4 = strL3;
            this.D$0 = dDoubleValue;
            this.label = 1;
            movie$default = TmdbUtils.getMovie$default(tmdbUtils, strL, null, language, this, 2, null);
            if (movie$default == tk0Var) {
                return tk0Var;
            }
            str = strL;
            str2 = strH0;
            str3 = str7;
            str4 = strL2;
            str5 = strL3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            double d = this.D$0;
            String str8 = (String) this.L$4;
            String str9 = (String) this.L$3;
            String str10 = (String) this.L$2;
            String str11 = (String) this.L$1;
            String str12 = (String) this.L$0;
            o56.d(obj);
            dDoubleValue = d;
            str5 = str8;
            str4 = str9;
            str3 = str10;
            str2 = str11;
            str = str12;
            movie$default = obj;
        }
        Movie movie = (Movie) movie$default;
        xv1.c(str);
        return new Movie(str2, str, str4, str5, null, null, null, new Double(dDoubleValue), str3, movie != null ? movie.getBanner() : null, null, null, null, null, null, null, false, 130160, null);
    }
}
