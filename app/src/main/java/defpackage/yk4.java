package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yk4 extends AtomicReference implements Runnable {
    public static final w85 U;
    public static final w85 V;
    public static final w85 W;
    public static final w85 X;
    public final /* synthetic */ int R = 1;
    public final Callable S;
    public final /* synthetic */ Object T;

    static {
        int i = 3;
        U = new w85(i);
        V = new w85(i);
        int i2 = 5;
        W = new w85(i2);
        X = new w85(i2);
    }

    public yk4(fe6 fe6Var, Callable callable) {
        this.T = fe6Var;
        callable.getClass();
        this.S = callable;
    }

    public void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        vv1 vv1Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof vv1;
            w85 w85Var = V;
            if (!z2 && runnable != w85Var) {
                break;
            }
            if (z2) {
                vv1Var = (vv1) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == w85Var || compareAndSet(runnable, w85Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(vv1Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        jd6 jd6Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof jd6;
            w85 w85Var = X;
            if (!z2) {
                if (runnable != w85Var) {
                    break;
                }
            } else {
                jd6Var = (jd6) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == w85Var || compareAndSet(runnable, w85Var)) {
                z = Thread.interrupted() || z;
                LockSupport.park(jd6Var);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCall;
        Object objCall2;
        switch (this.R) {
            case 0:
                zk4 zk4Var = (zk4) this.T;
                Thread threadCurrentThread = Thread.currentThread();
                if (compareAndSet(null, threadCurrentThread)) {
                    boolean zIsDone = zk4Var.isDone();
                    w85 w85Var = U;
                    if (zIsDone) {
                        objCall = null;
                    } else {
                        try {
                            objCall = this.S.call();
                            break;
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                    break;
                                }
                                if (!compareAndSet(threadCurrentThread, w85Var)) {
                                    a(threadCurrentThread);
                                }
                                if (zIsDone) {
                                    return;
                                }
                                zk4Var.k(th);
                                return;
                            } catch (Throwable th2) {
                                if (!compareAndSet(threadCurrentThread, w85Var)) {
                                    a(threadCurrentThread);
                                }
                                if (!zIsDone) {
                                    if (z0.W.b(zk4Var, null, z0.X)) {
                                        z0.e(zk4Var, false);
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                    if (!compareAndSet(threadCurrentThread, w85Var)) {
                        a(threadCurrentThread);
                    }
                    if (zIsDone) {
                        return;
                    }
                    if (objCall == null) {
                        objCall = z0.X;
                    }
                    if (z0.W.b(zk4Var, null, objCall)) {
                        z0.e(zk4Var, false);
                        return;
                    }
                    return;
                }
                return;
            default:
                fe6 fe6Var = (fe6) this.T;
                Thread threadCurrentThread2 = Thread.currentThread();
                if (compareAndSet(null, threadCurrentThread2)) {
                    boolean zIsDone2 = fe6Var.isDone();
                    w85 w85Var2 = W;
                    if (!zIsDone2) {
                        try {
                            objCall2 = this.S.call();
                        } catch (Throwable th3) {
                            try {
                                if (th3 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(threadCurrentThread2, w85Var2)) {
                                    b(threadCurrentThread2);
                                }
                                boolean zJ = oc6.X.j(fe6Var, null, new fc6(th3));
                                if (zJ) {
                                    return;
                                } else {
                                    return;
                                }
                            } finally {
                                if (!compareAndSet(threadCurrentThread2, w85Var2)) {
                                    b(threadCurrentThread2);
                                }
                                if (oc6.X.j(fe6Var, null, oc6.Y)) {
                                    oc6.i(fe6Var);
                                }
                            }
                        }
                        break;
                    } else {
                        objCall2 = null;
                    }
                    if (!compareAndSet(threadCurrentThread2, w85Var2)) {
                        b(threadCurrentThread2);
                    }
                    if (zIsDone2) {
                        return;
                    }
                    if (objCall2 == null) {
                        objCall2 = oc6.Y;
                    }
                    if (oc6.X.j(fe6Var, null, objCall2)) {
                        oc6.i(fe6Var);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        String strP;
        switch (this.R) {
            case 0:
                Runnable runnable = (Runnable) get();
                if (runnable == U) {
                    str = "running=[DONE]";
                } else if (runnable instanceof vv1) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                } else {
                    str = "running=[NOT STARTED YET]";
                }
                return str + ", " + this.S.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == W) {
                    strP = "running=[DONE]";
                } else if (runnable2 instanceof jd6) {
                    strP = "running=[INTERRUPTED]";
                } else {
                    strP = runnable2 instanceof Thread ? cd2.p("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]") : "running=[NOT STARTED YET]";
                }
                return sc0.f(strP, ", ", this.S.toString());
        }
    }

    public yk4(zk4 zk4Var, Callable callable) {
        this.T = zk4Var;
        callable.getClass();
        this.S = callable;
    }
}
