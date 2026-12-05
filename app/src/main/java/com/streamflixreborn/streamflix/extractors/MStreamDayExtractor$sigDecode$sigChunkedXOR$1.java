package com.streamflixreborn.streamflix.extractors;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class MStreamDayExtractor$sigDecode$sigChunkedXOR$1 extends u02 implements df1 {
    public static final MStreamDayExtractor$sigDecode$sigChunkedXOR$1 INSTANCE = new MStreamDayExtractor$sigDecode$sigChunkedXOR$1();

    public MStreamDayExtractor$sigDecode$sigChunkedXOR$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final CharSequence invoke(String str) {
        xv1.f(str, TranslateLanguage.ITALIAN);
        return String.valueOf((char) (Integer.parseInt(str, 16) ^ 2));
    }
}
