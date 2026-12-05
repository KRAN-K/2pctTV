package defpackage;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class b56 {
    public static final b92 a(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new b92(matcher, charSequence);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0067 A[EDGE_INSN: B:109:0x0067->B:22:0x0067 BREAK  A[LOOP:2: B:16:0x0049->B:20:0x005a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:20:0x005a A[LOOP:2: B:16:0x0049->B:20:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:54:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x0119  */
    /* JADX WARN: Code duplicated, block: B:58:0x0121  */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    /* JADX WARN: Code duplicated, block: B:61:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0136  */
    /* JADX WARN: Code duplicated, block: B:65:0x013f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0144  */
    /* JADX WARN: Code duplicated, block: B:68:0x014c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0151  */
    /* JADX WARN: Code duplicated, block: B:71:0x0159  */
    /* JADX WARN: Code duplicated, block: B:72:0x015e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0166  */
    /* JADX WARN: Code duplicated, block: B:75:0x016b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0173  */
    /* JADX WARN: Code duplicated, block: B:78:0x017b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0183  */
    /* JADX WARN: Code duplicated, block: B:81:0x0189  */
    /* JADX WARN: Code duplicated, block: B:83:0x0192  */
    /* JADX WARN: Code duplicated, block: B:84:0x0198  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ae  */
    public static ez b(sk1 sk1Var) {
        int i;
        int length;
        int length2;
        int i2;
        String string;
        String string2;
        int length3;
        sk1 sk1Var2 = sk1Var;
        int size = sk1Var2.size();
        int i3 = 0;
        boolean z = true;
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        int iX = -1;
        int iX2 = -1;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int iX3 = -1;
        int iX4 = -1;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (i3 < size) {
            String strE = sk1Var2.e(i3);
            String strH = sk1Var2.h(i3);
            if (k24.n(strE, "Cache-Control")) {
                if (str == null) {
                    str = strH;
                }
                i = 0;
                while (i < strH.length()) {
                    length = strH.length();
                    length2 = i;
                    while (true) {
                        if (length2 < length) {
                            i2 = size;
                            length2 = strH.length();
                            break;
                        }
                        i2 = size;
                        if (c24.x("=,;", strH.charAt(length2))) {
                            break;
                        }
                        length2++;
                        size = i2;
                    }
                    String strSubstring = strH.substring(i, length2);
                    xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    string = c24.p0(strSubstring).toString();
                    if (length2 != strH.length() || strH.charAt(length2) == ',' || strH.charAt(length2) == ';') {
                        i = length2 + 1;
                        string2 = null;
                    } else {
                        int length4 = length2 + 1;
                        byte[] bArr = kw4.a;
                        int length5 = strH.length();
                        while (true) {
                            if (length4 >= length5) {
                                length4 = strH.length();
                                break;
                            }
                            char cCharAt = strH.charAt(length4);
                            int i4 = length5;
                            if (cCharAt != ' ' && cCharAt != '\t') {
                                break;
                            }
                            length4++;
                            length5 = i4;
                        }
                        if (length4 >= strH.length() || strH.charAt(length4) != '\"') {
                            int length6 = strH.length();
                            int i5 = length4;
                            while (true) {
                                if (i5 >= length6) {
                                    length3 = strH.length();
                                    break;
                                }
                                int i6 = length6;
                                int i7 = i5;
                                if (c24.x(",;", strH.charAt(i5))) {
                                    length3 = i7;
                                    break;
                                }
                                i5 = i7 + 1;
                                length6 = i6;
                            }
                            String strSubstring2 = strH.substring(length4, length3);
                            xv1.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                            string2 = c24.p0(strSubstring2).toString();
                            i = length3;
                        } else {
                            int i8 = length4 + 1;
                            int iG = c24.G(strH, '\"', i8, 4);
                            string2 = strH.substring(i8, iG);
                            xv1.e(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                            i = iG + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(string)) {
                        z2 = true;
                    } else if ("no-store".equalsIgnoreCase(string)) {
                        z3 = true;
                    } else if ("max-age".equalsIgnoreCase(string)) {
                        iX = kw4.x(-1, string2);
                    } else if ("s-maxage".equalsIgnoreCase(string)) {
                        iX2 = kw4.x(-1, string2);
                    } else if ("private".equalsIgnoreCase(string)) {
                        z4 = true;
                    } else if ("public".equalsIgnoreCase(string)) {
                        z5 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(string)) {
                        z6 = true;
                    } else if ("max-stale".equalsIgnoreCase(string)) {
                        iX3 = kw4.x(Integer.MAX_VALUE, string2);
                    } else if ("min-fresh".equalsIgnoreCase(string)) {
                        iX4 = kw4.x(-1, string2);
                    } else if ("only-if-cached".equalsIgnoreCase(string)) {
                        z7 = true;
                    } else if ("no-transform".equalsIgnoreCase(string)) {
                        z8 = true;
                    } else if ("immutable".equalsIgnoreCase(string)) {
                        z9 = true;
                    }
                    size = i2;
                }
                i3++;
                sk1Var2 = sk1Var;
                size = size;
            } else {
                if (k24.n(strE, "Pragma")) {
                }
                i3++;
                sk1Var2 = sk1Var;
                size = size;
            }
            z = false;
            i = 0;
            while (i < strH.length()) {
                length = strH.length();
                length2 = i;
                while (true) {
                    if (length2 < length) {
                        i2 = size;
                        length2 = strH.length();
                        break;
                    }
                    i2 = size;
                    if (c24.x("=,;", strH.charAt(length2))) {
                        break;
                        break;
                    }
                    length2++;
                    size = i2;
                }
                String strSubstring3 = strH.substring(i, length2);
                xv1.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                string = c24.p0(strSubstring3).toString();
                if (length2 != strH.length()) {
                    i = length2 + 1;
                    string2 = null;
                } else {
                    i = length2 + 1;
                    string2 = null;
                }
                if ("no-cache".equalsIgnoreCase(string)) {
                    z2 = true;
                } else if ("no-store".equalsIgnoreCase(string)) {
                    z3 = true;
                } else if ("max-age".equalsIgnoreCase(string)) {
                    iX = kw4.x(-1, string2);
                } else if ("s-maxage".equalsIgnoreCase(string)) {
                    iX2 = kw4.x(-1, string2);
                } else if ("private".equalsIgnoreCase(string)) {
                    z4 = true;
                } else if ("public".equalsIgnoreCase(string)) {
                    z5 = true;
                } else if ("must-revalidate".equalsIgnoreCase(string)) {
                    z6 = true;
                } else if ("max-stale".equalsIgnoreCase(string)) {
                    iX3 = kw4.x(Integer.MAX_VALUE, string2);
                } else if ("min-fresh".equalsIgnoreCase(string)) {
                    iX4 = kw4.x(-1, string2);
                } else if ("only-if-cached".equalsIgnoreCase(string)) {
                    z7 = true;
                } else if ("no-transform".equalsIgnoreCase(string)) {
                    z8 = true;
                } else if ("immutable".equalsIgnoreCase(string)) {
                    z9 = true;
                }
                size = i2;
            }
            i3++;
            sk1Var2 = sk1Var;
            size = size;
        }
        return new ez(z2, z3, iX, iX2, z4, z5, z6, iX3, iX4, z7, z8, z9, !z ? null : str);
    }
}
