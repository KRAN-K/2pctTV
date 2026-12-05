package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cz extends xc1 {
    public final /* synthetic */ dz S;
    public final /* synthetic */ dy T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz(dz dzVar, dy dyVar, kw3 kw3Var) {
        super(kw3Var);
        this.S = dzVar;
        this.T = dyVar;
    }

    @Override // defpackage.xc1, defpackage.kw3, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        dz dzVar = this.S;
        dy dyVar = this.T;
        synchronized (dzVar) {
            if (dyVar.a) {
                return;
            }
            dyVar.a = true;
            super.close();
            ((qa1) this.T.b).g();
        }
    }
}
