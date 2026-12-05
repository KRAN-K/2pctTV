package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nr1 extends w66 {
    public static final y61 b = new y61(8);
    public final lr1 a;

    public nr1(lr1 lr1Var) {
        this.a = lr1Var;
    }

    public static tc e(jx2 jx2Var, int i, int i2) {
        int iW;
        String strConcat;
        int iU = jx2Var.u();
        Charset charsetT = t(iU);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        jx2Var.e(0, bArr, i3);
        if (i2 == 2) {
            strConcat = "image/" + p26.b(new String(bArr, 0, 3, v80.b));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iW = 2;
        } else {
            iW = w(0, bArr);
            String strB = p26.b(new String(bArr, 0, iW, v80.b));
            strConcat = strB.indexOf(47) == -1 ? "image/".concat(strB) : strB;
        }
        int i4 = bArr[iW + 1] & 255;
        int i5 = iW + 2;
        int iV = v(i5, bArr, iU);
        String str = new String(bArr, i5, iV - i5, charsetT);
        int iS = s(iU) + iV;
        return new tc(strConcat, str, i4, i3 <= iS ? lw4.f : Arrays.copyOfRange(bArr, iS, i3));
    }

    public static f80 f(jx2 jx2Var, int i, int i2, boolean z, int i3, lr1 lr1Var) throws Throwable {
        int i4 = jx2Var.b;
        int iW = w(i4, jx2Var.a);
        String str = new String(jx2Var.a, i4, iW - i4, v80.b);
        jx2Var.G(iW + 1);
        int iG = jx2Var.g();
        int iG2 = jx2Var.g();
        long jW = jx2Var.w();
        if (jW == 4294967295L) {
            jW = -1;
        }
        long jW2 = jx2Var.w();
        long j = jW2 == 4294967295L ? -1L : jW2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (jx2Var.b < i5) {
            or1 or1VarI = i(i2, jx2Var, z, i3, lr1Var);
            if (or1VarI != null) {
                arrayList.add(or1VarI);
            }
        }
        return new f80(str, iG, iG2, jW, j, (or1[]) arrayList.toArray(new or1[0]));
    }

    public static g80 g(jx2 jx2Var, int i, int i2, boolean z, int i3, lr1 lr1Var) throws Throwable {
        int i4 = jx2Var.b;
        int iW = w(i4, jx2Var.a);
        String str = new String(jx2Var.a, i4, iW - i4, v80.b);
        jx2Var.G(iW + 1);
        int iU = jx2Var.u();
        boolean z2 = (iU & 2) != 0;
        boolean z3 = (iU & 1) != 0;
        int iU2 = jx2Var.u();
        String[] strArr = new String[iU2];
        for (int i5 = 0; i5 < iU2; i5++) {
            int i6 = jx2Var.b;
            int iW2 = w(i6, jx2Var.a);
            strArr[i5] = new String(jx2Var.a, i6, iW2 - i6, v80.b);
            jx2Var.G(iW2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (jx2Var.b < i7) {
            or1 or1VarI = i(i2, jx2Var, z, i3, lr1Var);
            if (or1VarI != null) {
                arrayList.add(or1VarI);
            }
        }
        return new g80(str, z2, z3, strArr, (or1[]) arrayList.toArray(new or1[0]));
    }

    public static rd0 h(int i, jx2 jx2Var) {
        if (i < 4) {
            return null;
        }
        int iU = jx2Var.u();
        Charset charsetT = t(iU);
        byte[] bArr = new byte[3];
        jx2Var.e(0, bArr, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        jx2Var.e(0, bArr2, i2);
        int iV = v(0, bArr2, iU);
        String str2 = new String(bArr2, 0, iV, charsetT);
        int iS = s(iU) + iV;
        return new rd0(str, str2, m(bArr2, iS, v(iS, bArr2, iU), charsetT));
    }

    /* JADX WARN: Code duplicated, block: B:194:0x023b  */
    /* JADX WARN: Instruction removed from duplicated block: B:194:0x023b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [or1] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [jx2] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [jx2] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [jx2] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static or1 i(int i, jx2 jx2Var, boolean z, int i2, lr1 lr1Var) throws Throwable {
        int iY;
        ?? r1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ?? r8;
        Throwable th;
        ?? r2;
        int i3;
        ?? r9;
        ?? r3;
        ?? r12;
        ?? r10;
        yk2 wtVar;
        int i4 = i;
        jx2 jx2Var2 = jx2Var;
        int iU = jx2Var2.u();
        int iU2 = jx2Var2.u();
        int iU3 = jx2Var2.u();
        int iU4 = i4 >= 3 ? jx2Var2.u() : 0;
        if (i4 == 4) {
            iY = jx2Var2.y();
            if (!z) {
                iY = (((iY >> 24) & 255) << 21) | (iY & 255) | (((iY >> 8) & 255) << 7) | (((iY >> 16) & 255) << 14);
            }
        } else {
            iY = i4 == 3 ? jx2Var2.y() : jx2Var2.x();
        }
        iU3 = iY;
        int iA = i4 >= 3 ? jx2Var2.A() : 0;
        if (iU == 0 && iU2 == 0 && iU3 == 0 && iU4 == 0 && iU3 == 0 && iA == 0) {
            jx2Var2.G(jx2Var2.c);
            return null;
        }
        int i5 = jx2Var2.b + iU3;
        if (i5 > jx2Var2.c) {
            qi5.g("Frame size exceeds remaining tag data");
            jx2Var2.G(jx2Var2.c);
            return null;
        }
        if (lr1Var != null) {
            boolean zB = lr1Var.b(i4, iU, iU2, iU3, iU4);
            i4 = i4;
            r1 = iU2;
            if (!zB) {
                jx2Var2.G(i5);
                return null;
            }
        } else {
            r1 = iU2;
        }
        if (i4 == 3) {
            z2 = (iA & 128) != 0;
            z3 = (iA & 64) != 0;
            z6 = false;
            z5 = (iA & 32) != 0;
            z4 = z2;
        } else if (i4 == 4) {
            boolean z7 = (iA & 64) != 0;
            boolean z8 = (iA & 8) != 0;
            boolean z9 = (iA & 4) != 0;
            z6 = (iA & 2) != 0;
            z4 = (iA & 1) != 0;
            boolean z10 = z9;
            z5 = z7;
            z2 = z8;
            z3 = z10;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (z2 || z3) {
            qi5.g("Skipping unsupported compressed or encrypted frame");
            jx2Var2.G(i5);
            return null;
        }
        if (z5) {
            iU3--;
            jx2Var2.H(1);
        }
        if (z4) {
            iU3 -= 4;
            jx2Var2.H(4);
        }
        if (z6) {
            iU3 = x(iU3, jx2Var2);
        }
        try {
            try {
                if (iU == 84 && r1 == 88 && iU3 == 88 && (i4 == 2 || iU4 == 88)) {
                    wtVar = p(iU3, jx2Var2);
                } else if (iU == 84) {
                    wtVar = n(iU3, jx2Var2, u(i4, iU, r1, iU3, iU4));
                } else if (iU == 87 && r1 == 88 && iU3 == 88 && (i4 == 2 || iU4 == 88)) {
                    wtVar = r(iU3, jx2Var2);
                } else if (iU == 87) {
                    wtVar = q(iU3, jx2Var2, u(i4, iU, r1, iU3, iU4));
                } else {
                    if (iU != 80 || r1 != 82 || iU3 != 73 || iU4 != 86) {
                        if (iU == 71 && r1 == 69 && iU3 == 79 && (iU4 == 66 || i4 == 2)) {
                            wtVar = j(iU3, jx2Var2);
                        } else {
                            th = null;
                            try {
                                if (i4 != 2 ? iU == 65 && r1 == 80 && iU3 == 73 && iU4 == 67 : iU == 80 && r1 == 73 && iU3 == 67) {
                                    wtVar = e(jx2Var2, iU3, i4);
                                } else {
                                    if (iU != 67 || r1 != 79 || iU3 != 77 || (iU4 != 77 && i4 != 2)) {
                                        if (iU == 67 && r1 == 72 && iU3 == 65 && iU4 == 80) {
                                            r1 = r1;
                                            iU3 = iU3;
                                            iU3 = iU3;
                                            i3 = iU4;
                                            try {
                                                wtVar = f(jx2Var2, iU3, i4, z, i2, lr1Var);
                                                i4 = i;
                                                r1 = jx2Var;
                                            } catch (Exception e) {
                                                e = e;
                                                i4 = i;
                                                r3 = jx2Var;
                                                r9 = r1;
                                                r3.G(i5);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (OutOfMemoryError e2) {
                                                e = e2;
                                                i4 = i;
                                                r3 = jx2Var;
                                                r9 = r1;
                                                r3.G(i5);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r2 = jx2Var;
                                                r2.G(i5);
                                                throw th;
                                            }
                                        } else {
                                            r1 = r1;
                                            iU3 = iU3;
                                            iU3 = iU3;
                                            i3 = iU4;
                                            try {
                                                if (iU == 67 && r1 == 84 && iU3 == 79 && i3 == 67) {
                                                    i4 = i;
                                                    jx2 jx2Var3 = jx2Var;
                                                    wtVar = g(jx2Var3, iU3, i4, z, i2, lr1Var);
                                                    r1 = jx2Var3;
                                                } else {
                                                    i4 = i;
                                                    jx2 jx2Var4 = jx2Var;
                                                    if (iU == 77 && r1 == 76 && iU3 == 76 && i3 == 84) {
                                                        wtVar = k(iU3, jx2Var4);
                                                        r1 = jx2Var4;
                                                    } else {
                                                        String strU = u(i4, iU, r1, iU3, i3);
                                                        byte[] bArr = new byte[iU3];
                                                        jx2Var4.e(0, bArr, iU3);
                                                        wtVar = new wt(strU, bArr);
                                                        r1 = jx2Var4;
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                r3 = r1;
                                                r9 = r1;
                                                r3.G(i5);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (OutOfMemoryError e4) {
                                                e = e4;
                                                r3 = r1;
                                                r9 = r1;
                                                r3.G(i5);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r2 = r1;
                                                r2.G(i5);
                                                throw th;
                                            }
                                        }
                                        if (r12 == 0) {
                                            qi5.h("Failed to decode frame: id=" + u(i4, iU, r10, iU3, i3) + ", frameSize=" + iU3, e);
                                        }
                                        return r12;
                                    }
                                    wtVar = h(iU3, jx2Var2);
                                }
                                r1 = jx2Var2;
                                iU3 = iU3;
                                r1 = r1;
                                i3 = iU4;
                            } catch (Exception e5) {
                                e = e5;
                                r8 = r1;
                                iU3 = iU3;
                                i3 = iU4;
                                r3 = jx2Var2;
                                r9 = r8;
                                r3.G(i5);
                                r12 = th;
                                r10 = r9;
                                if (r12 == 0) {
                                    qi5.h("Failed to decode frame: id=" + u(i4, iU, r10, iU3, i3) + ", frameSize=" + iU3, e);
                                }
                                return r12;
                            } catch (OutOfMemoryError e6) {
                                e = e6;
                                r8 = r1;
                                iU3 = iU3;
                                i3 = iU4;
                                r3 = jx2Var2;
                                r9 = r8;
                                r3.G(i5);
                                r12 = th;
                                r10 = r9;
                                if (r12 == 0) {
                                    qi5.h("Failed to decode frame: id=" + u(i4, iU, r10, iU3, i3) + ", frameSize=" + iU3, e);
                                }
                                return r12;
                            }
                        }
                        r1.G(i5);
                        r12 = wtVar;
                        e = th;
                        r10 = r1;
                        if (r12 == 0) {
                            qi5.h("Failed to decode frame: id=" + u(i4, iU, r10, iU3, i3) + ", frameSize=" + iU3, e);
                        }
                        return r12;
                    }
                    wtVar = l(iU3, jx2Var2);
                }
                r1 = jx2Var2;
                iU3 = iU3;
                th = null;
                r1 = r1;
                i3 = iU4;
                r1.G(i5);
                r12 = wtVar;
                e = th;
                r10 = r1;
            } catch (Throwable th4) {
                th = th4;
                r2 = jx2Var2;
            }
        } catch (Exception e7) {
            e = e7;
            r8 = r1;
            iU3 = iU3;
            th = null;
            i3 = iU4;
            r3 = jx2Var2;
            r9 = r8;
            r3.G(i5);
            r12 = th;
            r10 = r9;
            if (r12 == 0) {
                qi5.h("Failed to decode frame: id=" + u(i4, iU, r10, iU3, i3) + ", frameSize=" + iU3, e);
            }
            return r12;
        } catch (OutOfMemoryError e8) {
            e = e8;
            r8 = r1;
            iU3 = iU3;
            th = null;
            i3 = iU4;
            r3 = jx2Var2;
            r9 = r8;
            r3.G(i5);
            r12 = th;
            r10 = r9;
            if (r12 == 0) {
                qi5.h("Failed to decode frame: id=" + u(i4, iU, r10, iU3, i3) + ", frameSize=" + iU3, e);
            }
            return r12;
        }
        if (r12 == 0) {
            qi5.h("Failed to decode frame: id=" + u(i4, iU, r10, iU3, i3) + ", frameSize=" + iU3, e);
        }
        return r12;
    }

    public static bh1 j(int i, jx2 jx2Var) {
        int iU = jx2Var.u();
        Charset charsetT = t(iU);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        jx2Var.e(0, bArr, i2);
        int iW = w(0, bArr);
        String strN = nl2.n(new String(bArr, 0, iW, v80.b));
        int i3 = iW + 1;
        int iV = v(i3, bArr, iU);
        String strM = m(bArr, i3, iV, charsetT);
        int iS = s(iU) + iV;
        int iV2 = v(iS, bArr, iU);
        String strM2 = m(bArr, iS, iV2, charsetT);
        int iS2 = s(iU) + iV2;
        return new bh1(strN, i2 <= iS2 ? lw4.f : Arrays.copyOfRange(bArr, iS2, i2), strM, strM2);
    }

    public static bm2 k(int i, jx2 jx2Var) {
        int iA = jx2Var.A();
        int iX = jx2Var.x();
        int iX2 = jx2Var.x();
        int iU = jx2Var.u();
        int iU2 = jx2Var.u();
        j70 j70Var = new j70();
        j70Var.p(jx2Var);
        int i2 = ((i - 10) * 8) / (iU + iU2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = j70Var.i(iU);
            int i5 = j70Var.i(iU2);
            iArr[i3] = i4;
            iArr2[i3] = i5;
        }
        return new bm2(iA, iX, iX2, iArr, iArr2);
    }

    public static va3 l(int i, jx2 jx2Var) {
        byte[] bArr = new byte[i];
        jx2Var.e(0, bArr, i);
        int iW = w(0, bArr);
        String str = new String(bArr, 0, iW, v80.b);
        int i2 = iW + 1;
        return new va3(str, i <= i2 ? lw4.f : Arrays.copyOfRange(bArr, i2, i));
    }

    public static String m(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static ba4 n(int i, jx2 jx2Var, String str) {
        if (i < 1) {
            return null;
        }
        int iU = jx2Var.u();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        jx2Var.e(0, bArr, i2);
        return new ba4(str, null, o(iU, bArr, 0));
    }

    public static dj3 o(int i, byte[] bArr, int i2) {
        if (i2 >= bArr.length) {
            return st1.q("");
        }
        pt1 pt1VarL = st1.l();
        int iV = v(i2, bArr, i);
        while (i2 < iV) {
            pt1VarL.a(new String(bArr, i2, iV - i2, t(i)));
            i2 = s(i) + iV;
            iV = v(i2, bArr, i);
        }
        dj3 dj3VarF = pt1VarL.f();
        return dj3VarF.isEmpty() ? st1.q("") : dj3VarF;
    }

    public static ba4 p(int i, jx2 jx2Var) {
        if (i < 1) {
            return null;
        }
        int iU = jx2Var.u();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        jx2Var.e(0, bArr, i2);
        int iV = v(0, bArr, iU);
        return new ba4("TXXX", new String(bArr, 0, iV, t(iU)), o(iU, bArr, s(iU) + iV));
    }

    public static rv4 q(int i, jx2 jx2Var, String str) {
        byte[] bArr = new byte[i];
        jx2Var.e(0, bArr, i);
        return new rv4(str, null, new String(bArr, 0, w(0, bArr), v80.b));
    }

    public static rv4 r(int i, jx2 jx2Var) {
        if (i < 1) {
            return null;
        }
        int iU = jx2Var.u();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        jx2Var.e(0, bArr, i2);
        int iV = v(0, bArr, iU);
        String str = new String(bArr, 0, iV, t(iU));
        int iS = s(iU) + iV;
        return new rv4("WXXX", str, m(bArr, iS, w(iS, bArr), v80.b));
    }

    public static int s(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static Charset t(int i) {
        if (i == 1) {
            return v80.f;
        }
        if (i != 2) {
            return i != 3 ? v80.b : v80.c;
        }
        return v80.d;
    }

    public static String u(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int v(int i, byte[] bArr, int i2) {
        int iW = w(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return iW;
        }
        while (iW < bArr.length - 1) {
            if ((iW - i) % 2 == 0 && bArr[iW + 1] == 0) {
                return iW;
            }
            iW = w(iW + 1, bArr);
        }
        return bArr.length;
    }

    public static int w(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int x(int i, jx2 jx2Var) {
        byte[] bArr = jx2Var.a;
        int i2 = jx2Var.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007a A[PHI: r3
  0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean y(jx2 jx2Var, int i, int i2, boolean z) {
        int iX;
        long jX;
        int iA;
        int i3;
        int i4 = jx2Var.b;
        while (true) {
            try {
                boolean z2 = true;
                if (jx2Var.a() < i2) {
                    jx2Var.G(i4);
                    return true;
                }
                if (i >= 3) {
                    iX = jx2Var.g();
                    jX = jx2Var.w();
                    iA = jx2Var.A();
                } else {
                    iX = jx2Var.x();
                    jX = jx2Var.x();
                    iA = 0;
                }
                if (iX == 0 && jX == 0 && iA == 0) {
                    jx2Var.G(i4);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jX) != 0) {
                        jx2Var.G(i4);
                        return false;
                    }
                    jX = (((jX >> 24) & 255) << 21) | (jX & 255) | (((jX >> 8) & 255) << 7) | (((jX >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iA & 64) != 0 ? 1 : 0;
                    if ((iA & 1) == 0) {
                        z2 = false;
                    }
                } else if (i == 3) {
                    i3 = (iA & 32) != 0 ? 1 : 0;
                    if ((iA & 128) == 0) {
                        z2 = false;
                    }
                } else {
                    i3 = 0;
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jX < i3) {
                    jx2Var.G(i4);
                    return false;
                }
                if (jx2Var.a() < jX) {
                    jx2Var.G(i4);
                    return false;
                }
                jx2Var.H((int) jX);
            } catch (Throwable th) {
                jx2Var.G(i4);
                throw th;
            }
        }
    }

    @Override // defpackage.w66
    public final zk2 b(cl2 cl2Var, ByteBuffer byteBuffer) {
        return d(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5 A[SYNTHETIC] */
    public final zk2 d(int i, byte[] bArr) {
        boolean z;
        mr1 mr1Var;
        int i2;
        int i3;
        int iX;
        or1 or1VarI;
        ArrayList arrayList = new ArrayList();
        jx2 jx2Var = new jx2(bArr, i);
        boolean z2 = false;
        if (jx2Var.a() < 10) {
            qi5.g("Data too short to be an ID3 tag");
        } else {
            int iX2 = jx2Var.x();
            if (iX2 == 4801587) {
                int iU = jx2Var.u();
                jx2Var.H(1);
                int iU2 = jx2Var.u();
                int iT = jx2Var.t();
                if (iU != 2) {
                    if (iU == 3) {
                        if ((iU2 & 64) != 0) {
                            int iG = jx2Var.g();
                            jx2Var.H(iG);
                            iT -= iG + 4;
                        }
                    } else if (iU == 4) {
                        if ((iU2 & 64) != 0) {
                            int iT2 = jx2Var.t();
                            jx2Var.H(iT2 - 4);
                            iT -= iT2;
                        }
                        if ((iU2 & 16) != 0) {
                            iT -= 10;
                        }
                    } else {
                        cd2.w(iU, "Skipped ID3 tag with unsupported majorVersion=");
                    }
                    if (iU < 4) {
                        z = false;
                    } else {
                        z = false;
                    }
                    mr1Var = new mr1(iU, iT, z);
                } else if ((iU2 & 64) != 0) {
                    qi5.g("Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iU < 4 || (iU2 & 128) == 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    mr1Var = new mr1(iU, iT, z);
                }
                if (mr1Var == null) {
                    return null;
                }
                i2 = mr1Var.a;
                int i4 = jx2Var.b;
                i3 = i2 == 2 ? 6 : 10;
                iX = mr1Var.c;
                if (mr1Var.b) {
                    iX = x(iX, jx2Var);
                }
                jx2Var.F(i4 + iX);
                if (!y(jx2Var, i2, i3, false)) {
                    if (i2 == 4 || !y(jx2Var, 4, i3, true)) {
                        cd2.w(i2, "Failed to validate ID3 tag with majorVersion=");
                        return null;
                    }
                    z2 = true;
                }
                while (jx2Var.a() >= i3) {
                    or1VarI = i(i2, jx2Var, z2, i3, this.a);
                    if (or1VarI != null) {
                        arrayList.add(or1VarI);
                    }
                }
                return new zk2(arrayList);
            }
            qi5.g("Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iX2))));
        }
        mr1Var = null;
        if (mr1Var == null) {
            return null;
        }
        i2 = mr1Var.a;
        int i5 = jx2Var.b;
        if (i2 == 2) {
        }
        iX = mr1Var.c;
        if (mr1Var.b) {
            iX = x(iX, jx2Var);
        }
        jx2Var.F(i5 + iX);
        if (!y(jx2Var, i2, i3, false)) {
            if (i2 == 4) {
            }
            cd2.w(i2, "Failed to validate ID3 tag with majorVersion=");
            return null;
        }
        while (jx2Var.a() >= i3) {
            or1VarI = i(i2, jx2Var, z2, i3, this.a);
            if (or1VarI != null) {
                arrayList.add(or1VarI);
            }
        }
        return new zk2(arrayList);
    }
}
