package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yc1 implements rx3 {
    public final rx3 R;

    public yc1(rx3 rx3Var) {
        xv1.f(rx3Var, "delegate");
        this.R = rx3Var;
    }

    @Override // defpackage.rx3
    public final sb4 c() {
        return this.R.c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.R.close();
    }

    @Override // defpackage.rx3
    public long s(hx hxVar, long j) {
        xv1.f(hxVar, "sink");
        return this.R.s(hxVar, j);
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.R + ')';
    }
}
