package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nh implements rx3 {
    public final /* synthetic */ int R;
    public final Object S;
    public final Object T;

    public /* synthetic */ nh(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        switch (this.R) {
            case 0:
                return (kx3) this.S;
            default:
                return (sb4) this.T;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.R) {
            case 0:
                kx3 kx3Var = (kx3) this.S;
                nh nhVar = (nh) this.T;
                kx3Var.h();
                try {
                    try {
                        nhVar.close();
                        if (kx3Var.i()) {
                            throw kx3Var.k(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!kx3Var.i()) {
                            throw e;
                        }
                        throw kx3Var.k(e);
                    }
                } catch (Throwable th) {
                    kx3Var.i();
                    throw th;
                }
            default:
                ((InputStream) this.S).close();
                return;
        }
    }

    @Override // defpackage.rx3
    public final long s(hx hxVar, long j) throws IOException {
        switch (this.R) {
            case 0:
                xv1.f(hxVar, "sink");
                kx3 kx3Var = (kx3) this.S;
                nh nhVar = (nh) this.T;
                kx3Var.h();
                try {
                    try {
                        long jS = nhVar.s(hxVar, j);
                        if (kx3Var.i()) {
                            throw kx3Var.k(null);
                        }
                        return jS;
                    } catch (IOException e) {
                        if (kx3Var.i()) {
                            throw kx3Var.k(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    kx3Var.i();
                    throw th;
                }
            default:
                xv1.f(hxVar, "sink");
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    throw new IllegalArgumentException(cd2.n(j, "byteCount < 0: ").toString());
                }
                try {
                    ((sb4) this.T).f();
                    cr3 cr3VarV = hxVar.V(1);
                    int i = ((InputStream) this.S).read(cr3VarV.a, cr3VarV.c, (int) Math.min(j, 8192 - cr3VarV.c));
                    if (i == -1) {
                        if (cr3VarV.b == cr3VarV.c) {
                            hxVar.R = cr3VarV.a();
                            kr3.a(cr3VarV);
                        }
                        return -1L;
                    }
                    cr3VarV.c += i;
                    long j2 = i;
                    hxVar.S += j2;
                    return j2;
                } catch (AssertionError e2) {
                    if (d16.c(e2)) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
        }
    }

    public final String toString() {
        switch (this.R) {
            case 0:
                return "AsyncTimeout.source(" + ((nh) this.T) + ')';
            default:
                return "source(" + ((InputStream) this.S) + ')';
        }
    }
}
