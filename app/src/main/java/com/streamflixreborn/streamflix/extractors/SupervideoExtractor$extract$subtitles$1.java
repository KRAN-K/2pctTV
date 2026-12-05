package com.streamflixreborn.streamflix.extractors;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.b92;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class SupervideoExtractor$extract$subtitles$1 extends u02 implements df1 {
    public static final SupervideoExtractor$extract$subtitles$1 INSTANCE = new SupervideoExtractor$extract$subtitles$1();

    public SupervideoExtractor$extract$subtitles$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final Video.Subtitle invoke(y82 y82Var) {
        xv1.f(y82Var, TranslateLanguage.ITALIAN);
        b92 b92Var = (b92) y82Var;
        return new Video.Subtitle((String) ((z82) b92Var.a()).get(2), (String) ((z82) b92Var.a()).get(1), false, false, 12, null);
    }
}
