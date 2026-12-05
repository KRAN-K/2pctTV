package com.streamflixreborn.streamflix.extractors;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class LamovieExtractor$extract$subtitles$2 extends u02 implements df1 {
    public static final LamovieExtractor$extract$subtitles$2 INSTANCE = new LamovieExtractor$extract$subtitles$2();

    public LamovieExtractor$extract$subtitles$2() {
        super(1);
    }

    @Override // defpackage.df1
    public final Boolean invoke(Video.Subtitle subtitle) {
        xv1.f(subtitle, TranslateLanguage.ITALIAN);
        return Boolean.valueOf(!xv1.a(subtitle.getLabel(), "Upload captions"));
    }
}
