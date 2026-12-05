package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a61 extends z51 implements et0 {
    public final Executor T;

    public a61(Executor executor) {
        Method method;
        this.T = executor;
        Method method2 = bg0.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = bg0.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.et0
    public final ow0 E(long j, ub4 ub4Var, kk0 kk0Var) {
        Executor executor = this.T;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(ub4Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                dx1 dx1Var = (dx1) kk0Var.K(df6.Y);
                if (dx1Var != null) {
                    dx1Var.d(cancellationException);
                }
            }
        }
        return scheduledFutureSchedule != null ? new nw0(scheduledFutureSchedule) : kq0.a0.E(j, ub4Var, kk0Var);
    }

    @Override // defpackage.et0
    public final void G(long j, f40 f40Var) {
        Executor executor = this.T;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            lg1 lg1Var = new lg1(this, f40Var, 10);
            kk0 kk0Var = f40Var.V;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(lg1Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                dx1 dx1Var = (dx1) kk0Var.K(df6.Y);
                if (dx1Var != null) {
                    dx1Var.d(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            f40Var.x(new z30(scheduledFutureSchedule, 0));
        } else {
            kq0.a0.G(j, f40Var);
        }
    }

    @Override // defpackage.mk0
    public final void T(kk0 kk0Var, Runnable runnable) {
        try {
            this.T.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            dx1 dx1Var = (dx1) kk0Var.K(df6.Y);
            if (dx1Var != null) {
                dx1Var.d(cancellationException);
            }
            jw0.b.T(kk0Var, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.T;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a61) && ((a61) obj).T == this.T;
    }

    public final int hashCode() {
        return System.identityHashCode(this.T);
    }

    @Override // defpackage.mk0
    public final String toString() {
        return this.T.toString();
    }
}
