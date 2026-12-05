package com.streamflixreborn.streamflix.extractors;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.df1;
import defpackage.qw2;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class StreamWishExtractor$extract$source$3 extends u02 implements df1 {
    public static final StreamWishExtractor$extract$source$3 INSTANCE = new StreamWishExtractor$extract$source$3();

    public StreamWishExtractor$extract$source$3() {
        super(1);
    }

    @Override // defpackage.df1
    public final String invoke(qw2 qw2Var) {
        xv1.f(qw2Var, TranslateLanguage.ITALIAN);
        return (String) qw2Var.S;
    }
}
