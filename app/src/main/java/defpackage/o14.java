package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o14 extends n16 implements zn0, hf0 {
    public final qx1 a;
    public final e75 b;
    public final kj4 c;
    public final hl0 d;
    public int e;
    public final zx1 f;
    public final ny1 g;

    public o14(qx1 qx1Var, e75 e75Var, kj4 kj4Var, es3 es3Var) {
        xv1.f(es3Var, "descriptor");
        this.a = qx1Var;
        this.b = e75Var;
        this.c = kj4Var;
        this.d = qx1Var.b;
        this.e = -1;
        zx1 zx1Var = qx1Var.a;
        this.f = zx1Var;
        this.g = zx1Var.b ? null : new ny1(es3Var);
    }

    @Override // defpackage.n16, defpackage.zn0
    public final float A() {
        kj4 kj4Var = this.c;
        String strO = kj4Var.o();
        try {
            float f = Float.parseFloat(strO);
            if (!Float.isInfinite(f) && !Float.isNaN(f)) {
                return f;
            }
            a85.e(kj4Var, Float.valueOf(f));
            throw null;
        } catch (IllegalArgumentException unused) {
            kj4.s(kj4Var, "Failed to parse type 'float' for input '" + strO + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.n16, defpackage.zn0
    public final double B() {
        kj4 kj4Var = this.c;
        String strO = kj4Var.o();
        try {
            double d = Double.parseDouble(strO);
            if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                return d;
            }
            a85.e(kj4Var, Double.valueOf(d));
            throw null;
        } catch (IllegalArgumentException unused) {
            kj4.s(kj4Var, "Failed to parse type 'double' for input '" + strO + '\'', 0, null, 6);
            throw null;
        }
    }

    public final jy1 G() {
        return new jf4(this.a.a, this.c).w();
    }

    public final qx1 H() {
        return this.a;
    }

    @Override // defpackage.n16, defpackage.zn0
    public final Object a(e02 e02Var) {
        kj4 kj4Var = this.c;
        qx1 qx1Var = this.a;
        xv1.f(e02Var, "deserializer");
        try {
            if (!(e02Var instanceof i83)) {
                return e02Var.deserialize(this);
            }
            String strG = kj4Var.G(b26.a(e02Var.getDescriptor(), qx1Var));
            if (strG == null) {
                return b26.c(this, e02Var);
            }
            try {
                c26.a((i83) e02Var, this, strG);
                throw null;
            } catch (ks3 e) {
                String message = e.getMessage();
                xv1.c(message);
                String strT = c24.T(c24.j0(message, '\n'), ".");
                String message2 = e.getMessage();
                xv1.c(message2);
                kj4.s(kj4Var, strT, 0, c24.e0(message2, '\n', ""), 2);
                throw null;
            }
        } catch (am2 e2) {
            String message3 = e2.getMessage();
            xv1.c(message3);
            if (c24.w(message3, "at path", false)) {
                throw e2;
            }
            throw new am2(e2.R, e2.getMessage() + " at path: " + ((ne1) kj4Var.T).u(), e2);
        }
    }

    @Override // defpackage.n16, defpackage.zn0
    public final boolean c() {
        boolean z;
        boolean z2;
        kj4 kj4Var = this.c;
        int iK = kj4Var.K();
        String str = (String) kj4Var.W;
        if (iK == str.length()) {
            kj4.s(kj4Var, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iK) == '\"') {
            iK++;
            z = true;
        } else {
            z = false;
        }
        int iJ = kj4Var.J(iK);
        if (iJ >= str.length() || iJ == -1) {
            kj4.s(kj4Var, "EOF", 0, null, 6);
            throw null;
        }
        int i = iJ + 1;
        int iCharAt = str.charAt(iJ) | ' ';
        if (iCharAt == 102) {
            kj4Var.h(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                kj4.s(kj4Var, "Expected valid boolean literal prefix, but had '" + kj4Var.o() + '\'', 0, null, 6);
                throw null;
            }
            kj4Var.h(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (kj4Var.S == str.length()) {
            kj4.s(kj4Var, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(kj4Var.S) == '\"') {
            kj4Var.S++;
            return z2;
        }
        kj4.s(kj4Var, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // defpackage.n16, defpackage.zn0
    public final char d() {
        kj4 kj4Var = this.c;
        String strO = kj4Var.o();
        if (strO.length() == 1) {
            return strO.charAt(0);
        }
        kj4.s(kj4Var, "Expected single char, but got '" + strO + '\'', 0, null, 6);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0275 A[EDGE_INSN: B:143:0x0275->B:144:0x0276 BREAK  A[LOOP:2: B:127:0x021a->B:172:?]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hf0
    public final int e(es3 es3Var) {
        boolean zL;
        boolean z;
        String strI;
        kj4 kj4Var = this.c;
        ne1 ne1Var = (ne1) kj4Var.T;
        String str = (String) kj4Var.W;
        xv1.f(es3Var, "descriptor");
        e75 e75Var = this.b;
        int iOrdinal = e75Var.ordinal();
        char c = ':';
        int i = 0;
        zL = false;
        boolean zL2 = false;
        boolean z2 = true;
        int i2 = -1;
        if (iOrdinal == 0) {
            boolean zL3 = kj4Var.L();
            while (true) {
                boolean zG = kj4Var.g();
                ny1 ny1Var = this.g;
                if (zG) {
                    String strI2 = kj4Var.i();
                    kj4Var.l(c);
                    qx1 qx1Var = this.a;
                    int iB = ni5.b(es3Var, qx1Var, strI2);
                    zx1 zx1Var = this.f;
                    if (iB != -3) {
                        if (zx1Var.d && es3Var.i(iB)) {
                            es3 es3VarH = es3Var.h(iB);
                            if (es3VarH.c() || !kj4Var.M(z2)) {
                                if (xv1.a(es3VarH.getKind(), hs3.c) && ((!es3VarH.c() || !kj4Var.M(false)) && (strI = kj4Var.I()) != null && ni5.b(es3VarH, qx1Var, strI) == -3)) {
                                    kj4Var.n();
                                }
                            }
                            zL = kj4Var.L();
                            z = false;
                        }
                        if (ny1Var != null) {
                            d11 d11Var = ny1Var.a;
                            if (iB < 64) {
                                d11Var.c |= 1 << iB;
                            } else {
                                int i3 = (iB >>> 6) - 1;
                                long[] jArr = d11Var.d;
                                jArr[i3] = jArr[i3] | (1 << (iB & 63));
                            }
                        }
                        i2 = iB;
                    } else {
                        z2 = z2;
                        zL = false;
                        z = z2;
                    }
                    if (!z) {
                        zL3 = zL;
                        z2 = z2;
                    } else {
                        if (!zx1Var.a) {
                            kj4Var.r(c24.K(6, str.subSequence(0, kj4Var.S).toString(), strI2), "Encountered an unknown key '" + strI2 + '\'', "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                            throw null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte bH = kj4Var.H();
                        byte b = 6;
                        if (bH == 8 || bH == 6) {
                            while (true) {
                                byte bH2 = kj4Var.H();
                                z2 = z2;
                                if (bH2 == z2) {
                                    kj4Var.i();
                                } else {
                                    if (bH2 == 8 || bH2 == b) {
                                        arrayList.add(Byte.valueOf(bH2));
                                    } else if (bH2 == 9) {
                                        if (((Number) ic0.b0(arrayList)).byteValue() != 8) {
                                            throw a85.b("found ] instead of } at path: " + ne1Var, str, kj4Var.S);
                                        }
                                        oc0.I(arrayList);
                                    } else if (bH2 == 7) {
                                        if (((Number) ic0.b0(arrayList)).byteValue() != 6) {
                                            throw a85.b("found } instead of ] at path: " + ne1Var, str, kj4Var.S);
                                        }
                                        oc0.I(arrayList);
                                    } else if (bH2 == 10) {
                                        kj4.s(kj4Var, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    kj4Var.j();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                    b = 6;
                                }
                            }
                        } else {
                            kj4Var.o();
                            z2 = z2;
                        }
                        zL3 = kj4Var.L();
                    }
                    c = ':';
                } else if (!zL3) {
                    if (ny1Var == null) {
                        i2 = -1;
                        break;
                    }
                    d11 d11Var2 = ny1Var.a;
                    my1 my1Var = d11Var2.b;
                    es3 es3Var2 = d11Var2.a;
                    int iE = es3Var2.e();
                    while (true) {
                        long j = d11Var2.c;
                        if (j == -1) {
                            if (iE <= 64) {
                                i2 = -1;
                                break;
                            }
                            long[] jArr2 = d11Var2.d;
                            int length = jArr2.length;
                            loop3: while (true) {
                                if (i >= length) {
                                    i2 = -1;
                                    break;
                                }
                                int i4 = i + 1;
                                int i5 = i4 * 64;
                                long j2 = jArr2[i];
                                while (true) {
                                    if (j2 != -1) {
                                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j2);
                                        j2 |= 1 << iNumberOfTrailingZeros;
                                        int i6 = iNumberOfTrailingZeros + i5;
                                        if (((Boolean) my1Var.invoke(es3Var2, Integer.valueOf(i6))).booleanValue()) {
                                            jArr2[i] = j2;
                                            i2 = i6;
                                            break;
                                        }
                                    } else {
                                        jArr2[i] = j2;
                                        i = i4;
                                    }
                                }
                            }
                        } else {
                            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j);
                            d11Var2.c |= 1 << iNumberOfTrailingZeros2;
                            if (((Boolean) my1Var.invoke(es3Var2, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                                i2 = iNumberOfTrailingZeros2;
                                break;
                            }
                        }
                    }
                } else {
                    a85.d(kj4Var, "object");
                    throw null;
                }
            }
        } else if (iOrdinal != 2) {
            boolean zL4 = kj4Var.L();
            if (kj4Var.g()) {
                int i7 = this.e;
                if (i7 != -1 && !zL4) {
                    kj4.s(kj4Var, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i2 = i7 + 1;
                this.e = i2;
            } else if (zL4) {
                a85.d(kj4Var, "array");
                throw null;
            }
        } else {
            int i8 = this.e;
            Object[] objArr = i8 % 2 != 0;
            if (objArr != true) {
                kj4Var.l(':');
            } else if (i8 != -1) {
                zL2 = kj4Var.L();
            }
            if (kj4Var.g()) {
                if (objArr != false) {
                    if (this.e == -1) {
                        int i9 = kj4Var.S;
                        if (zL2) {
                            kj4.s(kj4Var, "Unexpected leading comma", i9, null, 4);
                            throw null;
                        }
                    } else {
                        int i10 = kj4Var.S;
                        if (!zL2) {
                            kj4.s(kj4Var, "Expected comma after the key-value pair", i10, null, 4);
                            throw null;
                        }
                    }
                }
                i2 = this.e + 1;
                this.e = i2;
            } else if (zL2) {
                a85.d(kj4Var, "object");
                throw null;
            }
        }
        if (e75Var != e75.MAP) {
            ((int[]) ne1Var.U)[ne1Var.S] = i2;
        }
        return i2;
    }

    @Override // defpackage.n16, defpackage.zn0
    public final int k() {
        kj4 kj4Var = this.c;
        long jM = kj4Var.m();
        int i = (int) jM;
        if (jM == i) {
            return i;
        }
        kj4.s(kj4Var, "Failed to parse int for input '" + jM + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.n16, defpackage.hf0
    public final void m(es3 es3Var) {
        xv1.f(es3Var, "descriptor");
        if (this.a.a.a && es3Var.e() == 0) {
            while (e(es3Var) != -1) {
            }
        }
        kj4 kj4Var = this.c;
        if (kj4Var.L()) {
            a85.d(kj4Var, "");
            throw null;
        }
        kj4Var.l(this.b.S);
        ne1 ne1Var = (ne1) kj4Var.T;
        int i = ne1Var.S;
        int[] iArr = (int[]) ne1Var.U;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            ne1Var.S = i - 1;
        }
        int i2 = ne1Var.S;
        if (i2 != -1) {
            ne1Var.S = i2 - 1;
        }
    }

    @Override // defpackage.hf0
    public final hl0 n() {
        return this.d;
    }

    @Override // defpackage.n16, defpackage.zn0
    public final zn0 o(es3 es3Var) {
        xv1.f(es3Var, "descriptor");
        Set set = p14.a;
        return (es3Var.isInline() && p14.a.contains(es3Var)) ? new ey1(this.c, this.a) : this;
    }

    @Override // defpackage.n16, defpackage.hf0
    public final Object p(es3 es3Var, int i, e02 e02Var, Object obj) {
        ne1 ne1Var = (ne1) this.c.T;
        xv1.f(es3Var, "descriptor");
        xv1.f(e02Var, "deserializer");
        boolean z = this.b == e75.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) ne1Var.U;
            int i2 = ne1Var.S;
            if (iArr[i2] == -2) {
                ((Object[]) ne1Var.T)[i2] = v01.b0;
            }
        }
        Object objP = super.p(es3Var, i, e02Var, obj);
        if (z) {
            int[] iArr2 = (int[]) ne1Var.U;
            int i3 = ne1Var.S;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                ne1Var.S = i4;
                Object[] objArr = (Object[]) ne1Var.T;
                if (i4 == objArr.length) {
                    int i5 = i4 * 2;
                    Object[] objArrCopyOf = Arrays.copyOf(objArr, i5);
                    xv1.e(objArrCopyOf, "copyOf(...)");
                    ne1Var.T = objArrCopyOf;
                    int[] iArrCopyOf = Arrays.copyOf((int[]) ne1Var.U, i5);
                    xv1.e(iArrCopyOf, "copyOf(...)");
                    ne1Var.U = iArrCopyOf;
                }
            }
            Object[] objArr2 = (Object[]) ne1Var.T;
            int i6 = ne1Var.S;
            objArr2[i6] = objP;
            ((int[]) ne1Var.U)[i6] = -2;
        }
        return objP;
    }

    @Override // defpackage.n16, defpackage.zn0
    public final String r() {
        return this.c.n();
    }

    @Override // defpackage.n16, defpackage.zn0
    public final hf0 s(es3 es3Var) {
        e75 e75Var;
        xv1.f(es3Var, "descriptor");
        p66 kind = es3Var.getKind();
        boolean z = kind instanceof h83;
        qx1 qx1Var = this.a;
        if (z) {
            e75Var = e75.POLY_OBJ;
        } else if (xv1.a(kind, r24.c)) {
            e75Var = e75.LIST;
        } else if (xv1.a(kind, r24.d)) {
            es3 es3VarB = s72.b(es3Var.h(0), qx1Var.b);
            p66 kind2 = es3VarB.getKind();
            if (!(kind2 instanceof oa3) && !xv1.a(kind2, hs3.c)) {
                String str = "Value of type '" + es3VarB.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + es3VarB.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.";
                xv1.f(str, "message");
                throw new fy1(str);
            }
            e75Var = e75.MAP;
        } else {
            e75Var = e75.OBJ;
        }
        kj4 kj4Var = this.c;
        ne1 ne1Var = (ne1) kj4Var.T;
        int i = ne1Var.S + 1;
        ne1Var.S = i;
        Object[] objArr = (Object[]) ne1Var.T;
        if (i == objArr.length) {
            int i2 = i * 2;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i2);
            xv1.e(objArrCopyOf, "copyOf(...)");
            ne1Var.T = objArrCopyOf;
            int[] iArrCopyOf = Arrays.copyOf((int[]) ne1Var.U, i2);
            xv1.e(iArrCopyOf, "copyOf(...)");
            ne1Var.U = iArrCopyOf;
        }
        ((Object[]) ne1Var.T)[i] = es3Var;
        kj4Var.l(e75Var.R);
        if (kj4Var.H() == 4) {
            kj4.s(kj4Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = e75Var.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new o14(qx1Var, e75Var, kj4Var, es3Var);
        }
        return (this.b == e75Var && qx1Var.a.b) ? this : new o14(qx1Var, e75Var, kj4Var, es3Var);
    }

    @Override // defpackage.n16, defpackage.zn0
    public final long t() {
        return this.c.m();
    }

    @Override // defpackage.n16, defpackage.zn0
    public final boolean u() {
        ny1 ny1Var = this.g;
        return ((ny1Var != null ? ny1Var.b : false) || this.c.M(true)) ? false : true;
    }

    @Override // defpackage.n16, defpackage.zn0
    public final byte y() {
        kj4 kj4Var = this.c;
        long jM = kj4Var.m();
        byte b = (byte) jM;
        if (jM == b) {
            return b;
        }
        kj4.s(kj4Var, "Failed to parse byte for input '" + jM + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.n16, defpackage.zn0
    public final short z() {
        kj4 kj4Var = this.c;
        long jM = kj4Var.m();
        short s = (short) jM;
        if (jM == s) {
            return s;
        }
        kj4.s(kj4Var, "Failed to parse short for input '" + jM + '\'', 0, null, 6);
        throw null;
    }
}
