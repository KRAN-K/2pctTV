package defpackage;

import android.os.Handler;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yj1 implements RunnableScheduledFuture {
    public final AtomicReference R = new AtomicReference(null);
    public final long S;
    public final Callable T;
    public final zz U;

    public yj1(Handler handler, long j, Callable callable) {
        this.S = j;
        this.T = callable;
        ah2 ah2Var = new ah2();
        ah2Var.T = this;
        ah2Var.R = handler;
        ah2Var.S = callable;
        this.U = f56.a(ah2Var);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.U.cancel(z);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.U.S.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.S - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.U.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.U.S.isDone();
    }

    @Override // java.util.concurrent.RunnableScheduledFuture
    public final boolean isPeriodic() {
        return false;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        wz wzVar = (wz) this.R.getAndSet(null);
        if (wzVar != null) {
            try {
                wzVar.a(this.T.call());
            } catch (Exception e) {
                wzVar.b(e);
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.U.S.get(j, timeUnit);
    }
}
