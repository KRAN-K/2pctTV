package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.b92;
import defpackage.df1;
import defpackage.j24;
import defpackage.u02;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CineHaxProvider$getTvShow$seasonNumbers$1 extends u02 implements df1 {
    public static final CineHaxProvider$getTvShow$seasonNumbers$1 INSTANCE = new CineHaxProvider$getTvShow$seasonNumbers$1();

    public CineHaxProvider$getTvShow$seasonNumbers$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final Integer invoke(y82 y82Var) {
        xv1.f(y82Var, TranslateLanguage.ITALIAN);
        return j24.k((String) ((z82) ((b92) y82Var).a()).get(1));
    }
}
