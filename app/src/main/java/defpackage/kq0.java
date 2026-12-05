package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kq0 extends l51 implements Runnable {
    private static volatile Thread _thread;
    public static final kq0 a0;
    public static final long b0;
    private static volatile int debugStatus;

    static {
        Long l;
        kq0 kq0Var = new kq0();
        a0 = kq0Var;
        kq0Var.a0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        b0 = timeUnit.toNanos(l.longValue());
    }

    @Override // defpackage.l51, defpackage.et0
    public final ow0 E(long j, ub4 ub4Var, kk0 kk0Var) {
        long j2 = 0;
        if (j > 0) {
            j2 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j2 >= 4611686018427387903L) {
            return wq2.R;
        }
        long jNanoTime = System.nanoTime();
        i51 i51Var = new i51(j2 + jNanoTime, ub4Var);
        h0(jNanoTime, i51Var);
        return i51Var;
    }

    @Override // defpackage.m51
    public final Thread Z() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(kq0.class.getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // defpackage.m51
    public final void d0(long j, j51 j51Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // defpackage.l51
    public final void e0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.e0(runnable);
    }

    public final synchronized void i0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            l51.X.set(this, null);
            l51.Y.set(this, null);
            notifyAll();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        xa4.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    _thread = null;
                    i0();
                    if (g0()) {
                        return;
                    }
                    Z();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jB0 = b0();
                    if (jB0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = b0 + jNanoTime;
                        }
                        long j2 = j - jNanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            i0();
                            if (g0()) {
                                return;
                            }
                            Z();
                            return;
                        }
                        if (jB0 > j2) {
                            jB0 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jB0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            i0();
                            if (g0()) {
                                return;
                            }
                            Z();
                            return;
                        }
                        LockSupport.parkNanos(this, jB0);
                    }
                }
            }
        } catch (Throwable th) {
            _thread = null;
            i0();
            if (!g0()) {
                Z();
            }
            throw th;
        }
    }

    @Override // defpackage.l51, defpackage.m51
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
