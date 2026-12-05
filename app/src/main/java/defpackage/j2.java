package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j2 implements u71 {
    public final k2 a = new k2();
    public final jx2 b = new jx2(2786);
    public boolean c;

    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) {
        jx2 jx2Var = this.b;
        int i = v71Var.read(jx2Var.a, 0, 2786);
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
        int iC;
        jx2 jx2Var = new jx2(10);
        int i = 0;
        while (true) {
            mq0Var = (mq0) v71Var;
            mq0Var.j(jx2Var.a, 0, 10, false);
            jx2Var.G(0);
            if (jx2Var.x() != 4801587) {
                break;
            }
            jx2Var.H(3);
            int iT = jx2Var.t();
            i += iT + 10;
            mq0Var.a(iT, false);
        }
        mq0Var.W = 0;
        mq0Var.a(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            mq0Var.j(jx2Var.a, 0, 6, false);
            jx2Var.G(0);
            if (jx2Var.A() != 2935) {
                mq0Var.W = 0;
                i3++;
                if (i3 - i >= 8192) {
                    break;
                }
                mq0Var.a(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = jx2Var.a;
                if (bArr.length < 6) {
                    iC = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iC = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b = bArr[4];
                    iC = kv.c((b & 192) >> 6, b & 63);
                }
                if (iC == -1) {
                    break;
                }
                mq0Var.a(iC - 6, false);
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
