package com.streamflixreborn.streamflix.utils;

import defpackage.ej0;
import defpackage.pw4;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class AADecoder {
    public static String decode(String str, boolean z) {
        String[] strArrSplit;
        String str2;
        String str3;
        int i;
        String strReplaceAll = str.replaceAll("\\s+|/\\*.*?\\*/", "");
        if (z) {
            strArrSplit = strReplaceAll.split("\\+\\(ﾟɆﾟ\\)\\[ﾟoﾟ]")[1].split("\\+\\(ﾟɆﾟ\\)\\[ﾟεﾟ]\\+");
            str3 = "ღ";
            str2 = "(ﾟɆﾟ)[ﾟΘﾟ]";
        } else {
            strArrSplit = strReplaceAll.split("\\+\\(ﾟДﾟ\\)\\[ﾟoﾟ]")[1].split("\\+\\(ﾟДﾟ\\)\\[ﾟεﾟ]\\+");
            str2 = "(ﾟДﾟ)['0']";
            str3 = "c";
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 1;
        while (true) {
            i = 0;
            if (i2 >= strArrSplit.length) {
                break;
            }
            String strReplaceAll2 = strArrSplit[i2].replace("(oﾟｰﾟo)", "u").replace(str3, "0").replace(str2, "c").replace("ﾟΘﾟ", "1").replace("!+[]", "1").replace("-~", "1+").replace("o", "3").replace("_", "3").replace("ﾟｰﾟ", "4").replace("(+", "(").replaceAll("\\((\\d)\\)", "$1");
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            char[] charArray = strReplaceAll2.toCharArray();
            int length = charArray.length;
            while (i < length) {
                sb3.append(charArray[i]);
                try {
                    sb2.append(eval(sb3.toString()));
                    sb3 = new StringBuilder();
                } catch (Exception unused) {
                }
                i++;
            }
            if (sb2.length() > 0) {
                sb.append((CharSequence) sb2);
                sb.append("|");
            }
            i2++;
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        String[] strArrSplit2 = sb.toString().replace("+", "").split("\\|");
        StringBuilder sb4 = new StringBuilder();
        int length2 = strArrSplit2.length;
        while (i < length2) {
            sb4.append((char) Integer.parseInt(strArrSplit2[i], 8));
            i++;
        }
        return toStringCases(sb4.toString());
    }

    public static String decodeWithRhino(String str) {
        Object[] objArr = ej0.R;
        int i = pw4.a;
        throw null;
    }

    public static int eval(String str) {
        try {
            Object[] objArr = ej0.R;
            int i = pw4.a;
            throw null;
        } catch (Throwable unused) {
            Object[] objArr2 = ej0.R;
            int i2 = pw4.a;
            throw null;
        }
    }

    private static String toString(int i, int i2) {
        if (i < i2) {
            return String.valueOf("0123456789abcdefghijklmnopqrstuvwxyz".charAt(i));
        }
        return toString(i / i2, i2) + "0123456789abcdefghijklmnopqrstuvwxyz".charAt(i % i2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x004f, please report this as an issue */
    private static String toStringCases(String str) {
        boolean z;
        String str2;
        Matcher matcher;
        int i;
        int i2;
        String string;
        if (str.contains(".toString(")) {
            if (str.contains("+(")) {
                Matcher matcher2 = Pattern.compile(".toString...([0-9]+).", 32).matcher(str);
                if (matcher2.find()) {
                    str2 = "+" + matcher2.group(1);
                    z = true;
                } else {
                    z = true;
                }
                matcher = Pattern.compile("..([0-9]),([0-9]+).", 32).matcher(str);
                while (matcher.find()) {
                    String strGroup = matcher.group(2);
                    Objects.requireNonNull(strGroup);
                    i = Integer.parseInt(strGroup);
                    i2 = Integer.parseInt(matcher.group(1) + str2);
                    string = toString(i, i2);
                    if (z) {
                        str = str.replace("(" + i2 + "," + i + ")", string).replace("\"", "").replace("+", "");
                    } else {
                        str = str.replace(i + ".0.toString(" + i2 + ")", string).replace("'", "").replace("+", "");
                    }
                }
            } else {
                z = false;
            }
            str2 = "";
            matcher = Pattern.compile("..([0-9]),([0-9]+).", 32).matcher(str);
            while (matcher.find()) {
                String strGroup2 = matcher.group(2);
                Objects.requireNonNull(strGroup2);
                i = Integer.parseInt(strGroup2);
                i2 = Integer.parseInt(matcher.group(1) + str2);
                string = toString(i, i2);
                if (z) {
                    str = str.replace("(" + i2 + "," + i + ")", string).replace("\"", "").replace("+", "");
                } else {
                    str = str.replace(i + ".0.toString(" + i2 + ")", string).replace("'", "").replace("+", "");
                }
            }
        }
        return str;
    }
}
