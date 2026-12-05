package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ln1 {
    public final cg3 c;
    public int f;
    public int g;
    public int a = 4096;
    public final ArrayList b = new ArrayList();
    public nk1[] d = new nk1[8];
    public int e = 7;

    public ln1(hp1 hp1Var) {
        this.c = d16.b(hp1Var);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.d.length;
            while (true) {
                length--;
                i2 = this.e;
                if (length < i2 || i <= 0) {
                    break;
                }
                nk1 nk1Var = this.d[length];
                xv1.c(nk1Var);
                int i4 = nk1Var.c;
                i -= i4;
                this.g -= i4;
                this.f--;
                i3++;
            }
            nk1[] nk1VarArr = this.d;
            System.arraycopy(nk1VarArr, i2 + 1, nk1VarArr, i2 + 1 + i3, this.f);
            this.e += i3;
        }
        return i3;
    }

    public final uy b(int i) throws IOException {
        if (i >= 0) {
            nk1[] nk1VarArr = nn1.a;
            if (i <= nk1VarArr.length - 1) {
                return nk1VarArr[i].a;
            }
        }
        int length = this.e + 1 + (i - nn1.a.length);
        if (length >= 0) {
            nk1[] nk1VarArr2 = this.d;
            if (length < nk1VarArr2.length) {
                nk1 nk1Var = nk1VarArr2[length];
                xv1.c(nk1Var);
                return nk1Var.a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final void c(nk1 nk1Var) {
        this.b.add(nk1Var);
        int i = nk1Var.c;
        int i2 = this.a;
        if (i > i2) {
            nk1[] nk1VarArr = this.d;
            yg.t(0, nk1VarArr.length, null, nk1VarArr);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
            return;
        }
        a((this.g + i) - i2);
        int i3 = this.f + 1;
        nk1[] nk1VarArr2 = this.d;
        if (i3 > nk1VarArr2.length) {
            nk1[] nk1VarArr3 = new nk1[nk1VarArr2.length * 2];
            System.arraycopy(nk1VarArr2, 0, nk1VarArr3, nk1VarArr2.length, nk1VarArr2.length);
            this.e = this.d.length - 1;
            this.d = nk1VarArr3;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        this.d[i4] = nk1Var;
        this.f++;
        this.g += i;
    }

    public final uy d() {
        cg3 cg3Var = this.c;
        byte b = cg3Var.readByte();
        byte[] bArr = kw4.a;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long jE = e(i, 127);
        if (!z) {
            return cg3Var.g(jE);
        }
        hx hxVar = new hx();
        int[] iArr = fq1.a;
        xv1.f(cg3Var, "source");
        lt2 lt2Var = fq1.c;
        lt2 lt2Var2 = lt2Var;
        int i3 = 0;
        for (long j = 0; j < jE; j++) {
            byte b2 = cg3Var.readByte();
            byte[] bArr2 = kw4.a;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                lt2[] lt2VarArr = (lt2[]) lt2Var2.U;
                xv1.c(lt2VarArr);
                lt2Var2 = lt2VarArr[(i2 >>> (i3 - 8)) & 255];
                xv1.c(lt2Var2);
                if (((lt2[]) lt2Var2.U) == null) {
                    hxVar.Y(lt2Var2.S);
                    i3 -= lt2Var2.T;
                    lt2Var2 = lt2Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            lt2[] lt2VarArr2 = (lt2[]) lt2Var2.U;
            xv1.c(lt2VarArr2);
            lt2 lt2Var3 = lt2VarArr2[(i2 << (8 - i3)) & 255];
            xv1.c(lt2Var3);
            int i4 = lt2Var3.T;
            if (((lt2[]) lt2Var3.U) != null || i4 > i3) {
                break;
            }
            hxVar.Y(lt2Var3.S);
            i3 -= i4;
            lt2Var2 = lt2Var;
        }
        return hxVar.g(hxVar.S);
    }

    public final int e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = this.c.readByte();
            byte[] bArr = kw4.a;
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        }
    }
}
