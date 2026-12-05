package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zk4 extends z0 implements RunnableFuture, q0 {
    public volatile yk4 Y;

    public zk4(Callable callable) {
        this.Y = new yk4(this, callable);
    }

    @Override // defpackage.z0
    public final void c() {
        yk4 yk4Var;
        Object obj = this.R;
        if ((obj instanceof d0) && ((d0) obj).a && (yk4Var = this.Y) != null) {
            w85 w85Var = yk4.V;
            w85 w85Var2 = yk4.U;
            Runnable runnable = (Runnable) yk4Var.get();
            if (runnable instanceof Thread) {
                vv1 vv1Var = new vv1(yk4Var);
                vv1.a(vv1Var, Thread.currentThread());
                if (yk4Var.compareAndSet(runnable, vv1Var)) {
                    try {
                        ((Thread) runnable).interrupt();
                        if (((Runnable) yk4Var.getAndSet(w85Var2)) == w85Var) {
                            LockSupport.unpark((Thread) runnable);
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
        this.Y = null;
    }

    @Override // defpackage.z0
    public final String i() {
        yk4 yk4Var = this.Y;
        if (yk4Var == null) {
            return super.i();
        }
        return "task=[" + yk4Var + "]";
    }

    @Override // defpackage.z0, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.R instanceof d0;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        yk4 yk4Var = this.Y;
        if (yk4Var != null) {
            yk4Var.run();
        }
        this.Y = null;
    }
}
