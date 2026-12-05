package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.TvShow;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SeriesTurcasProvider$getTvShow$recommendations$5 extends u02 implements df1 {
    public static final SeriesTurcasProvider$getTvShow$recommendations$5 INSTANCE = new SeriesTurcasProvider$getTvShow$recommendations$5();

    public SeriesTurcasProvider$getTvShow$recommendations$5() {
        super(1);
    }

    @Override // defpackage.df1
    public final String invoke(TvShow tvShow) {
        xv1.f(tvShow, TranslateLanguage.ITALIAN);
        return tvShow.getId();
    }
}
