package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.df1;
import defpackage.tw1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MkissaProvider$parseSearchItems$items$2 extends u02 implements df1 {
    public static final MkissaProvider$parseSearchItems$items$2 INSTANCE = new MkissaProvider$parseSearchItems$items$2();

    public MkissaProvider$parseSearchItems$items$2() {
        super(1);
    }

    @Override // defpackage.df1
    public final Boolean invoke(tw1 tw1Var) {
        xv1.f(tw1Var, TranslateLanguage.ITALIAN);
        return Boolean.valueOf(MkissaProvider.INSTANCE.isAdultContent(tw1Var));
    }
}
