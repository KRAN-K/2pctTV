package com.streamflixreborn.streamflix.utils;

import android.util.Log;
import com.google.mlkit.common.MlKitException;
import defpackage.c24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.p66;
import defpackage.tp0;
import defpackage.v66;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class JsUnpacker {
    public static final Companion Companion = new Companion(null);
    private static final List<Integer> c;
    private static final List<Integer> z;
    private String packedJS;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final List<Integer> getC() {
            return JsUnpacker.c;
        }

        public final List<Integer> getZ() {
            return JsUnpacker.z;
        }

        public final String load(String str) {
            xv1.f(str, "<this>");
            try {
                try {
                    int size = getC().size();
                    for (int i = 0; i < size; i++) {
                        str = getC().get(i % 4).intValue() > 270 ? str + getC().get(i % 3) : str + ((char) getC().get(i).intValue());
                    }
                    String strSubstring = str.substring(str.length() - getC().size(), str.length());
                    xv1.e(strSubstring, "substring(...)");
                    return Class.forName(strSubstring).getName();
                } catch (Exception unused) {
                    return null;
                }
            } catch (Exception unused2) {
                String strValueOf = String.valueOf((char) getC().get(2).intValue());
                int size2 = getZ().size();
                for (int i2 = 0; i2 < size2; i2++) {
                    strValueOf = strValueOf + ((char) getZ().get(i2).intValue());
                }
                String strSubstring2 = strValueOf.substring(1, strValueOf.length());
                xv1.e(strSubstring2, "substring(...)");
                return Class.forName(strSubstring2).getName();
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public final class Unbase {
        private final String ALPHABET_62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        private final String ALPHABET_95 = " !\"#$%&\\'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\\\]^_`abcdefghijklmnopqrstuvwxyz{|}~";
        private String alphabet;
        private HashMap<String, Integer> dictionary;
        private final int radix;

        public Unbase(int i) {
            this.radix = i;
            if (i > 36) {
                int i2 = 0;
                if (i < 62) {
                    String strSubstring = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".substring(0, i);
                    xv1.e(strSubstring, "substring(...)");
                    this.alphabet = strSubstring;
                } else if (63 <= i && i < 95) {
                    String strSubstring2 = " !\"#$%&\\'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\\\]^_`abcdefghijklmnopqrstuvwxyz{|}~".substring(0, i);
                    xv1.e(strSubstring2, "substring(...)");
                    this.alphabet = strSubstring2;
                } else if (i == 62) {
                    this.alphabet = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
                } else if (i == 95) {
                    this.alphabet = " !\"#$%&\\'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\\\]^_`abcdefghijklmnopqrstuvwxyz{|}~";
                }
                this.dictionary = new HashMap<>(95);
                String str = this.alphabet;
                xv1.c(str);
                int length = str.length();
                while (i2 < length) {
                    Integer numValueOf = Integer.valueOf(i2);
                    HashMap<String, Integer> map = this.dictionary;
                    xv1.c(map);
                    String str2 = this.alphabet;
                    xv1.c(str2);
                    int i3 = i2 + 1;
                    String strSubstring3 = str2.substring(i2, i3);
                    xv1.e(strSubstring3, "substring(...)");
                    map.put(strSubstring3, numValueOf);
                    i2 = i3;
                }
            }
        }

        public final int unbase(String str) {
            xv1.f(str, "str");
            if (this.alphabet == null) {
                int i = this.radix;
                p66.a(i);
                return Integer.parseInt(str, i);
            }
            String string = new StringBuilder(str).reverse().toString();
            xv1.e(string, "toString(...)");
            int length = string.length();
            int i2 = 0;
            int iDoubleValue = 0;
            while (i2 < length) {
                double dPow = Math.pow(this.radix, i2);
                HashMap<String, Integer> map = this.dictionary;
                xv1.c(map);
                int i3 = i2 + 1;
                String strSubstring = string.substring(i2, i3);
                xv1.e(strSubstring, "substring(...)");
                Integer num = map.get(strSubstring);
                xv1.c(num);
                iDoubleValue += (int) (num.doubleValue() * dPow);
                i2 = i3;
            }
            return iDoubleValue;
        }
    }

    static {
        Integer numValueOf = Integer.valueOf(MlKitException.NOT_ENOUGH_SPACE);
        c = jc0.v(99, 111, 109, 46, 103, 111, 111, 103, 108, numValueOf, 46, 97, 110, 100, 114, 111, 105, 100, 46, 103, 109, 115, 46, 97, 100, 115, 46, 77, 111, 98, 105, 108, numValueOf, 65, 100, 115);
        z = jc0.v(99, 111, 109, 46, Integer.valueOf(MlKitException.MODEL_HASH_MISMATCH), 97, 99, numValueOf, 98, 111, 111, 107, 46, 97, 100, 115, 46, 65, 100);
    }

    public JsUnpacker(String str) {
        this.packedJS = str;
    }

    public final boolean detect() {
        String str = this.packedJS;
        xv1.c(str);
        return Pattern.compile("eval\\(function\\(p,a,c,k,e,[rd]").matcher(k24.q(str, " ", "", false)).find();
    }

    public final String unpack() {
        List listP;
        int i;
        int i2;
        try {
            Matcher matcher = Pattern.compile("\\}\\s*\\('(.*)',\\s*(.*?),\\s*(\\d+),\\s*'(.*?)'\\.split\\('\\|'\\)", 32).matcher(this.packedJS);
            if (!matcher.find() || matcher.groupCount() != 4) {
                return null;
            }
            String strGroup = matcher.group(1);
            xv1.e(strGroup, "group(...)");
            String strQ = k24.q(strGroup, "\\'", "'", false);
            String strGroup2 = matcher.group(2);
            String strGroup3 = matcher.group(3);
            String strGroup4 = matcher.group(4);
            xv1.e(strGroup4, "group(...)");
            Pattern patternCompile = Pattern.compile("\\|");
            xv1.e(patternCompile, "compile(...)");
            c24.W(0);
            Matcher matcher2 = patternCompile.matcher(strGroup4);
            if (matcher2.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(strGroup4.subSequence(iEnd, matcher2.start()).toString());
                    iEnd = matcher2.end();
                } while (matcher2.find());
                arrayList.add(strGroup4.subSequence(iEnd, strGroup4.length()).toString());
                listP = arrayList;
            } else {
                listP = v66.p(strGroup4.toString());
            }
            String[] strArr = (String[]) listP.toArray(new String[0]);
            try {
                xv1.c(strGroup2);
                i = Integer.parseInt(strGroup2);
            } catch (Exception unused) {
                i = 36;
            }
            try {
                xv1.c(strGroup3);
                i2 = Integer.parseInt(strGroup3);
            } catch (Exception unused2) {
                i2 = 0;
            }
            if (strArr.length != i2) {
                throw new Exception("Unknown p.a.c.k.e.r. encoding");
            }
            Unbase unbase = new Unbase(i);
            Matcher matcher3 = Pattern.compile("\\b\\w+\\b").matcher(strQ);
            StringBuilder sb = new StringBuilder(strQ);
            int length = 0;
            while (matcher3.find()) {
                String strGroup5 = matcher3.group(0);
                try {
                    xv1.c(strGroup5);
                    int iUnbase = unbase.unbase(strGroup5);
                    String str = (iUnbase >= strArr.length || iUnbase < 0) ? null : strArr[iUnbase];
                    if (str != null && str.length() > 0) {
                        sb.replace(matcher3.start() + length, matcher3.end() + length, str);
                        length += str.length() - strGroup5.length();
                    }
                } catch (Exception unused3) {
                }
            }
            return sb.toString();
        } catch (Exception e) {
            Log.e("JsUnpacker", "unpack: ", e);
            return null;
        }
    }
}
