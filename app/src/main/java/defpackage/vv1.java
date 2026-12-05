package defpackage;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vv1 extends AbstractOwnableSynchronizer implements Runnable {
    public final yk4 R;

    public vv1(yk4 yk4Var) {
        this.R = yk4Var;
    }

    public static void a(vv1 vv1Var, Thread thread) {
        vv1Var.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.R.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
