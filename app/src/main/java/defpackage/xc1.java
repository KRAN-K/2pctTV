package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xc1 implements kw3 {
    public final kw3 R;

    public xc1(kw3 kw3Var) {
        xv1.f(kw3Var, "delegate");
        this.R = kw3Var;
    }

    @Override // defpackage.kw3
    public void M(hx hxVar, long j) {
        this.R.M(hxVar, j);
    }

    @Override // defpackage.kw3
    public final sb4 c() {
        return this.R.c();
    }

    @Override // defpackage.kw3, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        this.R.close();
    }

    @Override // defpackage.kw3, java.io.Flushable
    public void flush() {
        this.R.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.R + ')';
    }
}
