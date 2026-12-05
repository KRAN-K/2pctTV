package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class be6 extends sd6 implements ScheduledExecutorService {
    public final ScheduledExecutorService S;

    public be6(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.S = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        fe6 fe6Var = new fe6(Executors.callable(runnable, null));
        return new ud6(fe6Var, this.S.schedule(fe6Var, j, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zd6 zd6Var = new zd6(runnable);
        return new ud6(zd6Var, this.S.scheduleAtFixedRate(zd6Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zd6 zd6Var = new zd6(runnable);
        return new ud6(zd6Var, this.S.scheduleWithFixedDelay(zd6Var, j, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        fe6 fe6Var = new fe6(callable);
        return new ud6(fe6Var, this.S.schedule(fe6Var, j, timeUnit));
    }
}
