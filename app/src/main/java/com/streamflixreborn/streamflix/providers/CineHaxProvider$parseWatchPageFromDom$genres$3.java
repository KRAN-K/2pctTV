package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Genre;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CineHaxProvider$parseWatchPageFromDom$genres$3 extends u02 implements df1 {
    public static final CineHaxProvider$parseWatchPageFromDom$genres$3 INSTANCE = new CineHaxProvider$parseWatchPageFromDom$genres$3();

    public CineHaxProvider$parseWatchPageFromDom$genres$3() {
        super(1);
    }

    @Override // defpackage.df1
    public final Genre invoke(String str) {
        xv1.f(str, TranslateLanguage.ITALIAN);
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        return new Genre(lowerCase, str, null, 4, null);
    }
}
