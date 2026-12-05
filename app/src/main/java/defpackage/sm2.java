package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sm2 extends r0 implements Runnable {
    public final Runnable Y;

    public sm2(Runnable runnable) {
        runnable.getClass();
        this.Y = runnable;
    }

    @Override // defpackage.z0
    public final String i() {
        return "task=[" + this.Y + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.Y.run();
        } catch (Throwable th) {
            k(th);
            throw th;
        }
    }
}
