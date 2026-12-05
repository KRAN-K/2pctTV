package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tm2 extends qm2 implements ScheduledExecutorService {
    public final ScheduledExecutorService S;

    public tm2(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.S = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        zk4 zk4Var = new zk4(callable);
        return new rm2(zk4Var, this.S.schedule(zk4Var, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        sm2 sm2Var = new sm2(runnable);
        return new rm2(sm2Var, this.S.scheduleAtFixedRate(sm2Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        sm2 sm2Var = new sm2(runnable);
        return new rm2(sm2Var, this.S.scheduleWithFixedDelay(sm2Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        zk4 zk4Var = new zk4(Executors.callable(runnable, null));
        return new rm2(zk4Var, this.S.schedule(zk4Var, j, timeUnit));
    }
}
