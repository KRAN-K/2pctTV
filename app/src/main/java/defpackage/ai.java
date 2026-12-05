package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ai {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final jx2 f;
    public final jx2 g;
    public int h;
    public int i;

    public ai(jx2 jx2Var, jx2 jx2Var2, boolean z) throws nx2 {
        this.g = jx2Var;
        this.f = jx2Var2;
        this.e = z;
        jx2Var2.G(12);
        this.a = jx2Var2.y();
        jx2Var.G(12);
        this.i = jx2Var.y();
        sa6.a("first_chunk must be 1", jx2Var.g() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        jx2 jx2Var = this.f;
        this.d = z ? jx2Var.z() : jx2Var.w();
        if (this.b == this.h) {
            jx2 jx2Var2 = this.g;
            this.c = jx2Var2.y();
            jx2Var2.H(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? jx2Var2.y() - 1 : -1;
        }
        return true;
    }
}
