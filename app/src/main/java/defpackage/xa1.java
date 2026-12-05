package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xa1 {
    public final xt a;
    public final bu b;
    public yt c;
    public final int d;

    public xa1(zt ztVar, bu buVar, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = buVar;
        this.d = i;
        this.a = new xt(ztVar, j, j2, j3, j4, j5);
    }

    public static int a(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static int c(v71 v71Var, long j, za1 za1Var) {
        if (j == v71Var.getPosition()) {
            return 0;
        }
        za1Var.a = j;
        return 1;
    }

    public final int b(v71 v71Var, za1 za1Var) {
        while (true) {
            yt ytVar = this.c;
            r26.h(ytVar);
            long j = ytVar.f;
            long j2 = ytVar.g;
            long j3 = ytVar.h;
            long j4 = j2 - j;
            long j5 = this.d;
            bu buVar = this.b;
            if (j4 <= j5) {
                this.c = null;
                buVar.e();
                return c(v71Var, j, za1Var);
            }
            long position = j3 - v71Var.getPosition();
            if (position < 0 || position > 262144) {
                return c(v71Var, j3, za1Var);
            }
            v71Var.s((int) position);
            v71Var.q();
            au auVarA = buVar.a(v71Var, ytVar.b);
            int i = auVarA.c;
            long j6 = auVarA.a;
            long j7 = auVarA.b;
            if (i == -3) {
                this.c = null;
                buVar.e();
                return c(v71Var, j3, za1Var);
            }
            if (i == -2) {
                ytVar.d = j6;
                ytVar.f = j7;
                ytVar.h = yt.a(ytVar.b, j6, ytVar.e, j7, ytVar.g, ytVar.c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long position2 = j7 - v71Var.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        v71Var.s((int) position2);
                    }
                    this.c = null;
                    buVar.e();
                    return c(v71Var, j7, za1Var);
                }
                ytVar.e = j6;
                ytVar.g = j7;
                ytVar.h = yt.a(ytVar.b, ytVar.d, j6, ytVar.f, j7, ytVar.c);
            }
        }
    }

    public final void d(long j) {
        yt ytVar = this.c;
        if (ytVar == null || ytVar.a != j) {
            xt xtVar = this.a;
            this.c = new yt(j, xtVar.a.b(j), xtVar.c, xtVar.d, xtVar.e, xtVar.f);
        }
    }
}
