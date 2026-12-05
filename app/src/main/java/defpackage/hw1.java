package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hw1 extends fx1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater W = AtomicIntegerFieldUpdater.newUpdater(hw1.class, "_invoked$volatile");
    public final sv1 V;
    private volatile /* synthetic */ int _invoked$volatile;

    public hw1(sv1 sv1Var) {
        this.V = sv1Var;
    }

    @Override // defpackage.sv1
    public final void b(Throwable th) {
        if (W.compareAndSet(this, 0, 1)) {
            this.V.b(th);
        }
    }
}
