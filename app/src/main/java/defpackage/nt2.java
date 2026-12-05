package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nt2 {
    public int a;
    public long b;
    public int c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final jx2 g = new jx2(255);

    public final boolean a(v71 v71Var, boolean z) throws nx2, EOFException {
        boolean zJ;
        boolean zJ2;
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        jx2 jx2Var = this.g;
        jx2Var.D(27);
        try {
            zJ = v71Var.j(jx2Var.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zJ = false;
        }
        if (zJ && jx2Var.w() == 1332176723) {
            if (jx2Var.u() == 0) {
                this.a = jx2Var.u();
                this.b = jx2Var.j();
                jx2Var.l();
                jx2Var.l();
                jx2Var.l();
                int iU = jx2Var.u();
                this.c = iU;
                this.d = iU + 27;
                jx2Var.D(iU);
                try {
                    zJ2 = v71Var.j(jx2Var.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    zJ2 = false;
                }
                if (zJ2) {
                    for (int i = 0; i < this.c; i++) {
                        int iU2 = jx2Var.u();
                        this.f[i] = iU2;
                        this.e += iU2;
                    }
                    return true;
                }
            } else if (!z) {
                throw nx2.c("unsupported bit stream revision");
            }
        }
        return false;
    }

    public final boolean b(v71 v71Var, long j) {
        boolean zJ;
        r26.c(v71Var.getPosition() == v71Var.k());
        jx2 jx2Var = this.g;
        jx2Var.D(4);
        while (true) {
            if (j != -1 && v71Var.getPosition() + 4 >= j) {
                break;
            }
            try {
                zJ = v71Var.j(jx2Var.a, 0, 4, true);
            } catch (EOFException unused) {
                zJ = false;
            }
            if (!zJ) {
                break;
            }
            jx2Var.G(0);
            if (jx2Var.w() == 1332176723) {
                v71Var.q();
                return true;
            }
            v71Var.s(1);
        }
        do {
            if (j != -1 && v71Var.getPosition() >= j) {
                break;
            }
        } while (v71Var.n(1) != -1);
        return false;
    }
}
