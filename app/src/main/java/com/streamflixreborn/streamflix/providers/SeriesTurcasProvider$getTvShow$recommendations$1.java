package com.streamflixreborn.streamflix.providers;

import defpackage.c11;
import defpackage.c24;
import defpackage.df1;
import defpackage.u02;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SeriesTurcasProvider$getTvShow$recommendations$1 extends u02 implements df1 {
    public static final SeriesTurcasProvider$getTvShow$recommendations$1 INSTANCE = new SeriesTurcasProvider$getTvShow$recommendations$1();

    public SeriesTurcasProvider$getTvShow$recommendations$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final Boolean invoke(c11 c11Var) {
        String strD0;
        c11 c11VarB0 = c11Var.b0(".heading h2");
        boolean z = false;
        if (c11VarB0 != null && (strD0 = c11VarB0.d0()) != null && c24.w(strD0, "Más Series", true)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
