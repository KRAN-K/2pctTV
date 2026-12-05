package com.streamflixreborn.streamflix.extractors;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.b92;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;
import defpackage.y82;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class RabbitstreamExtractor$MegacloudExtractor$getToken$3 extends u02 implements df1 {
    public static final RabbitstreamExtractor$MegacloudExtractor$getToken$3 INSTANCE = new RabbitstreamExtractor$MegacloudExtractor$getToken$3();

    public RabbitstreamExtractor$MegacloudExtractor$getToken$3() {
        super(1);
    }

    @Override // defpackage.df1
    public final String invoke(y82 y82Var) {
        xv1.f(y82Var, TranslateLanguage.ITALIAN);
        return ((b92) y82Var).c();
    }
}
