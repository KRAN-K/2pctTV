package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g35 implements u71 {
    public w71 a;
    public dj4 b;
    public f35 e;
    public int c = 0;
    public long d = -1;
    public int f = -1;
    public long g = -1;

    /* JADX WARN: Code duplicated, block: B:58:0x0186  */
    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) throws nx2 {
        byte[] bArr;
        int i;
        r26.h(this.b);
        int i2 = lw4.a;
        int i3 = this.c;
        int iY = 4;
        if (i3 == 0) {
            r26.g(v71Var.getPosition() == 0);
            int i4 = this.f;
            if (i4 != -1) {
                v71Var.s(i4);
                this.c = 4;
                return 0;
            }
            if (!ad6.b(v71Var)) {
                throw nx2.a(null, "Unsupported or unrecognized wav file type.");
            }
            v71Var.s((int) (v71Var.k() - v71Var.getPosition()));
            this.c = 1;
            return 0;
        }
        long j = -1;
        if (i3 == 1) {
            jx2 jx2Var = new jx2(8);
            p52 p52VarA = p52.a(v71Var, jx2Var);
            if (p52VarA.a != 1685272116) {
                v71Var.q();
            } else {
                v71Var.l(8);
                jx2Var.G(0);
                v71Var.d(0, jx2Var.a, 8);
                j = jx2Var.j();
                v71Var.s(((int) p52VarA.b) + 8);
            }
            this.d = j;
            this.c = 2;
            return 0;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    throw new IllegalStateException();
                }
                r26.g(this.g != -1);
                long position = this.g - v71Var.getPosition();
                f35 f35Var = this.e;
                f35Var.getClass();
                return f35Var.b(v71Var, position) ? -1 : 0;
            }
            v71Var.q();
            p52 p52VarC = ad6.c(1684108385, v71Var, new jx2(8));
            v71Var.s(8);
            Pair pairCreate = Pair.create(Long.valueOf(v71Var.getPosition()), Long.valueOf(p52VarC.b));
            this.f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j2 = this.d;
            if (j2 != -1 && jLongValue == 4294967295L) {
                jLongValue = j2;
            }
            this.g = ((long) this.f) + jLongValue;
            long length = v71Var.getLength();
            if (length != -1 && this.g > length) {
                qi5.g("Data exceeds input length: " + this.g + ", " + length);
                this.g = length;
            }
            f35 f35Var2 = this.e;
            f35Var2.getClass();
            f35Var2.c(this.f, this.g);
            this.c = 4;
            return 0;
        }
        jx2 jx2Var2 = new jx2(16);
        long j3 = ad6.c(1718449184, v71Var, jx2Var2).b;
        r26.g(j3 >= 16);
        v71Var.d(0, jx2Var2.a, 16);
        jx2Var2.G(0);
        int iN = jx2Var2.n();
        int iN2 = jx2Var2.n();
        int iM = jx2Var2.m();
        jx2Var2.m();
        int iN3 = jx2Var2.n();
        int iN4 = jx2Var2.n();
        int i5 = ((int) j3) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            v71Var.d(0, bArr, i5);
        } else {
            bArr = lw4.f;
        }
        byte[] bArr2 = bArr;
        v71Var.s((int) (v71Var.k() - v71Var.getPosition()));
        ei eiVar = new ei(iN, iN2, iM, iN3, iN4, bArr2);
        if (iN == 17) {
            this.e = new e35(this.a, this.b, eiVar);
        } else if (iN == 6) {
            this.e = new hn0(this.a, this.b, eiVar, "audio/g711-alaw", -1);
        } else if (iN == 7) {
            this.e = new hn0(this.a, this.b, eiVar, "audio/g711-mlaw", -1);
        } else {
            if (iN == 1) {
                iY = lw4.y(iN4);
                i = iY;
            } else {
                if (iN != 3) {
                    if (iN == 65534) {
                        iY = lw4.y(iN4);
                        i = iY;
                    }
                } else if (iN4 == 32) {
                    i = iY;
                }
                i = 0;
            }
            if (i == 0) {
                throw nx2.c("Unsupported WAV format type: " + iN);
            }
            this.e = new hn0(this.a, this.b, eiVar, "audio/raw", i);
        }
        this.c = 3;
        return 0;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) {
        return ad6.b(v71Var);
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        f35 f35Var = this.e;
        if (f35Var != null) {
            f35Var.a(j2);
        }
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.a = w71Var;
        this.b = w71Var.z(0, 1);
        w71Var.r();
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
