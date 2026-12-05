package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qt2 extends wl3 {
    public final wl3 S;
    public final cg3 T;
    public IOException U;

    public qt2(wl3 wl3Var) {
        this.S = wl3Var;
        this.T = d16.b(new zy(this, wl3Var.n()));
    }

    @Override // defpackage.wl3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.S.close();
    }

    @Override // defpackage.wl3
    public final long f() {
        return this.S.f();
    }

    @Override // defpackage.wl3
    public final tj2 k() {
        return this.S.k();
    }

    @Override // defpackage.wl3
    public final rx n() {
        return this.T;
    }
}
