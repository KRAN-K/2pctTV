package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class j55 {
    public final r55 a;
    public bv1[] b;

    public j55() {
        this(new r55());
    }

    public final void a() {
        bv1[] bv1VarArr = this.b;
        if (bv1VarArr != null) {
            bv1 bv1VarF = bv1VarArr[0];
            bv1 bv1VarF2 = bv1VarArr[1];
            r55 r55Var = this.a;
            if (bv1VarF2 == null) {
                bv1VarF2 = r55Var.a.f(2);
            }
            if (bv1VarF == null) {
                bv1VarF = r55Var.a.f(1);
            }
            g(bv1.a(bv1VarF, bv1VarF2));
            bv1 bv1Var = this.b[ah.b(16)];
            if (bv1Var != null) {
                f(bv1Var);
            }
            bv1 bv1Var2 = this.b[ah.b(32)];
            if (bv1Var2 != null) {
                d(bv1Var2);
            }
            bv1 bv1Var3 = this.b[ah.b(64)];
            if (bv1Var3 != null) {
                h(bv1Var3);
            }
        }
    }

    public abstract r55 b();

    public void c(int i, bv1 bv1Var) {
        if (this.b == null) {
            this.b = new bv1[9];
        }
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[ah.b(i2)] = bv1Var;
            }
        }
    }

    public abstract void e(bv1 bv1Var);

    public abstract void g(bv1 bv1Var);

    public j55(r55 r55Var) {
        this.a = r55Var;
    }

    public void d(bv1 bv1Var) {
    }

    public void f(bv1 bv1Var) {
    }

    public void h(bv1 bv1Var) {
    }
}
