package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.df1;
import defpackage.sc0;
import defpackage.u02;
import defpackage.xv1;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class MkissaProvider$getGenre$name$1 extends u02 implements df1 {
    public static final MkissaProvider$getGenre$name$1 INSTANCE = new MkissaProvider$getGenre$name$1();

    public MkissaProvider$getGenre$name$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final CharSequence invoke(String str) {
        xv1.f(str, TranslateLanguage.ITALIAN);
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(str.charAt(0));
        xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
        sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
        return sc0.e(str, 1, "substring(...)", sb);
    }
}
