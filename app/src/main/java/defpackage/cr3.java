package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cr3 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public cr3 f;
    public cr3 g;

    public cr3() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final cr3 a() {
        cr3 cr3Var = this.f;
        if (cr3Var == this) {
            cr3Var = null;
        }
        cr3 cr3Var2 = this.g;
        xv1.c(cr3Var2);
        cr3Var2.f = this.f;
        cr3 cr3Var3 = this.f;
        xv1.c(cr3Var3);
        cr3Var3.g = this.g;
        this.f = null;
        this.g = null;
        return cr3Var;
    }

    public final void b(cr3 cr3Var) {
        xv1.f(cr3Var, "segment");
        cr3Var.g = this;
        cr3Var.f = this.f;
        cr3 cr3Var2 = this.f;
        xv1.c(cr3Var2);
        cr3Var2.g = cr3Var;
        this.f = cr3Var;
    }

    public final cr3 c() {
        this.d = true;
        return new cr3(this.a, this.b, this.c, true);
    }

    public final void d(cr3 cr3Var, int i) {
        xv1.f(cr3Var, "sink");
        byte[] bArr = cr3Var.a;
        if (!cr3Var.e) {
            throw new IllegalStateException("only owner can write");
        }
        int i2 = cr3Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (cr3Var.d) {
                throw new IllegalArgumentException();
            }
            int i4 = cr3Var.b;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            yg.q(bArr, 0, bArr, i4, i2);
            cr3Var.c -= cr3Var.b;
            cr3Var.b = 0;
        }
        int i5 = cr3Var.c;
        int i6 = this.b;
        yg.q(this.a, i5, bArr, i6, i6 + i);
        cr3Var.c += i;
        this.b += i;
    }

    public cr3(byte[] bArr, int i, int i2, boolean z) {
        xv1.f(bArr, "data");
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = false;
    }
}
