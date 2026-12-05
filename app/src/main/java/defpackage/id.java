package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class id implements Executor {
    public final /* synthetic */ int R;
    public final ArrayDeque S;
    public Runnable T;
    public final Object U;
    public final Executor V;

    public id(Executor executor) {
        this.R = 1;
        this.V = executor;
        this.S = new ArrayDeque();
        this.U = new Object();
    }

    public final void a() {
        switch (this.R) {
            case 0:
                synchronized (this.U) {
                    try {
                        Runnable runnable = (Runnable) this.S.poll();
                        this.T = runnable;
                        if (runnable != null) {
                            ((rv0) this.V).execute(runnable);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                Runnable runnable2 = (Runnable) this.S.poll();
                this.T = runnable2;
                if (runnable2 != null) {
                    this.V.execute(runnable2);
                    return;
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.R) {
            case 0:
                synchronized (this.U) {
                    try {
                        this.S.add(new g(this, runnable, 7));
                        if (this.T == null) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                synchronized (this.U) {
                    try {
                        this.S.add(new kg1(this, runnable, 9));
                        if (this.T == null) {
                            a();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    public id(rv0 rv0Var) {
        this.R = 0;
        this.U = new Object();
        this.S = new ArrayDeque();
        this.V = rv0Var;
    }
}
