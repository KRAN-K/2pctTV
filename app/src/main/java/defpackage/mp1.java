package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mp1 {
    public final int a;
    public final fp1 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final kp1 i;
    public final jp1 j;
    public final lp1 k;
    public final lp1 l;
    public int m;
    public IOException n;

    public mp1(int i, fp1 fp1Var, boolean z, boolean z2, sk1 sk1Var) {
        xv1.f(fp1Var, "connection");
        this.a = i;
        this.b = fp1Var;
        this.f = fp1Var.h0.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new kp1(this, fp1Var.g0.a(), z2);
        this.j = new jp1(this, z);
        this.k = new lp1(this);
        this.l = new lp1(this);
        if (sk1Var == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (g()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(sk1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    public final void a() {
        boolean z;
        boolean zH;
        byte[] bArr = kw4.a;
        synchronized (this) {
            try {
                kp1 kp1Var = this.i;
                if (kp1Var.S || !kp1Var.V) {
                    z = false;
                } else {
                    jp1 jp1Var = this.j;
                    if (jp1Var.R || jp1Var.T) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                zH = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(9, null);
        } else {
            if (zH) {
                return;
            }
            this.b.f(this.a);
        }
    }

    public final void b() throws IOException {
        jp1 jp1Var = this.j;
        if (jp1Var.T) {
            throw new IOException("stream closed");
        }
        if (jp1Var.R) {
            throw new IOException("stream finished");
        }
        if (this.m != 0) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            int i = this.m;
            sc0.n(i);
            throw new i14(i);
        }
    }

    public final void c(int i, IOException iOException) {
        sc0.o(i, "rstStatusCode");
        if (d(i, iOException)) {
            fp1 fp1Var = this.b;
            fp1Var.getClass();
            sc0.o(i, "statusCode");
            fp1Var.n0.r(this.a, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = kw4.a;
        synchronized (this) {
            if (this.m != 0) {
                return false;
            }
            this.m = i;
            this.n = iOException;
            notifyAll();
            if (this.i.S && this.j.R) {
                return false;
            }
            this.b.f(this.a);
            return true;
        }
    }

    public final void e(int i) {
        sc0.o(i, "errorCode");
        if (d(i, null)) {
            this.b.r(this.a, i);
        }
    }

    public final jp1 f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final synchronized boolean h() {
        try {
            if (this.m != 0) {
                return false;
            }
            kp1 kp1Var = this.i;
            if (kp1Var.S || kp1Var.V) {
                jp1 jp1Var = this.j;
                if ((jp1Var.R || jp1Var.T) && this.h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(sk1 sk1Var, boolean z) {
        boolean zH;
        xv1.f(sk1Var, "headers");
        byte[] bArr = kw4.a;
        synchronized (this) {
            try {
                if (this.h && z) {
                    this.i.getClass();
                } else {
                    this.h = true;
                    this.g.add(sk1Var);
                }
                if (z) {
                    this.i.S = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.b.f(this.a);
    }

    public final synchronized void j(int i) {
        sc0.o(i, "errorCode");
        if (this.m == 0) {
            this.m = i;
            notifyAll();
        }
    }
}
