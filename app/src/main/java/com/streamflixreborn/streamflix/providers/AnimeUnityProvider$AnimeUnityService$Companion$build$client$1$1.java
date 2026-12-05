package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.c24;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimeUnityProvider$AnimeUnityService$Companion$build$client$1$1 extends u02 implements df1 {
    public static final AnimeUnityProvider$AnimeUnityService$Companion$build$client$1$1 INSTANCE = new AnimeUnityProvider$AnimeUnityService$Companion$build$client$1$1();

    public AnimeUnityProvider$AnimeUnityService$Companion$build$client$1$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final CharSequence invoke(String str) {
        xv1.f(str, TranslateLanguage.ITALIAN);
        return c24.i0(str, ";", str);
    }
}
