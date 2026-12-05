package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.utils.JsUnpacker;
import defpackage.c11;
import defpackage.df1;
import defpackage.u02;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class GenericPackedSourceExtractor$extract$redirectUrl$1 extends u02 implements df1 {
    public static final GenericPackedSourceExtractor$extract$redirectUrl$1 INSTANCE = new GenericPackedSourceExtractor$extract$redirectUrl$1();

    public GenericPackedSourceExtractor$extract$redirectUrl$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final String invoke(c11 c11Var) {
        return new JsUnpacker(c11Var.V()).unpack();
    }
}
