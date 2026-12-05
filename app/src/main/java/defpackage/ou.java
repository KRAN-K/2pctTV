package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ou extends b0 {
    public final Thread U;
    public final m51 V;

    public ou(kk0 kk0Var, Thread thread, m51 m51Var) {
        super(kk0Var, true);
        this.U = thread;
        this.V = m51Var;
    }

    @Override // defpackage.nx1
    public final void p(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.U;
        if (xv1.a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
