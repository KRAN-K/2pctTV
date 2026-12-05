package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class j66 {
    public static void a(long j, jx2 jx2Var, dj4[] dj4VarArr) {
        int i;
        int iU;
        while (true) {
            if (jx2Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (jx2Var.a() == 0) {
                    i = -1;
                    break;
                }
                int iU2 = jx2Var.u();
                i2 += iU2;
                if (iU2 != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            do {
                if (jx2Var.a() == 0) {
                    i3 = -1;
                    break;
                } else {
                    iU = jx2Var.u();
                    i3 += iU;
                }
            } while (iU == 255);
            int i4 = jx2Var.b + i3;
            if (i3 == -1 || i3 > jx2Var.a()) {
                qi5.g("Skipping remainder of malformed SEI NAL unit.");
                i4 = jx2Var.c;
            } else if (i == 4 && i3 >= 8) {
                int iU3 = jx2Var.u();
                int iA = jx2Var.A();
                int iG = iA == 49 ? jx2Var.g() : 0;
                int iU4 = jx2Var.u();
                if (iA == 47) {
                    jx2Var.H(1);
                }
                boolean z = iU3 == 181 && (iA == 49 || iA == 47) && iU4 == 3;
                if (iA == 49) {
                    z &= iG == 1195456820;
                }
                if (z) {
                    b(j, jx2Var, dj4VarArr);
                }
            }
            jx2Var.G(i4);
        }
    }

    public static void b(long j, jx2 jx2Var, dj4[] dj4VarArr) {
        int iU = jx2Var.u();
        if ((iU & 64) != 0) {
            jx2Var.H(1);
            int i = (iU & 31) * 3;
            int i2 = jx2Var.b;
            for (dj4 dj4Var : dj4VarArr) {
                jx2Var.G(i2);
                dj4Var.b(jx2Var, i, 0);
                r26.g(j != -9223372036854775807L);
                dj4Var.a(j, 1, i, 0, null);
            }
        }
    }

    public static final dr3 c(Object obj) {
        if (obj != bv2.a) {
            return (dr3) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final boolean d(Object obj) {
        return obj == bv2.a;
    }
}
