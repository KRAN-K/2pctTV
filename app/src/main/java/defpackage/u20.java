package defpackage;

import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u20 implements Executor {
    public static final t20 T = new t20(0);
    public final Object R = new Object();
    public ThreadPoolExecutor S;

    public u20() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), T);
        threadPoolExecutor.setRejectedExecutionHandler(new s20());
        this.S = threadPoolExecutor;
    }

    public final void a(l00 l00Var) {
        ThreadPoolExecutor threadPoolExecutor;
        l00Var.getClass();
        synchronized (this.R) {
            try {
                if (this.S.isShutdown()) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), T);
                    threadPoolExecutor2.setRejectedExecutionHandler(new s20());
                    this.S = threadPoolExecutor2;
                }
                threadPoolExecutor = this.S;
            } catch (Throwable th) {
                throw th;
            }
        }
        int iMax = Math.max(1, new LinkedHashSet(l00Var.f).size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.R) {
            this.S.execute(runnable);
        }
    }
}
