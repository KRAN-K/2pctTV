package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class an {
    public final ArrayList a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final float k;
    public final String l;

    public an(ArrayList arrayList, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, String str) {
        this.a = arrayList;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = i9;
        this.k = f;
        this.l = str;
    }

    public static an a(jx2 jx2Var) throws nx2 {
        byte[] bArr;
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        float f;
        int i7;
        int i8;
        try {
            jx2Var.H(4);
            int iU = (jx2Var.u() & 3) + 1;
            if (iU == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iU2 = jx2Var.u() & 31;
            int i9 = 0;
            while (true) {
                bArr = t72.b;
                if (i9 >= iU2) {
                    break;
                }
                int iA = jx2Var.A();
                int i10 = jx2Var.b;
                jx2Var.H(iA);
                byte[] bArr2 = jx2Var.a;
                byte[] bArr3 = new byte[iA + 4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                System.arraycopy(bArr2, i10, bArr3, 4, iA);
                arrayList.add(bArr3);
                i9++;
            }
            int iU3 = jx2Var.u();
            for (int i11 = 0; i11 < iU3; i11++) {
                int iA2 = jx2Var.A();
                int i12 = jx2Var.b;
                jx2Var.H(iA2);
                byte[] bArr4 = jx2Var.a;
                byte[] bArr5 = new byte[iA2 + 4];
                System.arraycopy(bArr, 0, bArr5, 0, 4);
                System.arraycopy(bArr4, i12, bArr5, 4, iA2);
                arrayList.add(bArr5);
            }
            if (iU2 > 0) {
                cp2 cp2VarG = jj5.g(iU, (byte[]) arrayList.get(0), ((byte[]) arrayList.get(0)).length);
                int i13 = cp2VarG.e;
                int i14 = cp2VarG.f;
                int i15 = cp2VarG.h + 8;
                int i16 = cp2VarG.i + 8;
                int i17 = cp2VarG.p;
                int i18 = cp2VarG.q;
                int i19 = cp2VarG.r;
                int i20 = cp2VarG.s;
                float f2 = cp2VarG.g;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(cp2VarG.a), Integer.valueOf(cp2VarG.b), Integer.valueOf(cp2VarG.c));
                i4 = i18;
                i5 = i19;
                i6 = i20;
                f = f2;
                i2 = i14;
                i3 = i15;
                i7 = i16;
                i8 = i17;
                i = i13;
            } else {
                str = null;
                i = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = 16;
                f = 1.0f;
                i7 = -1;
                i8 = -1;
            }
            return new an(arrayList, iU, i, i2, i3, i7, i8, i4, i5, i6, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw nx2.a(e, "Error parsing AVC config");
        }
    }
}
