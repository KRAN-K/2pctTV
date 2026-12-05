package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fe6 extends oc6 implements RunnableFuture {
    public volatile yk4 Z;

    public fe6(Callable callable) {
        this.Z = new yk4(this, callable);
    }

    @Override // defpackage.oc6
    public final String e() {
        yk4 yk4Var = this.Z;
        return yk4Var != null ? cd2.p("task=[", yk4Var.toString(), "]") : super.e();
    }

    @Override // defpackage.oc6
    public final void f() {
        yk4 yk4Var;
        Object obj = this.S;
        if ((obj instanceof ec6) && ((ec6) obj).a && (yk4Var = this.Z) != null) {
            w85 w85Var = yk4.X;
            w85 w85Var2 = yk4.W;
            Runnable runnable = (Runnable) yk4Var.get();
            if (runnable instanceof Thread) {
                jd6 jd6Var = new jd6(yk4Var);
                jd6Var.setExclusiveOwnerThread(Thread.currentThread());
                if (yk4Var.compareAndSet(runnable, jd6Var)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) yk4Var.getAndSet(w85Var2)) == w85Var) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) yk4Var.getAndSet(w85Var2)) == w85Var) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.Z = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        yk4 yk4Var = this.Z;
        if (yk4Var != null) {
            yk4Var.run();
        }
        this.Z = null;
    }
}
