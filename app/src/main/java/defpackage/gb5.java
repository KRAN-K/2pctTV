package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class gb5 implements Cloneable {
    public final hb5 R;
    public hb5 S;
    public boolean T = false;

    public gb5(hb5 hb5Var) {
        this.R = hb5Var;
        this.S = (hb5) hb5Var.l(4);
    }

    public static final void a(hb5 hb5Var, hb5 hb5Var2) {
        nc5.c.a(hb5Var.getClass()).f(hb5Var, hb5Var2);
    }

    public final void b(hb5 hb5Var) {
        if (this.T) {
            h();
            this.T = false;
        }
        a(this.S, hb5Var);
    }

    public final void c(byte[] bArr, int i, bb5 bb5Var) throws tb5 {
        if (this.T) {
            h();
            this.T = false;
        }
        try {
            nc5.c.a(this.S.getClass()).a(this.S, bArr, 0, i, new h30(bb5Var));
        } catch (IndexOutOfBoundsException unused) {
            throw tb5.e();
        } catch (tb5 e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        }
    }

    public final Object clone() {
        gb5 gb5Var = (gb5) this.R.l(5);
        gb5Var.b(g());
        return gb5Var;
    }

    public final hb5 e() {
        hb5 hb5VarG = g();
        if (hb5VarG.g()) {
            return hb5VarG;
        }
        throw new xc5();
    }

    public final hb5 g() {
        if (this.T) {
            return this.S;
        }
        hb5 hb5Var = this.S;
        nc5.c.a(hb5Var.getClass()).zzf(hb5Var);
        this.T = true;
        return this.S;
    }

    public final void h() {
        hb5 hb5Var = (hb5) this.S.l(4);
        a(hb5Var, this.S);
        this.S = hb5Var;
    }
}
