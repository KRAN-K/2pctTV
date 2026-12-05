package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ds3 implements Executor {
    public final Executor S;
    public final ArrayDeque R = new ArrayDeque();
    public final s4 T = new s4(this, 24);
    public int U = 1;
    public long V = 0;

    public ds3(Executor executor) {
        executor.getClass();
        this.S = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.R) {
            int i = this.U;
            if (i != 4 && i != 3) {
                long j = this.V;
                q4 q4Var = new q4(runnable, 2);
                this.R.add(q4Var);
                this.U = 2;
                try {
                    this.S.execute(this.T);
                    if (this.U != 2) {
                        return;
                    }
                    synchronized (this.R) {
                        try {
                            if (this.V == j && this.U == 2) {
                                this.U = 3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.R) {
                        try {
                            int i2 = this.U;
                            boolean z = true;
                            if ((i2 != 1 && i2 != 2) || !this.R.removeLastOccurrence(q4Var)) {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
            }
            this.R.add(runnable);
        }
    }
}
