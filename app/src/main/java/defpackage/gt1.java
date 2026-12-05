package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class gt1 implements s42 {
    public static final gt1 T = new gt1(null, 0);
    public final /* synthetic */ int R;
    public final Object S;

    public /* synthetic */ gt1(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.s42
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            ej5.c("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException {
        switch (this.R) {
            case 0:
                return this.S;
            default:
                throw new ExecutionException((Throwable) this.S);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        switch (this.R) {
            case 0:
                return super.toString() + "[status=SUCCESS, result=[" + this.S + "]]";
            default:
                return super.toString() + "[status=FAILURE, cause=[" + ((Throwable) this.S) + "]]";
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return get();
    }
}
