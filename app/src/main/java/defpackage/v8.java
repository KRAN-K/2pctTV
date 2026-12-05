package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v8 implements u71 {
    public final jx2 c;
    public final j70 d;
    public w71 e;
    public long f;
    public boolean h;
    public boolean i;
    public final w8 a = new w8(null, 0, true);
    public final jx2 b = new jx2(2048);
    public long g = -1;

    public v8(int i) {
        jx2 jx2Var = new jx2(10);
        this.c = jx2Var;
        byte[] bArr = jx2Var.a;
        this.d = new j70(bArr, bArr.length);
    }

    @Override // defpackage.u71
    public final int d(v71 v71Var, za1 za1Var) {
        r26.h(this.e);
        v71Var.getLength();
        jx2 jx2Var = this.b;
        int i = v71Var.read(jx2Var.a, 0, 2048);
        boolean z = i == -1;
        if (!this.i) {
            this.e.A(new cn(-9223372036854775807L));
            this.i = true;
        }
        if (z) {
            return -1;
        }
        jx2Var.G(0);
        jx2Var.F(i);
        boolean z2 = this.h;
        w8 w8Var = this.a;
        if (!z2) {
            w8Var.t = this.f;
            this.h = true;
        }
        w8Var.b(jx2Var);
        return 0;
    }

    @Override // defpackage.u71
    public final boolean f(v71 v71Var) throws EOFException, InterruptedIOException {
        int i = 0;
        while (true) {
            jx2 jx2Var = this.c;
            v71Var.d(0, jx2Var.a, 10);
            jx2Var.G(0);
            if (jx2Var.x() != 4801587) {
                break;
            }
            jx2Var.H(3);
            int iT = jx2Var.t();
            i += iT + 10;
            v71Var.l(iT);
        }
        v71Var.q();
        v71Var.l(i);
        if (this.g == -1) {
            this.g = i;
        }
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        do {
            jx2 jx2Var2 = this.c;
            mq0 mq0Var = (mq0) v71Var;
            mq0Var.j(jx2Var2.a, 0, 2, false);
            jx2Var2.G(0);
            if ((jx2Var2.A() & 65526) == 65520) {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                mq0Var.j(jx2Var2.a, 0, 4, false);
                j70 j70Var = this.d;
                j70Var.q(14);
                int i5 = j70Var.i(13);
                if (i5 <= 6) {
                    i2++;
                    mq0Var.W = 0;
                    mq0Var.a(i2, false);
                } else {
                    mq0Var.a(i5 - 6, false);
                    i4 += i5;
                }
            } else {
                i2++;
                mq0Var.W = 0;
                mq0Var.a(i2, false);
            }
            i3 = 0;
            i4 = 0;
        } while (i2 - i < 8192);
        return false;
    }

    @Override // defpackage.u71
    public final void g(long j, long j2) {
        this.h = false;
        this.a.d();
        this.f = j2;
    }

    @Override // defpackage.u71
    public final void l(w71 w71Var) {
        this.e = w71Var;
        this.a.g(w71Var, new cl4(0, 1));
        w71Var.r();
    }

    @Override // defpackage.u71
    public final void release() {
    }
}
