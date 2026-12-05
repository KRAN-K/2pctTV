package defpackage;

import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jp1 implements kw3 {
    public final boolean R;
    public final hx S = new hx();
    public boolean T;
    public final /* synthetic */ mp1 U;

    public jp1(mp1 mp1Var, boolean z) {
        this.U = mp1Var;
        this.R = z;
    }

    @Override // defpackage.kw3
    public final void M(hx hxVar, long j) {
        byte[] bArr = kw4.a;
        hx hxVar2 = this.S;
        hxVar2.M(hxVar, j);
        while (hxVar2.S >= 16384) {
            a(false);
        }
    }

    public final void a(boolean z) {
        long jMin;
        boolean z2;
        mp1 mp1Var = this.U;
        synchronized (mp1Var) {
            mp1Var.l.h();
            while (mp1Var.e >= mp1Var.f && !this.R && !this.T) {
                try {
                    synchronized (mp1Var) {
                        int i = mp1Var.m;
                        if (i != 0) {
                            break;
                        }
                        try {
                            mp1Var.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                } catch (Throwable th) {
                    mp1Var.l.k();
                    throw th;
                }
            }
            mp1Var.l.k();
            mp1Var.b();
            jMin = Math.min(mp1Var.f - mp1Var.e, this.S.S);
            mp1Var.e += jMin;
            z2 = z && jMin == this.S.S;
        }
        this.U.l.h();
        try {
            mp1 mp1Var2 = this.U;
            mp1Var2.b.q(mp1Var2.a, z2, this.S, jMin);
        } finally {
            this.U.l.k();
        }
    }

    @Override // defpackage.kw3
    public final sb4 c() {
        return this.U.l;
    }

    @Override // defpackage.kw3, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        boolean z;
        mp1 mp1Var = this.U;
        byte[] bArr = kw4.a;
        synchronized (mp1Var) {
            if (this.T) {
                return;
            }
            synchronized (mp1Var) {
                z = mp1Var.m == 0;
            }
            mp1 mp1Var2 = this.U;
            if (!mp1Var2.j.R) {
                if (this.S.S > 0) {
                    while (this.S.S > 0) {
                        a(true);
                    }
                } else if (z) {
                    mp1Var2.b.q(mp1Var2.a, true, null, 0L);
                }
            }
            synchronized (this.U) {
                this.T = true;
            }
            this.U.b.flush();
            this.U.a();
        }
    }

    @Override // defpackage.kw3, java.io.Flushable
    public final void flush() {
        mp1 mp1Var = this.U;
        byte[] bArr = kw4.a;
        synchronized (mp1Var) {
            mp1Var.b();
        }
        while (this.S.S > 0) {
            a(false);
            this.U.b.flush();
        }
    }
}
