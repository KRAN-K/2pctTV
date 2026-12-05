package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.Show;
import defpackage.df1;
import defpackage.ic0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.lv1;
import defpackage.mv1;
import defpackage.q46;
import defpackage.rw1;
import defpackage.tw1;
import defpackage.u02;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MkissaProvider$parseSearchItems$items$3 extends u02 implements df1 {
    public static final MkissaProvider$parseSearchItems$items$3 INSTANCE = new MkissaProvider$parseSearchItems$items$3();

    public MkissaProvider$parseSearchItems$items$3() {
        super(1);
    }

    @Override // defpackage.df1
    public final Show invoke(tw1 tw1Var) {
        xv1.f(tw1Var, "show");
        MkissaProvider mkissaProvider = MkissaProvider.INSTANCE;
        mkissaProvider.displayTitleOrNull(tw1Var);
        mkissaProvider.stringOrNull(tw1Var, "type");
        rw1 rw1VarS = tw1Var.s("genres");
        mv1 mv1VarH = q46.h(0, rw1VarS != null ? rw1VarS.R.size() : 0);
        ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
        Iterator it = mv1VarH.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it;
            if (!lv1Var.T) {
                break;
            }
            int iNextInt = lv1Var.nextInt();
            rw1 rw1VarS2 = tw1Var.s("genres");
            xv1.c(rw1VarS2);
            arrayList.add(rw1VarS2.k(iNextInt, ""));
        }
        ic0.a0(arrayList, ",", null, null, null, 62);
        Object objO = tw1Var.o("isAdult");
        MkissaProvider mkissaProvider2 = MkissaProvider.INSTANCE;
        mkissaProvider2.stringOrNull(tw1Var, "_id");
        Objects.toString(objO);
        return k24.n(mkissaProvider2.stringOrNull(tw1Var, "type"), "Movie") ? mkissaProvider2.toMovieOrNull(tw1Var, true) : mkissaProvider2.toTvShow(tw1Var, false);
    }
}
