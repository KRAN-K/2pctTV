package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yk1 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final String j;

    public yk1(List list, int i, int i2, int i3, int i4, int i5, int i6, float f, int i7, String str) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = f;
        this.i = i7;
        this.j = str;
    }

    public static yk1 a(jx2 jx2Var) throws nx2 {
        boolean z;
        try {
            jx2Var.H(21);
            int iU = jx2Var.u() & 3;
            int iU2 = jx2Var.u();
            int i = jx2Var.b;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                z = true;
                if (i3 >= iU2) {
                    break;
                }
                jx2Var.H(1);
                int iA = jx2Var.A();
                for (int i5 = 0; i5 < iA; i5++) {
                    int iA2 = jx2Var.A();
                    i4 += iA2 + 4;
                    jx2Var.H(iA2);
                }
                i3++;
            }
            jx2Var.G(i);
            byte[] bArr = new byte[i4];
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            float f = 1.0f;
            String strA = null;
            int i12 = 0;
            int i13 = 0;
            while (i12 < iU2) {
                int iU3 = jx2Var.u() & 63;
                int iA3 = jx2Var.A();
                int i14 = i2;
                while (i14 < iA3) {
                    int iA4 = jx2Var.A();
                    boolean z2 = z;
                    int i15 = iU;
                    System.arraycopy(jj5.a, i2, bArr, i13, 4);
                    int i16 = i13 + 4;
                    System.arraycopy(jx2Var.a, jx2Var.b, bArr, i16, iA4);
                    if (iU3 == 33 && i14 == 0) {
                        ap2 ap2VarF = jj5.f(i16, bArr, i16 + iA4);
                        i6 = ap2VarF.e + 8;
                        i7 = ap2VarF.f + 8;
                        i8 = ap2VarF.m;
                        int i17 = ap2VarF.n;
                        int i18 = ap2VarF.o;
                        float f2 = ap2VarF.k;
                        int i19 = ap2VarF.l;
                        strA = t72.a(ap2VarF.a, ap2VarF.b, ap2VarF.c, ap2VarF.d, ap2VarF.g, ap2VarF.h);
                        f = f2;
                        i11 = i19;
                        i10 = i18;
                        i9 = i17;
                    }
                    i13 = i16 + iA4;
                    jx2Var.H(iA4);
                    i14++;
                    z = z2;
                    iU = i15;
                    iU2 = iU2;
                    i2 = 0;
                }
                i12++;
                i2 = 0;
            }
            return new yk1(i4 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iU + 1, i6, i7, i8, i9, i10, f, i11, strA);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw nx2.a(e, "Error parsing HEVC config");
        }
    }
}
