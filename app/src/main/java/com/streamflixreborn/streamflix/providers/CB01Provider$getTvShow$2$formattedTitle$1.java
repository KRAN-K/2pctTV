package com.streamflixreborn.streamflix.providers;

import defpackage.df1;
import defpackage.p66;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class CB01Provider$getTvShow$2$formattedTitle$1 extends u02 implements df1 {
    public static final CB01Provider$getTvShow$2$formattedTitle$1 INSTANCE = new CB01Provider$getTvShow$2$formattedTitle$1();

    public CB01Provider$getTvShow$2$formattedTitle$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final CharSequence invoke(String str) {
        xv1.f(str, "word");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        sb.append((Object) (Character.isLowerCase(cCharAt) ? p66.e(cCharAt) : String.valueOf(cCharAt)));
        String strSubstring = str.substring(1);
        xv1.e(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }
}
