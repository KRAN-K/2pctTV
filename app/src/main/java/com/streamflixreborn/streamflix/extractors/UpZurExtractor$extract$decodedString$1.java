package com.streamflixreborn.streamflix.extractors;

import defpackage.df1;
import defpackage.k24;
import defpackage.p66;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class UpZurExtractor$extract$decodedString$1 extends u02 implements df1 {
    public static final UpZurExtractor$extract$decodedString$1 INSTANCE = new UpZurExtractor$extract$decodedString$1();

    public UpZurExtractor$extract$decodedString$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final CharSequence invoke(String str) {
        xv1.f(str, "part");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            if (k24.t(str, i, "\\x", false) && i + 3 < str.length()) {
                int i2 = i + 2;
                i += 4;
                String strSubstring = str.substring(i2, i);
                xv1.e(strSubstring, "substring(...)");
                p66.a(16);
                sb.append((char) Integer.parseInt(strSubstring, 16));
            } else if (!k24.t(str, i, "\\u", false) || i + 5 >= str.length()) {
                sb.append(str.charAt(i));
                i++;
            } else {
                int i3 = i + 2;
                i += 6;
                String strSubstring2 = str.substring(i3, i);
                xv1.e(strSubstring2, "substring(...)");
                p66.a(16);
                sb.append((char) Integer.parseInt(strSubstring2, 16));
            }
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }
}
