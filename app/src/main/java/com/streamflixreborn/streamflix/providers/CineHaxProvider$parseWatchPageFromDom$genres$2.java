package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CineHaxProvider$parseWatchPageFromDom$genres$2 extends u02 implements df1 {
    public static final CineHaxProvider$parseWatchPageFromDom$genres$2 INSTANCE = new CineHaxProvider$parseWatchPageFromDom$genres$2();

    public CineHaxProvider$parseWatchPageFromDom$genres$2() {
        super(1);
    }

    @Override // defpackage.df1
    public final Boolean invoke(String str) {
        xv1.f(str, TranslateLanguage.ITALIAN);
        return Boolean.valueOf(str.length() > 0);
    }
}
