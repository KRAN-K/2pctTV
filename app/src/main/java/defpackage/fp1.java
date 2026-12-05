package defpackage;

import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fp1 implements Closeable {
    public static final gu3 q0;
    public final yo1 R;
    public final LinkedHashMap S = new LinkedHashMap();
    public final String T;
    public int U;
    public int V;
    public boolean W;
    public final m94 X;
    public final l94 Y;
    public final l94 Z;
    public final l94 a0;
    public final oi1 b0;
    public long c0;
    public long d0;
    public long e0;
    public long f0;
    public final gu3 g0;
    public gu3 h0;
    public long i0;
    public long j0;
    public long k0;
    public long l0;
    public final Socket m0;
    public final np1 n0;
    public final bp1 o0;
    public final LinkedHashSet p0;

    static {
        gu3 gu3Var = new gu3();
        gu3Var.c(7, 65535);
        gu3Var.c(5, 16384);
        q0 = gu3Var;
    }

    public fp1(jl2 jl2Var) {
        this.R = (yo1) jl2Var.f;
        String str = (String) jl2Var.c;
        if (str == null) {
            xv1.q("connectionName");
            throw null;
        }
        this.T = str;
        this.V = 3;
        m94 m94Var = (m94) jl2Var.a;
        this.X = m94Var;
        this.Y = m94Var.e();
        this.Z = m94Var.e();
        this.a0 = m94Var.e();
        this.b0 = oi1.c0;
        gu3 gu3Var = new gu3();
        gu3Var.c(7, AccessibilityEventCompat.TYPE_ASSIST_READING_CONTEXT);
        this.g0 = gu3Var;
        gu3 gu3Var2 = q0;
        this.h0 = gu3Var2;
        this.l0 = gu3Var2.a();
        Socket socket = (Socket) jl2Var.b;
        if (socket == null) {
            xv1.q("socket");
            throw null;
        }
        this.m0 = socket;
        bg3 bg3Var = (bg3) jl2Var.e;
        if (bg3Var == null) {
            xv1.q("sink");
            throw null;
        }
        this.n0 = new np1(bg3Var);
        cg3 cg3Var = (cg3) jl2Var.d;
        if (cg3Var == null) {
            xv1.q("source");
            throw null;
        }
        this.o0 = new bp1(this, new ip1(cg3Var));
        this.p0 = new LinkedHashSet();
    }

    public final void a(int i, int i2, IOException iOException) {
        int i3;
        Object[] array;
        sc0.o(i, "connectionCode");
        sc0.o(i2, "streamCode");
        byte[] bArr = kw4.a;
        try {
            k(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.S.isEmpty()) {
                array = null;
            } else {
                array = this.S.values().toArray(new mp1[0]);
                this.S.clear();
            }
        }
        mp1[] mp1VarArr = (mp1[]) array;
        if (mp1VarArr != null) {
            for (mp1 mp1Var : mp1VarArr) {
                try {
                    mp1Var.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.n0.close();
        } catch (IOException unused3) {
        }
        try {
            this.m0.close();
        } catch (IOException unused4) {
        }
        this.Y.f();
        this.Z.f();
        this.a0.f();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a(1, 9, null);
    }

    public final synchronized mp1 d(int i) {
        return (mp1) this.S.get(Integer.valueOf(i));
    }

    public final synchronized mp1 f(int i) {
        mp1 mp1Var;
        mp1Var = (mp1) this.S.remove(Integer.valueOf(i));
        notifyAll();
        return mp1Var;
    }

    public final void flush() {
        this.n0.flush();
    }

    public final void k(int i) {
        sc0.o(i, "statusCode");
        synchronized (this.n0) {
            synchronized (this) {
                if (this.W) {
                    return;
                }
                this.W = true;
                this.n0.k(this.U, kw4.a, i);
            }
        }
    }

    public final synchronized void n(long j) {
        long j2 = this.i0 + j;
        this.i0 = j2;
        long j3 = j2 - this.j0;
        if (j3 >= this.g0.a() / 2) {
            v(0, j3);
            this.j0 += j3;
        }
    }

    public final void q(int i, boolean z, hx hxVar, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.n0.d(z, i, hxVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j2 = this.k0;
                            j3 = this.l0;
                            if (j2 >= j3) {
                                if (!this.S.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.n0.T);
                j4 = iMin;
                this.k0 += j4;
            }
            j -= j4;
            this.n0.d(z && j == 0, i, hxVar, iMin);
        }
    }

    public final void r(int i, int i2) {
        sc0.o(i2, "errorCode");
        this.Y.c(new ap1(this.T + '[' + i + "] writeSynReset", this, i, i2, 2), 0L);
    }

    public final void v(int i, long j) {
        this.Y.c(new ep1(this.T + '[' + i + "] windowUpdate", this, i, j), 0L);
    }
}
