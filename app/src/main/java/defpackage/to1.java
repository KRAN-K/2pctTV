package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class to1 implements kw3 {
    public final ad1 R;
    public boolean S;
    public final /* synthetic */ vo1 T;

    public to1(vo1 vo1Var) {
        this.T = vo1Var;
        this.R = new ad1(vo1Var.d.c());
    }

    @Override // defpackage.kw3
    public final void M(hx hxVar, long j) {
        if (this.S) {
            throw new IllegalStateException("closed");
        }
        kw4.c(hxVar.S, 0L, j);
        this.T.d.M(hxVar, j);
    }

    @Override // defpackage.kw3
    public final sb4 c() {
        return this.R;
    }

    @Override // defpackage.kw3, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.S) {
            return;
        }
        this.S = true;
        ad1 ad1Var = this.R;
        sb4 sb4Var = ad1Var.e;
        ad1Var.e = sb4.d;
        sb4Var.a();
        sb4Var.b();
        this.T.e = 3;
    }

    @Override // defpackage.kw3, java.io.Flushable
    public final void flush() {
        if (this.S) {
            return;
        }
        this.T.d.flush();
    }
}
