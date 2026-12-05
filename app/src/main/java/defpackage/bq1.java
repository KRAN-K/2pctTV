package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bq1 {
    public String a;
    public String d;
    public final ArrayList f;
    public ArrayList g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;

    public bq1() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    public final void a(String str) {
        xv1.f(str, "encodedPathSegments");
        int i = 0;
        do {
            int iF = kw4.f(i, str.length(), str, "/\\");
            g(i, iF, str, iF < str.length());
            i = iF + 1;
        } while (i <= str.length());
    }

    public final void b(String str, String str2) {
        xv1.f(str, "name");
        if (this.g == null) {
            this.g = new ArrayList();
        }
        ArrayList arrayList = this.g;
        xv1.c(arrayList);
        arrayList.add(hl0.z(0, 0, 219, str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~"));
        ArrayList arrayList2 = this.g;
        xv1.c(arrayList2);
        arrayList2.add(str2 != null ? hl0.z(0, 0, 219, str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~") : null);
    }

    public final cq1 c() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        String strE = hl0.E(0, this.b, 0, 7);
        String strE2 = hl0.E(0, this.c, 0, 7);
        String str2 = this.d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int iD = d();
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList3.add(hl0.E(0, (String) obj, 0, 7));
        }
        ArrayList arrayList4 = this.g;
        if (arrayList4 != null) {
            arrayList = new ArrayList(kc0.B(arrayList4, 10));
            int size2 = arrayList4.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList4.get(i2);
                i2++;
                String str3 = (String) obj2;
                arrayList.add(str3 != null ? hl0.E(0, str3, 0, 3) : null);
            }
        } else {
            arrayList = null;
        }
        String str4 = this.h;
        return new cq1(str, strE, strE2, str2, iD, arrayList3, arrayList, str4 != null ? hl0.E(0, str4, 0, 7) : null, toString());
    }

    public final int d() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        String str = this.a;
        xv1.c(str);
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public final void e(String str) {
        xv1.f(str, "encodedPath");
        if (!k24.u(str, "/", false)) {
            throw new IllegalArgumentException("unexpected encodedPath: ".concat(str).toString());
        }
        h(0, str.length(), str);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007d  */
    public final void f(cq1 cq1Var, String str) {
        int i;
        int iF;
        int i2;
        char cCharAt;
        xv1.f(str, "input");
        byte[] bArr = kw4.a;
        boolean z = false;
        int iM = kw4.m(0, str.length(), str);
        int iN = kw4.n(iM, str.length(), str);
        byte b = -1;
        if (iN - iM < 2) {
            i = -1;
            break;
        }
        char cCharAt2 = str.charAt(iM);
        if ((xv1.g(cCharAt2, 97) < 0 || xv1.g(cCharAt2, 122) > 0) && (xv1.g(cCharAt2, 65) < 0 || xv1.g(cCharAt2, 90) > 0)) {
            i = -1;
            break;
        }
        i = iM + 1;
        while (true) {
            if (i < iN) {
                char cCharAt3 = str.charAt(i);
                if (('a' > cCharAt3 || cCharAt3 >= '{') && (('A' > cCharAt3 || cCharAt3 >= '[') && !(('0' <= cCharAt3 && cCharAt3 < ':') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                    if (cCharAt3 != ':') {
                        break;
                    } else {
                        break;
                    }
                }
                i++;
            }
            i = -1;
            break;
        }
        if (i == -1) {
            if (cq1Var == null) {
                throw new IllegalArgumentException(t00.z("Expected URL scheme 'http' or 'https' but no scheme was found for ", str.length() > 6 ? c24.m0(6, str).concat("...") : str));
            }
            this.a = cq1Var.a;
        } else if (k24.t(str, iM, "https:", true)) {
            this.a = "https";
            iM += 6;
        } else {
            if (!k24.t(str, iM, "http:", true)) {
                StringBuilder sb = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                String strSubstring = str.substring(0, i);
                xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb.append(strSubstring);
                sb.append('\'');
                throw new IllegalArgumentException(sb.toString());
            }
            this.a = "http";
            iM += 5;
        }
        int i3 = 0;
        for (int i4 = iM; i4 < iN && ((cCharAt = str.charAt(i4)) == '\\' || cCharAt == '/'); i4++) {
            i3++;
        }
        byte b2 = 35;
        if (i3 >= 2 || cq1Var == null || !xv1.a(cq1Var.a, this.a)) {
            int i5 = iM + i3;
            boolean z2 = false;
            while (true) {
                iF = kw4.f(i5, iN, str, "@/\\?#");
                byte bCharAt = iF != iN ? str.charAt(iF) : b;
                if (bCharAt == b || bCharAt == b2 || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                    break;
                }
                if (bCharAt == 64) {
                    if (z) {
                        this.c += "%40" + hl0.z(i5, iF, 240, str, " \"':;<=>@[]^`{}|/\\?#");
                        z2 = z2;
                    } else {
                        boolean z3 = z2;
                        int iG = kw4.g(str, ':', i5, iF);
                        String strZ = hl0.z(i5, iG, 240, str, " \"':;<=>@[]^`{}|/\\?#");
                        if (z3) {
                            strZ = this.b + "%40" + strZ;
                        }
                        this.b = strZ;
                        if (iG != iF) {
                            this.c = hl0.z(iG + 1, iF, 240, str, " \"':;<=>@[]^`{}|/\\?#");
                            z = true;
                        }
                        z2 = true;
                    }
                    i5 = iF + 1;
                    b2 = 35;
                    b = -1;
                }
            }
            int i6 = i5;
            while (true) {
                if (i6 >= iF) {
                    i6 = iF;
                    break;
                }
                char cCharAt4 = str.charAt(i6);
                if (cCharAt4 != '[') {
                    if (cCharAt4 == ':') {
                        break;
                    }
                } else {
                    do {
                        i6++;
                        if (i6 >= iF) {
                            break;
                        }
                    } while (str.charAt(i6) != ']');
                }
                i6++;
            }
            int i7 = i6 + 1;
            if (i7 < iF) {
                this.d = ye6.c(hl0.E(i5, str, i6, 4));
                try {
                    i2 = Integer.parseInt(hl0.z(i7, iF, 248, str, ""));
                    if (1 > i2 || i2 >= 65536) {
                        i2 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.e = i2;
                if (i2 == -1) {
                    StringBuilder sb2 = new StringBuilder("Invalid URL port: \"");
                    String strSubstring2 = str.substring(i7, iF);
                    xv1.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb2.append(strSubstring2);
                    sb2.append('\"');
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            } else {
                this.d = ye6.c(hl0.E(i5, str, i6, 4));
                String str2 = this.a;
                xv1.c(str2);
                this.e = str2.equals("http") ? 80 : str2.equals("https") ? 443 : -1;
            }
            if (this.d == null) {
                StringBuilder sb3 = new StringBuilder("Invalid URL host: \"");
                String strSubstring3 = str.substring(i5, i6);
                xv1.e(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                sb3.append(strSubstring3);
                sb3.append('\"');
                throw new IllegalArgumentException(sb3.toString().toString());
            }
            iM = iF;
        } else {
            this.b = cq1Var.e();
            this.c = cq1Var.a();
            this.d = cq1Var.d;
            this.e = cq1Var.e;
            ArrayList arrayList = this.f;
            arrayList.clear();
            arrayList.addAll(cq1Var.c());
            if (iM == iN || str.charAt(iM) == '#') {
                String strD = cq1Var.d();
                this.g = strD != null ? hl0.F(hl0.z(0, 0, 211, strD, " \"'<>#")) : null;
            }
        }
        int iF2 = kw4.f(iM, iN, str, "?#");
        h(iM, iF2, str);
        if (iF2 < iN && str.charAt(iF2) == '?') {
            int iG2 = kw4.g(str, '#', iF2, iN);
            this.g = hl0.F(hl0.z(iF2 + 1, iG2, 208, str, " \"'<>#"));
            iF2 = iG2;
        }
        if (iF2 >= iN || str.charAt(iF2) != '#') {
            return;
        }
        this.h = hl0.z(iF2 + 1, iN, 176, str, "");
    }

    public final void g(int i, int i2, String str, boolean z) {
        String strZ = hl0.z(i, i2, 240, str, " \"<>^`{}|/\\?#");
        if (strZ.equals(".") || strZ.equalsIgnoreCase("%2e")) {
            return;
        }
        boolean zEquals = strZ.equals("..");
        ArrayList arrayList = this.f;
        if (zEquals || strZ.equalsIgnoreCase("%2e.") || strZ.equalsIgnoreCase(".%2e") || strZ.equalsIgnoreCase("%2e%2e")) {
            if (((String) arrayList.remove(arrayList.size() - 1)).length() != 0 || arrayList.isEmpty()) {
                arrayList.add("");
                return;
            } else {
                arrayList.set(arrayList.size() - 1, "");
                return;
            }
        }
        if (((CharSequence) t00.h(1, arrayList)).length() == 0) {
            arrayList.set(arrayList.size() - 1, strZ);
        } else {
            arrayList.add(strZ);
        }
        if (z) {
            arrayList.add("");
        }
    }

    public final void h(int i, int i2, String str) {
        if (i == i2) {
            return;
        }
        char cCharAt = str.charAt(i);
        ArrayList arrayList = this.f;
        if (cCharAt == '/' || cCharAt == '\\') {
            arrayList.clear();
            arrayList.add("");
            i++;
        } else {
            arrayList.set(arrayList.size() - 1, "");
        }
        while (i < i2) {
            int iF = kw4.f(i, i2, str, "/\\");
            boolean z = iF < i2;
            g(i, iF, str, z);
            i = z ? iF + 1 : iF;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (c24.x(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        int i = -1;
        if (this.e != -1 || this.a != null) {
            int iD = d();
            String str3 = this.a;
            if (str3 == null) {
                sb.append(':');
                sb.append(iD);
            } else {
                if (str3.equals("http")) {
                    i = 80;
                } else if (str3.equals("https")) {
                    i = 443;
                }
                if (iD != i) {
                    sb.append(':');
                    sb.append(iD);
                }
            }
        }
        ArrayList arrayList = this.f;
        xv1.f(arrayList, "<this>");
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append((String) arrayList.get(i2));
        }
        if (this.g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.g;
            xv1.c(arrayList2);
            hl0.G(arrayList2, sb);
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        String string = sb.toString();
        xv1.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
