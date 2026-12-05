package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mh implements kw3 {
    public final /* synthetic */ int R;
    public final Object S;
    public final Object T;

    public /* synthetic */ mh(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0093 A[LOOP:1: B:12:0x005a->B:25:0x0093, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0095 A[SYNTHETIC] */
    @Override // defpackage.kw3
    public final void M(hx hxVar, long j) throws IOException {
        kx3 kx3Var;
        switch (this.R) {
            case 0:
                k16.b(hxVar.S, 0L, j);
                long j2 = j;
                while (true) {
                    long j3 = 0;
                    if (j2 <= 0) {
                        return;
                    }
                    cr3 cr3Var = hxVar.R;
                    xv1.c(cr3Var);
                    try {
                        try {
                            while (j3 < 65536) {
                                j3 += (long) (cr3Var.c - cr3Var.b);
                                if (j3 >= j2) {
                                    j3 = j2;
                                    kx3Var = (kx3) this.S;
                                    mh mhVar = (mh) this.T;
                                    kx3Var.h();
                                    mhVar.M(hxVar, j3);
                                    if (!kx3Var.i()) {
                                        throw kx3Var.k(null);
                                    }
                                    j2 -= j3;
                                } else {
                                    cr3Var = cr3Var.f;
                                    xv1.c(cr3Var);
                                }
                            }
                            mhVar.M(hxVar, j3);
                            if (!kx3Var.i()) {
                                throw kx3Var.k(null);
                            }
                            j2 -= j3;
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
                    kx3Var = (kx3) this.S;
                    mh mhVar2 = (mh) this.T;
                    kx3Var.h();
                }
                break;
            default:
                k16.b(hxVar.S, 0L, j);
                while (j > 0) {
                    ((sb4) this.T).f();
                    cr3 cr3Var2 = hxVar.R;
                    xv1.c(cr3Var2);
                    int iMin = (int) Math.min(j, cr3Var2.c - cr3Var2.b);
                    ((OutputStream) this.S).write(cr3Var2.a, cr3Var2.b, iMin);
                    int i = cr3Var2.b + iMin;
                    cr3Var2.b = i;
                    long j4 = iMin;
                    j -= j4;
                    hxVar.S -= j4;
                    if (i == cr3Var2.c) {
                        hxVar.R = cr3Var2.a();
                        kr3.a(cr3Var2);
                    }
                }
                return;
        }
    }

    @Override // defpackage.kw3
    public final sb4 c() {
        switch (this.R) {
            case 0:
                return (kx3) this.S;
            default:
                return (sb4) this.T;
        }
    }

    @Override // defpackage.kw3, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        switch (this.R) {
            case 0:
                kx3 kx3Var = (kx3) this.S;
                mh mhVar = (mh) this.T;
                kx3Var.h();
                try {
                    try {
                        mhVar.close();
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
                ((OutputStream) this.S).close();
                return;
        }
    }

    @Override // defpackage.kw3, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.R) {
            case 0:
                kx3 kx3Var = (kx3) this.S;
                mh mhVar = (mh) this.T;
                kx3Var.h();
                try {
                    try {
                        mhVar.flush();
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
                ((OutputStream) this.S).flush();
                return;
        }
    }

    public final String toString() {
        switch (this.R) {
            case 0:
                return "AsyncTimeout.sink(" + ((mh) this.T) + ')';
            default:
                return "sink(" + ((OutputStream) this.S) + ')';
        }
    }
}
