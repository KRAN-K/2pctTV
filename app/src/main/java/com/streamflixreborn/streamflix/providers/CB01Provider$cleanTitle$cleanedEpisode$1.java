package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.b92;
import defpackage.c24;
import defpackage.df1;
import defpackage.ic0;
import defpackage.k24;
import defpackage.u02;
import defpackage.xv1;
import defpackage.y82;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CB01Provider$cleanTitle$cleanedEpisode$1 extends u02 implements df1 {
    public static final CB01Provider$cleanTitle$cleanedEpisode$1 INSTANCE = new CB01Provider$cleanTitle$cleanedEpisode$1();

    public CB01Provider$cleanTitle$cleanedEpisode$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final CharSequence invoke(y82 y82Var) {
        xv1.f(y82Var, TranslateLanguage.MARATHI);
        String str = (String) ic0.W(1, ((b92) y82Var).a());
        String string = str != null ? c24.p0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        return k24.u(string, "sub", true) ? " - ".concat(string) : "";
    }
}
