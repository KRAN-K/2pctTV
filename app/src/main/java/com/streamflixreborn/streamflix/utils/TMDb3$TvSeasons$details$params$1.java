package com.streamflixreborn.streamflix.utils;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TMDb3$TvSeasons$details$params$1 extends u02 implements df1 {
    public static final TMDb3$TvSeasons$details$params$1 INSTANCE = new TMDb3$TvSeasons$details$params$1();

    public TMDb3$TvSeasons$details$params$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final CharSequence invoke(TMDb3.Params.AppendToResponse.TvSeason tvSeason) {
        xv1.f(tvSeason, TranslateLanguage.ITALIAN);
        return tvSeason.getValue();
    }
}
