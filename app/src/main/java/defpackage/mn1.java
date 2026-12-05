package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mn1 {
    public final hx a;
    public boolean c;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;
    public nk1[] e = new nk1[8];
    public int f = 7;

    public mn1(hx hxVar) {
        this.a = hxVar;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                nk1 nk1Var = this.e[length];
                xv1.c(nk1Var);
                i -= nk1Var.c;
                int i4 = this.h;
                nk1 nk1Var2 = this.e[length];
                xv1.c(nk1Var2);
                this.h = i4 - nk1Var2.c;
                this.g--;
                i3++;
                length--;
            }
            nk1[] nk1VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(nk1VarArr, i5, nk1VarArr, i5 + i3, this.g);
            nk1[] nk1VarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(nk1VarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(nk1 nk1Var) {
        int i = nk1Var.c;
        int i2 = this.d;
        if (i > i2) {
            nk1[] nk1VarArr = this.e;
            yg.t(0, nk1VarArr.length, null, nk1VarArr);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
        int i3 = this.g + 1;
        nk1[] nk1VarArr2 = this.e;
        if (i3 > nk1VarArr2.length) {
            nk1[] nk1VarArr3 = new nk1[nk1VarArr2.length * 2];
            System.arraycopy(nk1VarArr2, 0, nk1VarArr3, nk1VarArr2.length, nk1VarArr2.length);
            this.f = this.e.length - 1;
            this.e = nk1VarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        this.e[i4] = nk1Var;
        this.g++;
        this.h += i;
    }

    public final void c(uy uyVar) throws EOFException {
        xv1.f(uyVar, "data");
        int[] iArr = fq1.a;
        int iC = uyVar.c();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iC; i++) {
            byte bF = uyVar.f(i);
            byte[] bArr = kw4.a;
            j2 += (long) fq1.b[bF & 255];
        }
        int i2 = (int) ((j2 + ((long) 7)) >> 3);
        int iC2 = uyVar.c();
        hx hxVar = this.a;
        if (i2 >= iC2) {
            e(uyVar.c(), 127, 0);
            hxVar.W(uyVar);
            return;
        }
        hx hxVar2 = new hx();
        int[] iArr2 = fq1.a;
        int iC3 = uyVar.c();
        int i3 = 0;
        for (int i4 = 0; i4 < iC3; i4++) {
            byte bF2 = uyVar.f(i4);
            byte[] bArr2 = kw4.a;
            int i5 = bF2 & 255;
            int i6 = fq1.a[i5];
            byte b = fq1.b[i5];
            j = (j << b) | ((long) i6);
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                hxVar2.Y((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            hxVar2.Y((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        uy uyVarG = hxVar2.g(hxVar2.S);
        e(uyVarG.c(), 127, 128);
        hxVar.W(uyVarG);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.c) {
            int i = this.b;
            if (i < this.d) {
                e(i, 31, 32);
            }
            this.c = false;
            this.b = Integer.MAX_VALUE;
            e(this.d, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            nk1 nk1Var = (nk1) arrayList.get(i2);
            uy uyVarI = nk1Var.a.i();
            uy uyVar = nk1Var.b;
            Integer num = (Integer) nn1.b.get(uyVarI);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    nk1[] nk1VarArr = nn1.a;
                    if (xv1.a(nk1VarArr[iIntValue].b, uyVar)) {
                        length = length2;
                    } else if (xv1.a(nk1VarArr[length2].b, uyVar)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.e.length;
                for (int i3 = this.f + 1; i3 < length3; i3++) {
                    nk1 nk1Var2 = this.e[i3];
                    xv1.c(nk1Var2);
                    if (xv1.a(nk1Var2.a, uyVarI)) {
                        nk1 nk1Var3 = this.e[i3];
                        xv1.c(nk1Var3);
                        if (xv1.a(nk1Var3.b, uyVar)) {
                            length2 = nn1.a.length + (i3 - this.f);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.f) + nn1.a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.a.Y(64);
                c(uyVarI);
                c(uyVar);
                b(nk1Var);
            } else {
                uy uyVar2 = nk1.d;
                uyVarI.getClass();
                xv1.f(uyVar2, "prefix");
                if (!uyVarI.h(uyVar2, uyVar2.c()) || xv1.a(nk1.i, uyVarI)) {
                    e(length, 63, 64);
                    c(uyVar);
                    b(nk1Var);
                } else {
                    e(length, 15, 0);
                    c(uyVar);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        hx hxVar = this.a;
        if (i < i2) {
            hxVar.Y(i | i3);
            return;
        }
        hxVar.Y(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            hxVar.Y(128 | (i4 & 127));
            i4 >>>= 7;
        }
        hxVar.Y(i4);
    }
}
