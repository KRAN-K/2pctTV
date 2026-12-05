package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l2 implements u71 {
    public final k2 a = new k2(null, 0, 1);
    public final jx2 b = new jx2(16384);
    public boolean c;

    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) {
        jx2 jx2Var = this.b;
        int i = v71Var.read(jx2Var.a, 0, 16384);
        if (i == -1) {
            return -1;
        }
        jx2Var.G(0);
        jx2Var.F(i);
        boolean z = this.c;
        k2 k2Var = this.a;
        if (!z) {
            k2Var.n = 0L;
            this.c = true;
        }
        k2Var.b(jx2Var);
        return 0;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) throws EOFException, InterruptedIOException {
        mq0 mq0Var;
        int i;
        jx2 jx2Var = new jx2(10);
        int i2 = 0;
        while (true) {
            mq0Var = (mq0) v71Var;
            mq0Var.j(jx2Var.a, 0, 10, false);
            jx2Var.G(0);
            if (jx2Var.x() != 4801587) {
                break;
            }
            jx2Var.H(3);
            int iT = jx2Var.t();
            i2 += iT + 10;
            mq0Var.a(iT, false);
        }
        mq0Var.W = 0;
        mq0Var.a(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            mq0Var.j(jx2Var.a, 0, 7, false);
            jx2Var.G(0);
            int iA = jx2Var.A();
            if (iA == 44096 || iA == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = jx2Var.a;
                if (bArr.length < 7) {
                    i = -1;
                } else {
                    int i6 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i6 == 65535) {
                        i6 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i5 = 4;
                    }
                    if (iA == 44097) {
                        i5 += 2;
                    }
                    i = i6 + i5;
                }
                if (i == -1) {
                    break;
                }
                mq0Var.a(i - 7, false);
            } else {
                mq0Var.W = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                mq0Var.a(i4, false);
                i3 = 0;
            }
        }
        return false;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        this.c = false;
        this.a.d();
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.a.g(w71Var, new cl4(0, 1));
        w71Var.r();
        w71Var.A(new cn(-9223372036854775807L));
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
