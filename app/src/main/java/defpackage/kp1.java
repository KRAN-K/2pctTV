package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kp1 implements rx3 {
    public final long R;
    public boolean S;
    public final hx T = new hx();
    public final hx U = new hx();
    public boolean V;
    public final /* synthetic */ mp1 W;

    public kp1(mp1 mp1Var, long j, boolean z) {
        this.W = mp1Var;
        this.R = j;
        this.S = z;
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        return this.W.k;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        mp1 mp1Var = this.W;
        synchronized (mp1Var) {
            this.V = true;
            hx hxVar = this.U;
            j = hxVar.S;
            hxVar.a();
            mp1Var.notifyAll();
        }
        if (j > 0) {
            mp1 mp1Var2 = this.W;
            byte[] bArr = kw4.a;
            mp1Var2.b.n(j);
        }
        this.W.a();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0095 A[LOOP:0: B:4:0x000e->B:47:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x009d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:76:0x0099 A[SYNTHETIC] */
    @Override // defpackage.rx3
    public final long s(hx hxVar, long j) throws Throwable {
        int i;
        Throwable i14Var;
        boolean z;
        long jS;
        xv1.f(hxVar, "sink");
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException(cd2.n(j, "byteCount < 0: ").toString());
        }
        while (true) {
            mp1 mp1Var = this.W;
            synchronized (mp1Var) {
                mp1Var.k.h();
                try {
                    synchronized (mp1Var) {
                        i = mp1Var.m;
                    }
                    if (z) {
                        if (jS != -1) {
                            return jS;
                        }
                        if (i14Var == null) {
                            return -1L;
                        }
                        throw i14Var;
                    }
                    j2 = 0;
                } catch (Throwable th) {
                    mp1Var.k.k();
                    throw th;
                }
            }
            if (i != 0 && !this.S) {
                i14Var = mp1Var.n;
                if (i14Var == null) {
                    synchronized (mp1Var) {
                        int i2 = mp1Var.m;
                        sc0.n(i2);
                        i14Var = new i14(i2);
                    }
                }
                throw th;
            }
            i14Var = null;
            if (this.V) {
                throw new IOException("stream closed");
            }
            hx hxVar2 = this.U;
            long j3 = hxVar2.S;
            z = false;
            if (j3 > j2) {
                jS = hxVar2.s(hxVar, Math.min(j, j3));
                long j4 = mp1Var.c + jS;
                mp1Var.c = j4;
                long j5 = j4 - mp1Var.d;
                if (i14Var == null && j5 >= mp1Var.b.g0.a() / 2) {
                    mp1Var.b.v(mp1Var.a, j5);
                    mp1Var.d = mp1Var.c;
                }
            } else {
                if (!this.S && i14Var == null) {
                    try {
                        mp1Var.wait();
                        z = true;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                jS = -1;
            }
            mp1Var.k.k();
            if (z) {
                if (jS != -1) {
                    return jS;
                }
                if (i14Var == null) {
                    return -1L;
                }
                throw i14Var;
            }
            j2 = 0;
        }
    }
}
