package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ie1 {
    public final dj4 a;
    public ej4 d;
    public xr0 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public boolean l;
    public final zi4 b = new zi4();
    public final jx2 c = new jx2();
    public final jx2 j = new jx2(1);
    public final jx2 k = new jx2();

    public ie1(dj4 dj4Var, ej4 ej4Var, xr0 xr0Var) {
        this.a = dj4Var;
        this.d = ej4Var;
        this.e = xr0Var;
        this.d = ej4Var;
        this.e = xr0Var;
        dj4Var.d(ej4Var.a.f);
        d();
    }

    public final yi4 a() {
        if (!this.l) {
            return null;
        }
        zi4 zi4Var = this.b;
        xr0 xr0Var = zi4Var.a;
        int i = lw4.a;
        int i2 = xr0Var.a;
        yi4 yi4Var = zi4Var.m;
        if (yi4Var == null) {
            yi4Var = this.d.a.k[i2];
        }
        if (yi4Var == null || !yi4Var.a) {
            return null;
        }
        return yi4Var;
    }

    public final boolean b() {
        this.f++;
        if (!this.l) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int c(int i, int i2) {
        jx2 jx2Var;
        yi4 yi4VarA = a();
        if (yi4VarA == null) {
            return 0;
        }
        int length = yi4VarA.d;
        zi4 zi4Var = this.b;
        if (length != 0) {
            jx2Var = zi4Var.n;
        } else {
            byte[] bArr = yi4VarA.e;
            int i3 = lw4.a;
            int length2 = bArr.length;
            jx2 jx2Var2 = this.k;
            jx2Var2.E(length2, bArr);
            length = bArr.length;
            jx2Var = jx2Var2;
        }
        boolean z = zi4Var.k && zi4Var.l[this.f];
        boolean z2 = z || i2 != 0;
        jx2 jx2Var3 = this.j;
        jx2Var3.a[0] = (byte) ((z2 ? 128 : 0) | length);
        jx2Var3.G(0);
        dj4 dj4Var = this.a;
        dj4Var.b(jx2Var3, 1, 1);
        dj4Var.b(jx2Var, length, 1);
        if (!z2) {
            return length + 1;
        }
        jx2 jx2Var4 = this.c;
        if (!z) {
            jx2Var4.D(8);
            byte[] bArr2 = jx2Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = (byte) 0;
            bArr2[3] = (byte) (i2 & 255);
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            dj4Var.b(jx2Var4, 8, 1);
            return length + 9;
        }
        jx2 jx2Var5 = zi4Var.n;
        int iA = jx2Var5.A();
        jx2Var5.H(-2);
        int i4 = (iA * 6) + 2;
        if (i2 != 0) {
            jx2Var4.D(i4);
            byte[] bArr3 = jx2Var4.a;
            jx2Var5.e(0, bArr3, i4);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & 255);
            bArr3[3] = (byte) (i5 & 255);
        } else {
            jx2Var4 = jx2Var5;
        }
        dj4Var.b(jx2Var4, i4, 1);
        return length + 1 + i4;
    }

    public final void d() {
        zi4 zi4Var = this.b;
        zi4Var.d = 0;
        zi4Var.p = 0L;
        zi4Var.q = false;
        zi4Var.k = false;
        zi4Var.o = false;
        zi4Var.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.l = false;
    }
}
