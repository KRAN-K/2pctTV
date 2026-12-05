package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kf4 {
    public static final char[] w;
    public static final int[] x = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final s80 a;
    public final kx2 b;
    public final int i;
    public final gf4 j;
    public final ff4 k;
    public hf4 l;
    public final if4 p;
    public String q;
    public String r;
    public int s;
    public bi4 c = bi4.R;
    public zh d = null;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);
    public final bf4 m = new bf4(5, 3);
    public final df4 n = new df4();
    public final cf4 o = new cf4();
    public int t = 0;
    public final int[] u = new int[1];
    public final int[] v = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        w = cArr;
        Arrays.sort(cArr);
    }

    public kf4(rk4 rk4Var) {
        this.i = rk4Var instanceof h75 ? 2 : 1;
        gf4 gf4Var = new gf4(2, rk4Var);
        this.j = gf4Var;
        this.l = gf4Var;
        this.k = new ff4(3, rk4Var);
        if4 if4Var = new if4(6, rk4Var);
        if4Var.e0 = true;
        this.p = if4Var;
        this.a = rk4Var.b;
        this.b = rk4Var.a.S;
    }

    public final void a(bi4 bi4Var) {
        p(bi4Var);
        this.a.a();
    }

    public final void b(String str, Object... objArr) {
        kx2 kx2Var = this.b;
        if (kx2Var.e()) {
            kx2Var.add(new v06(this.a, String.format("Invalid character reference: ".concat(str), objArr)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0199  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:108:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:132:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:135:0x0212  */
    /* JADX WARN: Code duplicated, block: B:136:0x0220  */
    /* JADX WARN: Code duplicated, block: B:138:0x022a  */
    /* JADX WARN: Code duplicated, block: B:139:0x022f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0232  */
    /* JADX WARN: Code duplicated, block: B:142:0x0236  */
    /* JADX WARN: Code duplicated, block: B:144:0x0239  */
    /* JADX WARN: Code duplicated, block: B:146:0x023e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x0240 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:148:0x0241  */
    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:170:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x01bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[LOOP:4: B:107:0x01ac->B:172:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00da  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:68:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0176  */
    /* JADX WARN: Code duplicated, block: B:91:0x017b  */
    /* JADX WARN: Code duplicated, block: B:94:0x017f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0189  */
    /* JADX WARN: Code duplicated, block: B:97:0x018e  */
    public final int[] c(Character ch, boolean z) {
        boolean zO;
        int[] iArr;
        int i;
        int i2;
        String strC;
        boolean zQ;
        f41 f41Var;
        int iBinarySearch;
        int i3;
        String str;
        int[] iArr2;
        f41 f41Var2;
        int iBinarySearch2;
        int i4;
        char c;
        char c2;
        f41 f41Var3;
        int iBinarySearch3;
        int i5;
        ArrayList arrayList;
        int size;
        int i6;
        String str2;
        char c3;
        char c4;
        boolean zP;
        int i7;
        String strC2;
        char c5;
        int i8;
        int iIntValue;
        int i9;
        char c6;
        s80 s80Var = this.a;
        if (!s80Var.m() && (ch == null || ch.charValue() != s80Var.l())) {
            s80Var.b();
            if (s80Var.m()) {
                if (s80Var.e - s80Var.d < 1024) {
                    s80Var.f = 0;
                }
                s80Var.b();
                s80Var.h = s80Var.d;
                zO = s80Var.o("#");
                iArr = this.u;
                if (zO) {
                    zP = s80Var.p("X");
                    if (zP) {
                        s80Var.b();
                        int i10 = s80Var.d;
                        while (true) {
                            i9 = s80Var.d;
                            if (i9 >= s80Var.e) {
                                break;
                            }
                            break;
                            s80Var.d = i9 + 1;
                        }
                        strC2 = s80.c(s80Var.c, s80Var.a, i10, i9 - i10);
                    } else {
                        s80Var.b();
                        int i11 = s80Var.d;
                        while (true) {
                            i7 = s80Var.d;
                            if (i7 >= s80Var.e) {
                                break;
                            }
                            break;
                            s80Var.d = i7 + 1;
                        }
                        strC2 = s80.c(s80Var.c, s80Var.a, i11, i7 - i11);
                    }
                    if (strC2.length() == 0) {
                        b("numeric reference with no numerals", new Object[0]);
                        s80Var.x();
                        return null;
                    }
                    s80Var.h = -1;
                    if (!s80Var.o(";")) {
                        b("missing semicolon on [&#%s]", strC2);
                    }
                    if (zP) {
                        i8 = 16;
                    } else {
                        i8 = 10;
                    }
                    iIntValue = Integer.valueOf(strC2, i8).intValue();
                    if (iIntValue != -1) {
                        b("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                        iArr[0] = 65533;
                    } else {
                        b("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                        iArr[0] = 65533;
                    }
                    return iArr;
                }
                s80Var.b();
                int i12 = s80Var.d;
                while (true) {
                    i = s80Var.d;
                    if (i >= s80Var.e) {
                        break;
                    }
                    break;
                    break;
                    s80Var.d++;
                }
                while (true) {
                    i2 = s80Var.d;
                    if (i2 < s80Var.e) {
                        break;
                    }
                    s80Var.d = i2 + 1;
                }
                strC = s80.c(s80Var.c, s80Var.a, i12, i2 - i12);
                zQ = s80Var.q(';');
                char[] cArr = g41.a;
                f41Var = f41.base;
                iBinarySearch = Arrays.binarySearch(f41Var.R, strC);
                if (iBinarySearch >= 0) {
                    i3 = f41Var.S[iBinarySearch];
                } else {
                    i3 = -1;
                }
                if (i3 == -1) {
                    f41Var3 = f41.extended;
                    iBinarySearch3 = Arrays.binarySearch(f41Var3.R, strC);
                    if (iBinarySearch3 >= 0) {
                        i5 = f41Var3.S[iBinarySearch3];
                    } else {
                        i5 = -1;
                    }
                    if (i5 != -1) {
                    }
                    s80Var.x();
                    if (zQ) {
                        b("invalid named reference [%s]", strC);
                    }
                    if (!z) {
                        arrayList = g41.c;
                        size = arrayList.size();
                        i6 = 0;
                        while (true) {
                            if (i6 < size) {
                                strC = "";
                                break;
                            }
                            Object obj = arrayList.get(i6);
                            i6++;
                            str2 = (String) obj;
                            if (strC.startsWith(str2)) {
                                strC = str2;
                                break;
                            }
                        }
                        if (!strC.isEmpty()) {
                            s80Var.o(strC);
                        }
                    }
                }
                if (!z) {
                }
                s80Var.h = -1;
                if (!s80Var.o(";")) {
                    b("missing semicolon on [&%s]", strC);
                }
                str = (String) g41.b.get(strC);
                iArr2 = this.v;
                if (str != null) {
                    iArr2[0] = str.codePointAt(0);
                    iArr2[1] = str.codePointAt(1);
                    c = 2;
                } else {
                    f41Var2 = f41.extended;
                    iBinarySearch2 = Arrays.binarySearch(f41Var2.R, strC);
                    if (iBinarySearch2 >= 0) {
                        i4 = f41Var2.S[iBinarySearch2];
                    } else {
                        i4 = -1;
                    }
                    if (i4 != -1) {
                        iArr2[0] = i4;
                        c = 1;
                    } else {
                        c = 0;
                    }
                }
                if (c == 1) {
                    iArr[0] = iArr2[0];
                    return iArr;
                }
                if (c == 2) {
                    return iArr2;
                }
                throw new rw4("Unexpected characters returned for ".concat(strC));
            }
            if (Arrays.binarySearch(w, s80Var.c[s80Var.d]) < 0) {
                if (s80Var.e - s80Var.d < 1024) {
                    s80Var.f = 0;
                }
                s80Var.b();
                s80Var.h = s80Var.d;
                zO = s80Var.o("#");
                iArr = this.u;
                if (zO) {
                    zP = s80Var.p("X");
                    if (zP) {
                        s80Var.b();
                        int i13 = s80Var.d;
                        while (true) {
                            i9 = s80Var.d;
                            if (i9 >= s80Var.e || (((c6 = s80Var.c[i9]) < '0' || c6 > '9') && ((c6 < 'A' || c6 > 'F') && (c6 < 'a' || c6 > 'f')))) {
                                break;
                            }
                            s80Var.d = i9 + 1;
                        }
                        strC2 = s80.c(s80Var.c, s80Var.a, i13, i9 - i13);
                    } else {
                        s80Var.b();
                        int i14 = s80Var.d;
                        while (true) {
                            i7 = s80Var.d;
                            if (i7 >= s80Var.e || (c5 = s80Var.c[i7]) < '0' || c5 > '9') {
                                break;
                            }
                            s80Var.d = i7 + 1;
                        }
                        strC2 = s80.c(s80Var.c, s80Var.a, i14, i7 - i14);
                    }
                    if (strC2.length() == 0) {
                        b("numeric reference with no numerals", new Object[0]);
                        s80Var.x();
                        return null;
                    }
                    s80Var.h = -1;
                    if (!s80Var.o(";")) {
                        b("missing semicolon on [&#%s]", strC2);
                    }
                    if (zP) {
                        i8 = 16;
                    } else {
                        i8 = 10;
                    }
                    try {
                        iIntValue = Integer.valueOf(strC2, i8).intValue();
                    } catch (NumberFormatException unused) {
                        iIntValue = -1;
                    }
                    if (iIntValue != -1 || iIntValue > 1114111) {
                        b("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                        iArr[0] = 65533;
                    } else {
                        if (iIntValue >= 128 && iIntValue < 160) {
                            b("character [%s] is not a valid unicode code point", Integer.valueOf(iIntValue));
                            iIntValue = x[iIntValue - 128];
                        }
                        iArr[0] = iIntValue;
                    }
                    return iArr;
                }
                s80Var.b();
                int i15 = s80Var.d;
                while (true) {
                    i = s80Var.d;
                    if (i >= s80Var.e || (((c4 = s80Var.c[i]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                        break;
                    }
                    s80Var.d++;
                }
                while (true) {
                    i2 = s80Var.d;
                    if (i2 < s80Var.e || (c3 = s80Var.c[i2]) < '0' || c3 > '9') {
                        break;
                    }
                    s80Var.d = i2 + 1;
                }
                strC = s80.c(s80Var.c, s80Var.a, i15, i2 - i15);
                zQ = s80Var.q(';');
                char[] cArr2 = g41.a;
                f41Var = f41.base;
                iBinarySearch = Arrays.binarySearch(f41Var.R, strC);
                if (iBinarySearch >= 0) {
                    i3 = f41Var.S[iBinarySearch];
                } else {
                    i3 = -1;
                }
                if (i3 == -1) {
                    f41Var3 = f41.extended;
                    iBinarySearch3 = Arrays.binarySearch(f41Var3.R, strC);
                    if (iBinarySearch3 >= 0) {
                        i5 = f41Var3.S[iBinarySearch3];
                    } else {
                        i5 = -1;
                    }
                    if (i5 != -1 || !zQ) {
                        s80Var.x();
                        if (zQ) {
                            b("invalid named reference [%s]", strC);
                        }
                        if (!z) {
                            arrayList = g41.c;
                            size = arrayList.size();
                            i6 = 0;
                            while (true) {
                                if (i6 < size) {
                                    strC = "";
                                    break;
                                }
                                Object obj2 = arrayList.get(i6);
                                i6++;
                                str2 = (String) obj2;
                                if (strC.startsWith(str2)) {
                                    strC = str2;
                                    break;
                                }
                            }
                            if (!strC.isEmpty()) {
                                s80Var.o(strC);
                            }
                        }
                    }
                }
                if (!z && (s80Var.t() || ((!s80Var.m() && (c2 = s80Var.c[s80Var.d]) >= '0' && c2 <= '9') || s80Var.r('=', '-', '_')))) {
                    s80Var.x();
                    return null;
                }
                s80Var.h = -1;
                if (!s80Var.o(";")) {
                    b("missing semicolon on [&%s]", strC);
                }
                str = (String) g41.b.get(strC);
                iArr2 = this.v;
                if (str != null) {
                    iArr2[0] = str.codePointAt(0);
                    iArr2[1] = str.codePointAt(1);
                    c = 2;
                } else {
                    f41Var2 = f41.extended;
                    iBinarySearch2 = Arrays.binarySearch(f41Var2.R, strC);
                    if (iBinarySearch2 >= 0) {
                        i4 = f41Var2.S[iBinarySearch2];
                    } else {
                        i4 = -1;
                    }
                    if (i4 != -1) {
                        iArr2[0] = i4;
                        c = 1;
                    } else {
                        c = 0;
                    }
                }
                if (c == 1) {
                    iArr[0] = iArr2[0];
                    return iArr;
                }
                if (c == 2) {
                    return iArr2;
                }
                throw new rw4("Unexpected characters returned for ".concat(strC));
            }
        }
        return null;
    }

    public final hf4 d(boolean z) {
        hf4 hf4Var;
        if (z) {
            hf4Var = this.j;
            hf4Var.v();
        } else {
            hf4Var = this.k;
            hf4Var.v();
        }
        this.l = hf4Var;
        return hf4Var;
    }

    public final void e() {
        zh.w(this.h);
    }

    public final void f(char c) {
        if (this.f == null) {
            this.f = String.valueOf(c);
        } else {
            StringBuilder sb = this.g;
            if (sb.length() == 0) {
                sb.append(this.f);
            }
            sb.append(c);
        }
        this.m.getClass();
        this.a.v();
    }

    public final void g(zh zhVar) {
        if (this.e) {
            throw new rw4("Must be false");
        }
        this.d = zhVar;
        this.e = true;
        zhVar.getClass();
        s80 s80Var = this.a;
        s80Var.v();
        this.t = s80Var.v();
        int i = zhVar.S;
        if (i == 2) {
            this.q = ((gf4) zhVar).T;
            this.r = null;
        } else if (i == 3) {
            ff4 ff4Var = (ff4) zhVar;
            if (ff4Var.W != null) {
                Object[] objArr = {ff4Var.U};
                kx2 kx2Var = this.b;
                if (kx2Var.e()) {
                    kx2Var.add(new v06(s80Var, "Attributes incorrectly present on end tag [/%s]", objArr));
                }
            }
        }
    }

    public final void h(String str) {
        if (this.f == null) {
            this.f = str;
        } else {
            StringBuilder sb = this.g;
            if (sb.length() == 0) {
                sb.append(this.f);
            }
            sb.append(str);
        }
        this.m.getClass();
        this.a.v();
    }

    public final void i(StringBuilder sb) {
        if (this.f == null) {
            this.f = sb.toString();
        } else {
            StringBuilder sb2 = this.g;
            if (sb2.length() == 0) {
                sb2.append(this.f);
            }
            sb2.append((CharSequence) sb);
        }
        this.m.getClass();
        this.a.v();
    }

    public final void j() {
        g(this.o);
    }

    public final void k() {
        g(this.n);
    }

    public final void l() {
        hf4 hf4Var = this.l;
        if (hf4Var.Z) {
            hf4Var.F();
        }
        g(this.l);
    }

    public final void m(bi4 bi4Var) {
        kx2 kx2Var = this.b;
        if (kx2Var.e()) {
            kx2Var.add(new v06(this.a, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{bi4Var}));
        }
    }

    public final void n(bi4 bi4Var) {
        kx2 kx2Var = this.b;
        if (kx2Var.e()) {
            s80 s80Var = this.a;
            kx2Var.add(new v06(s80Var, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(s80Var.l()), bi4Var}));
        }
    }

    public final boolean o() {
        return this.q != null && this.l.D().equalsIgnoreCase(this.q);
    }

    public final void p(bi4 bi4Var) {
        if (bi4Var == bi4.Y) {
            this.s = this.a.v();
        }
        this.c = bi4Var;
    }
}
