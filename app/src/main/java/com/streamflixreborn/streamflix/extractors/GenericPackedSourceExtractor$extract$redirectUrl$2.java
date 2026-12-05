package com.streamflixreborn.streamflix.extractors;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class GenericPackedSourceExtractor$extract$redirectUrl$2 extends u02 implements df1 {
    final /* synthetic */ GenericPackedSourceExtractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericPackedSourceExtractor$extract$redirectUrl$2(GenericPackedSourceExtractor genericPackedSourceExtractor) {
        super(1);
        this.this$0 = genericPackedSourceExtractor;
    }

    @Override // defpackage.df1
    public final String invoke(String str) {
        xv1.f(str, TranslateLanguage.ITALIAN);
        return this.this$0.findRedirectUrl(str);
    }
}
