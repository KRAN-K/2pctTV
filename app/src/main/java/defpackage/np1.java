package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class np1 implements Closeable {
    public static final Logger W = Logger.getLogger(wo1.class.getName());
    public final qx R;
    public final hx S;
    public int T;
    public boolean U;
    public final mn1 V;

    public np1(bg3 bg3Var) {
        xv1.f(bg3Var, "sink");
        this.R = bg3Var;
        hx hxVar = new hx();
        this.S = hxVar;
        this.T = 16384;
        this.V = new mn1(hxVar);
    }

    public final synchronized void a(gu3 gu3Var) {
        try {
            xv1.f(gu3Var, "peerSettings");
            if (this.U) {
                throw new IOException("closed");
            }
            int i = this.T;
            int i2 = gu3Var.a;
            if ((i2 & 32) != 0) {
                i = gu3Var.b[5];
            }
            this.T = i;
            if (((i2 & 2) != 0 ? gu3Var.b[1] : -1) != -1) {
                mn1 mn1Var = this.V;
                int i3 = (i2 & 2) != 0 ? gu3Var.b[1] : -1;
                mn1Var.getClass();
                int iMin = Math.min(i3, 16384);
                int i4 = mn1Var.d;
                if (i4 != iMin) {
                    if (iMin < i4) {
                        mn1Var.b = Math.min(mn1Var.b, iMin);
                    }
                    mn1Var.c = true;
                    mn1Var.d = iMin;
                    int i5 = mn1Var.h;
                    if (iMin < i5) {
                        if (iMin == 0) {
                            nk1[] nk1VarArr = mn1Var.e;
                            yg.t(0, nk1VarArr.length, null, nk1VarArr);
                            mn1Var.f = mn1Var.e.length - 1;
                            mn1Var.g = 0;
                            mn1Var.h = 0;
                        } else {
                            mn1Var.a(i5 - iMin);
                        }
                    }
                }
            }
            f(0, 0, 4, 1);
            this.R.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.U = true;
        this.R.close();
    }

    public final synchronized void d(boolean z, int i, hx hxVar, int i2) {
        if (this.U) {
            throw new IOException("closed");
        }
        f(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            qx qxVar = this.R;
            xv1.c(hxVar);
            qxVar.M(hxVar, i2);
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = W;
        if (logger.isLoggable(level)) {
            logger.fine(wo1.a(i, i2, i3, i4, false));
        }
        if (i2 > this.T) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.T + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            throw new IllegalArgumentException(cd2.l(i, "reserved bit set: ").toString());
        }
        byte[] bArr = kw4.a;
        qx qxVar = this.R;
        xv1.f(qxVar, "<this>");
        qxVar.writeByte((i2 >>> 16) & 255);
        qxVar.writeByte((i2 >>> 8) & 255);
        qxVar.writeByte(i2 & 255);
        qxVar.writeByte(i3 & 255);
        qxVar.writeByte(i4 & 255);
        qxVar.writeInt(i & Integer.MAX_VALUE);
    }

    public final synchronized void flush() {
        if (this.U) {
            throw new IOException("closed");
        }
        this.R.flush();
    }

    public final synchronized void k(int i, byte[] bArr, int i2) {
        sc0.o(i2, "errorCode");
        if (this.U) {
            throw new IOException("closed");
        }
        if (t00.B(i2) == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        f(0, bArr.length + 8, 7, 0);
        this.R.writeInt(i);
        this.R.writeInt(t00.B(i2));
        if (bArr.length != 0) {
            this.R.write(bArr);
        }
        this.R.flush();
    }

    public final synchronized void n(boolean z, int i, ArrayList arrayList) {
        if (this.U) {
            throw new IOException("closed");
        }
        this.V.d(arrayList);
        long j = this.S.S;
        long jMin = Math.min(this.T, j);
        int i2 = j == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        f(i, (int) jMin, 1, i2);
        this.R.M(this.S, jMin);
        if (j > jMin) {
            long j2 = j - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.T, j2);
                j2 -= jMin2;
                f(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                this.R.M(this.S, jMin2);
            }
        }
    }

    public final synchronized void q(int i, int i2, boolean z) {
        if (this.U) {
            throw new IOException("closed");
        }
        f(0, 8, 6, z ? 1 : 0);
        this.R.writeInt(i);
        this.R.writeInt(i2);
        this.R.flush();
    }

    public final synchronized void r(int i, int i2) {
        sc0.o(i2, "errorCode");
        if (this.U) {
            throw new IOException("closed");
        }
        if (t00.B(i2) == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        f(i, 4, 3, 0);
        this.R.writeInt(t00.B(i2));
        this.R.flush();
    }

    public final synchronized void v(int i, long j) {
        if (this.U) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        f(i, 4, 8, 0);
        this.R.writeInt((int) j);
        this.R.flush();
    }
}
