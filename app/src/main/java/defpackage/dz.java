package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dz implements Closeable, Flushable {
    public final dw0 R;

    public dz(File file) {
        this.R = new dw0(file, m94.i);
    }

    public final void a(dk3 dk3Var) {
        xv1.f(dk3Var, "request");
        dw0 dw0Var = this.R;
        String strE = y46.e(dk3Var.a);
        synchronized (dw0Var) {
            xv1.f(strE, "key");
            dw0Var.n();
            dw0Var.a();
            dw0.L(strE);
            zv0 zv0Var = (zv0) dw0Var.X.get(strE);
            if (zv0Var == null) {
                return;
            }
            dw0Var.J(zv0Var);
            if (dw0Var.V <= 10485760) {
                dw0Var.d0 = false;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.R.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.R.flush();
    }
}
