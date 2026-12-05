package defpackage;

import android.os.SystemClock;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c90 implements km0, v71, w71, qu2 {
    public final /* synthetic */ int R;
    public long S;
    public Object T;

    public /* synthetic */ c90(long j, Object obj, int i) {
        this.R = i;
        this.S = j;
        this.T = obj;
    }

    @Override // defpackage.w71
    public void A(vq3 vq3Var) {
        ((w71) this.T).A(new zz3(this, vq3Var, vq3Var));
    }

    @Override // defpackage.km0
    public long B(long j, long j2) {
        return ((q90) this.T).a;
    }

    public boolean C(int i) {
        if (i < 64) {
            return (this.S & (1 << i)) != 0;
        }
        x();
        return ((c90) this.T).C(i - 64);
    }

    public void D(int i, boolean z) {
        if (i >= 64) {
            x();
            ((c90) this.T).D(i - 64, z);
            return;
        }
        long j = this.S;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.S = ((j & (~j2)) << 1) | (j & j2);
        if (z) {
            G(i);
        } else {
            t(i);
        }
        if (z2 || ((c90) this.T) != null) {
            x();
            ((c90) this.T).D(0, z2);
        }
    }

    public boolean E(int i) {
        if (i >= 64) {
            x();
            return ((c90) this.T).E(i - 64);
        }
        long j = 1 << i;
        long j2 = this.S;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.S = j3;
        long j4 = j - 1;
        this.S = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
        c90 c90Var = (c90) this.T;
        if (c90Var != null) {
            if (c90Var.C(0)) {
                G(63);
            }
            ((c90) this.T).E(0);
        }
        return z;
    }

    public void F() {
        this.S = 0L;
        c90 c90Var = (c90) this.T;
        if (c90Var != null) {
            c90Var.F();
        }
    }

    public void G(int i) {
        if (i < 64) {
            this.S |= 1 << i;
        } else {
            x();
            ((c90) this.T).G(i - 64);
        }
    }

    public void H(Exception exc) throws Exception {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (((Exception) this.T) == null) {
            this.T = exc;
            this.S = 100 + jElapsedRealtime;
        }
        if (jElapsedRealtime >= this.S) {
            Exception exc2 = (Exception) this.T;
            if (exc2 != exc) {
                exc2.addSuppressed(exc);
            }
            Exception exc3 = (Exception) this.T;
            this.T = null;
            throw exc3;
        }
    }

    @Override // defpackage.km0
    public long a(long j) {
        return ((q90) this.T).e[(int) j] - this.S;
    }

    @Override // defpackage.v71
    public boolean b(byte[] bArr, int i, int i2, boolean z) {
        return ((v71) this.T).b(bArr, 0, i2, z);
    }

    @Override // defpackage.km0
    public long c(long j, long j2) {
        return ((q90) this.T).d[(int) j];
    }

    @Override // defpackage.v71
    public void d(int i, byte[] bArr, int i2) {
        ((v71) this.T).d(i, bArr, i2);
    }

    @Override // defpackage.km0
    public long g(long j, long j2) {
        return 0L;
    }

    @Override // defpackage.v71
    public long getLength() {
        return ((v71) this.T).getLength() - this.S;
    }

    @Override // defpackage.v71
    public long getPosition() {
        return ((v71) this.T).getPosition() - this.S;
    }

    @Override // defpackage.km0
    public long h(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // defpackage.km0
    public sf3 i(long j) {
        q90 q90Var = (q90) this.T;
        int i = (int) j;
        return new sf3(q90Var.c[i], q90Var.b[i], null);
    }

    @Override // defpackage.v71
    public boolean j(byte[] bArr, int i, int i2, boolean z) {
        return ((v71) this.T).j(bArr, i, i2, z);
    }

    @Override // defpackage.v71
    public long k() {
        return ((v71) this.T).k() - this.S;
    }

    @Override // defpackage.v71
    public void l(int i) {
        ((v71) this.T).l(i);
    }

    @Override // defpackage.v71
    public int m(int i, byte[] bArr, int i2) {
        return ((v71) this.T).m(i, bArr, i2);
    }

    @Override // defpackage.v71
    public int n(int i) {
        return ((v71) this.T).n(i);
    }

    @Override // defpackage.qu2
    public void onFailure(Exception exc) {
        int i = exc instanceof nc ? ((nc) exc).R.R : 13;
        long j = this.S;
        Iterator it = ((sj3) ((j45) this.T).U).c.d.iterator();
        while (it.hasNext()) {
            ((jf5) it.next()).b(j, i, null);
        }
    }

    @Override // defpackage.km0
    public long p(long j, long j2) {
        return lw4.e(((q90) this.T).e, j + this.S, true);
    }

    @Override // defpackage.v71
    public void q() {
        ((v71) this.T).q();
    }

    @Override // defpackage.w71
    public void r() {
        ((w71) this.T).r();
    }

    @Override // defpackage.um0
    public int read(byte[] bArr, int i, int i2) {
        return ((v71) this.T).read(bArr, i, i2);
    }

    @Override // defpackage.v71
    public void readFully(byte[] bArr, int i, int i2) {
        ((v71) this.T).readFully(bArr, i, i2);
    }

    @Override // defpackage.v71
    public void s(int i) {
        ((v71) this.T).s(i);
    }

    public void t(int i) {
        if (i < 64) {
            this.S &= ~(1 << i);
            return;
        }
        c90 c90Var = (c90) this.T;
        if (c90Var != null) {
            c90Var.t(i - 64);
        }
    }

    public String toString() {
        switch (this.R) {
            case 0:
                if (((c90) this.T) == null) {
                    return Long.toBinaryString(this.S);
                }
                return ((c90) this.T).toString() + "xx" + Long.toBinaryString(this.S);
            default:
                return super.toString();
        }
    }

    @Override // defpackage.km0
    public boolean u() {
        return true;
    }

    @Override // defpackage.km0
    public long v() {
        return 0L;
    }

    public int w(int i) {
        c90 c90Var = (c90) this.T;
        if (c90Var == null) {
            return i >= 64 ? Long.bitCount(this.S) : Long.bitCount(this.S & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.S & ((1 << i) - 1));
        }
        return Long.bitCount(this.S) + c90Var.w(i - 64);
    }

    public void x() {
        if (((c90) this.T) == null) {
            this.T = new c90(0);
        }
    }

    @Override // defpackage.km0
    public long y(long j) {
        return ((q90) this.T).a;
    }

    @Override // defpackage.w71
    public dj4 z(int i, int i2) {
        return ((w71) this.T).z(i, i2);
    }

    public /* synthetic */ c90(Object obj, long j, int i) {
        this.R = i;
        this.T = obj;
        this.S = j;
    }

    public c90(rx rxVar) {
        this.R = 3;
        xv1.f(rxVar, "source");
        this.T = rxVar;
        this.S = 262144L;
    }

    public c90(v71 v71Var, long j) {
        this.R = 5;
        this.T = v71Var;
        r26.c(v71Var.getPosition() >= j);
        this.S = j;
    }

    public c90(int i) {
        this.R = i;
        switch (i) {
            case 2:
                break;
            default:
                this.S = 0L;
                break;
        }
    }
}
