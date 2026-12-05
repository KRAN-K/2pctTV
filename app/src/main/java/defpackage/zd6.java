package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zd6 extends oc6 implements Runnable {
    public final Runnable Z;

    public zd6(Runnable runnable) {
        runnable.getClass();
        this.Z = runnable;
    }

    @Override // defpackage.oc6
    public final String e() {
        return cd2.p("task=[", this.Z.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.Z.run();
        } catch (Error | RuntimeException e) {
            if (oc6.X.j(this, null, new fc6(e))) {
                oc6.i(this);
            }
            throw e;
        }
    }
}
