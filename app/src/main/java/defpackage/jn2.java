package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jn2 implements e11 {
    public final jx2 a;
    public final kn2 b;
    public final String c;
    public final int d;
    public dj4 e;
    public String f;
    public int g = 0;
    public int h;
    public boolean i;
    public boolean j;
    public long k;
    public int l;
    public long m;

    public jn2(String str, int i) {
        jx2 jx2Var = new jx2(4);
        this.a = jx2Var;
        jx2Var.a[0] = -1;
        this.b = new kn2();
        this.m = -9223372036854775807L;
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.e11
    public final void b(jx2 jx2Var) {
        r26.h(this.e);
        while (jx2Var.a() > 0) {
            int i = this.g;
            jx2 jx2Var2 = this.a;
            if (i == 0) {
                byte[] bArr = jx2Var.a;
                int i2 = jx2Var.b;
                int i3 = jx2Var.c;
                while (true) {
                    if (i2 >= i3) {
                        jx2Var.G(i3);
                        break;
                    }
                    byte b = bArr[i2];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.j && (b & 224) == 224;
                    this.j = z;
                    if (z2) {
                        jx2Var.G(i2 + 1);
                        this.j = false;
                        jx2Var2.a[1] = bArr[i2];
                        this.h = 2;
                        this.g = 1;
                        break;
                    }
                    i2++;
                }
            } else if (i == 1) {
                int iMin = Math.min(jx2Var.a(), 4 - this.h);
                jx2Var.e(this.h, jx2Var2.a, iMin);
                int i4 = this.h + iMin;
                this.h = i4;
                if (i4 >= 4) {
                    jx2Var2.G(0);
                    int iG = jx2Var2.g();
                    kn2 kn2Var = this.b;
                    if (kn2Var.a(iG)) {
                        this.l = kn2Var.b;
                        if (!this.i) {
                            this.k = (((long) kn2Var.f) * 1000000) / ((long) kn2Var.c);
                            lc1 lc1Var = new lc1();
                            lc1Var.a = this.f;
                            lc1Var.l = nl2.n((String) kn2Var.g);
                            lc1Var.m = 4096;
                            lc1Var.z = kn2Var.d;
                            lc1Var.A = kn2Var.c;
                            lc1Var.d = this.c;
                            lc1Var.f = this.d;
                            this.e.d(new mc1(lc1Var));
                            this.i = true;
                        }
                        jx2Var2.G(0);
                        this.e.b(jx2Var2, 4, 0);
                        this.g = 2;
                    } else {
                        this.h = 0;
                        this.g = 1;
                    }
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(jx2Var.a(), this.l - this.h);
                this.e.b(jx2Var, iMin2, 0);
                int i5 = this.h + iMin2;
                this.h = i5;
                if (i5 >= this.l) {
                    r26.g(this.m != -9223372036854775807L);
                    this.e.a(this.m, 1, this.l, 0, null);
                    this.m += this.k;
                    this.h = 0;
                    this.g = 0;
                }
            }
        }
    }

    @Override // defpackage.e11
    public final void d() {
        this.g = 0;
        this.h = 0;
        this.j = false;
        this.m = -9223372036854775807L;
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        this.m = j;
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        cl4Var.a();
        cl4Var.b();
        this.f = cl4Var.e;
        cl4Var.b();
        this.e = w71Var.z(cl4Var.d, 1);
    }

    @Override // defpackage.e11
    public final void e(boolean z) {
    }
}
