package com.streamflixreborn.streamflix.utils;

import android.util.Base64;
import defpackage.b92;
import defpackage.bz1;
import defpackage.c24;
import defpackage.ic0;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kh5;
import defpackage.mi3;
import defpackage.ni3;
import defpackage.t00;
import defpackage.u80;
import defpackage.xv1;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class DecryptHelper {
    public static final DecryptHelper INSTANCE = new DecryptHelper();
    private static final mi3 encodedRegex = new mi3("<script\\s+type=\"application/json\">(.*?)</script>", ni3.DOT_MATCHES_ALL);

    private DecryptHelper() {
    }

    private final String charShift(String str, int i) {
        ArrayList arrayList = new ArrayList(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            arrayList.add(Character.valueOf((char) (str.charAt(i2) - i)));
        }
        return ic0.a0(arrayList, "", null, null, null, 62);
    }

    private final bz1 decryptF7(String str) {
        try {
            byte[] bArrDecode = Base64.decode(removeUnderscores(replacePatterns(rot13(str))), 2);
            xv1.e(bArrDecode, "decode(...)");
            Charset charset = u80.a;
            byte[] bArrDecode2 = Base64.decode(reverse(charShift(new String(bArrDecode, charset), 3)), 2);
            xv1.e(bArrDecode2, "decode(...)");
            return kh5.b(new String(bArrDecode2, charset)).h();
        } catch (Exception e) {
            System.out.println((Object) t00.z("Decryption error: ", e.getMessage()));
            return new bz1();
        }
    }

    private final String removeUnderscores(String str) {
        return k24.q(str, "_", "", false);
    }

    private final String replacePatterns(String str) {
        for (String str2 : jc0.v("@$", "^^", "~@", "%?", "*~", "!!", "#&")) {
            xv1.f(str2, "literal");
            String strQuote = Pattern.quote(str2);
            xv1.e(strQuote, "quote(...)");
            Pattern patternCompile = Pattern.compile(strQuote);
            xv1.e(patternCompile, "compile(...)");
            xv1.f(str, "input");
            str = patternCompile.matcher(str).replaceAll("_");
            xv1.e(str, "replaceAll(...)");
        }
        return str;
    }

    private final String reverse(String str) {
        return c24.X(str).toString();
    }

    private final String rot13(String str) {
        int i;
        ArrayList arrayList = new ArrayList(str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            int i3 = 65;
            if ('A' > cCharAt || cCharAt >= '[') {
                i3 = 97;
                if ('a' <= cCharAt && cCharAt < '{') {
                    i = (cCharAt - 'T') % 26;
                }
                arrayList.add(Character.valueOf(cCharAt));
            } else {
                i = (cCharAt - '4') % 26;
            }
            cCharAt = (char) (i + i3);
            arrayList.add(Character.valueOf(cCharAt));
        }
        return ic0.a0(arrayList, "", null, null, null, 62);
    }

    public final bz1 decrypt(String str) {
        xv1.f(str, "encodedString");
        return decryptF7(str);
    }

    public final String findEncodedRegex(String str) {
        xv1.f(str, "source");
        b92 b92VarB = encodedRegex.b(str);
        if (b92VarB != null) {
            return (String) ic0.W(1, b92VarB.a());
        }
        return null;
    }
}
