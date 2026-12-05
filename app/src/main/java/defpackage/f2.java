package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class f2 implements s42 {
    public static final boolean U = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger V = Logger.getLogger(f2.class.getName());
    public static final y16 W;
    public static final Object X;
    public volatile Object R;
    public volatile b2 S;
    public volatile e2 T;

    static {
        y16 d2Var;
        try {
            d2Var = new c2(AtomicReferenceFieldUpdater.newUpdater(e2.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(e2.class, e2.class, "b"), AtomicReferenceFieldUpdater.newUpdater(f2.class, e2.class, "T"), AtomicReferenceFieldUpdater.newUpdater(f2.class, b2.class, "S"), AtomicReferenceFieldUpdater.newUpdater(f2.class, Object.class, "R"));
            th = null;
        } catch (Throwable th) {
            th = th;
            d2Var = new d2();
        }
        W = d2Var;
        if (th != null) {
            V.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        X = new Object();
    }

    public static void c(f2 f2Var) {
        e2 e2Var;
        b2 b2Var;
        b2 b2Var2;
        b2 b2Var3;
        do {
            e2Var = f2Var.T;
        } while (!W.c(f2Var, e2Var, e2.c));
        while (true) {
            b2Var = null;
            if (e2Var == null) {
                break;
            }
            Thread thread = e2Var.a;
            if (thread != null) {
                e2Var.a = null;
                LockSupport.unpark(thread);
            }
            e2Var = e2Var.b;
        }
        do {
            b2Var2 = f2Var.S;
        } while (!W.a(f2Var, b2Var2, b2.d));
        while (true) {
            b2Var3 = b2Var;
            b2Var = b2Var2;
            if (b2Var == null) {
                break;
            }
            b2Var2 = b2Var.c;
            b2Var.c = b2Var3;
        }
        while (b2Var3 != null) {
            b2 b2Var4 = b2Var3.c;
            d(b2Var3.a, b2Var3.b);
            b2Var3 = b2Var4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            V.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof z1) {
            Throwable th = ((z1) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof a2) {
            throw new ExecutionException(((a2) obj).a);
        }
        if (obj == X) {
            return null;
        }
        return obj;
    }

    public static Object f(f2 f2Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = f2Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // defpackage.s42
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        b2 b2Var = this.S;
        b2 b2Var2 = b2.d;
        if (b2Var != b2Var2) {
            b2 b2Var3 = new b2(runnable, executor);
            do {
                b2Var3.c = b2Var;
                if (W.a(this, b2Var, b2Var3)) {
                    return;
                } else {
                    b2Var = this.S;
                }
            } while (b2Var != b2Var2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object objF = f(this);
            sb.append("SUCCESS, result=[");
            sb.append(objF == this ? "this future" : String.valueOf(objF));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        z1 z1Var;
        Object obj = this.R;
        if (obj != null) {
            return false;
        }
        if (U) {
            z1Var = new z1(z, new CancellationException("Future.cancel() was called."));
        } else {
            z1Var = z ? z1.b : z1.c;
        }
        if (!W.b(this, obj, z1Var)) {
            return false;
        }
        c(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        e2 e2Var = e2.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.R;
        if (obj != null) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            e2 e2Var2 = this.T;
            if (e2Var2 != e2Var) {
                e2 e2Var3 = new e2();
                while (true) {
                    y16 y16Var = W;
                    y16Var.e(e2Var3, e2Var2);
                    if (y16Var.c(this, e2Var2, e2Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(e2Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.R;
                            if (obj2 != null) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(e2Var3);
                        break;
                    }
                    e2Var2 = this.T;
                    if (e2Var2 == e2Var) {
                    }
                }
            }
            return e(this.R);
        }
        while (nanos > 0) {
            Object obj3 = this.R;
            if (obj3 != null) {
                return e(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        StringBuilder sbR = t00.r("Waited ", j, " ");
        sbR.append(timeUnit.toString().toLowerCase(locale));
        String string3 = sbR.toString();
        if (nanos + 1000 < 0) {
            String strP = t00.p(string3, " (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strP2 = strP + jConvert + " " + lowerCase;
                if (z) {
                    strP2 = t00.p(strP2, ",");
                }
                strP = t00.p(strP2, " ");
            }
            if (z) {
                strP = strP + nanos2 + " nanoseconds ";
            }
            string3 = t00.p(strP, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(t00.p(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(sc0.f(string3, " for ", string));
    }

    public final void h(e2 e2Var) {
        e2Var.a = null;
        while (true) {
            e2 e2Var2 = this.T;
            if (e2Var2 == e2.c) {
                return;
            }
            e2 e2Var3 = null;
            while (e2Var2 != null) {
                e2 e2Var4 = e2Var2.b;
                if (e2Var2.a != null) {
                    e2Var3 = e2Var2;
                } else if (e2Var3 != null) {
                    e2Var3.b = e2Var4;
                    if (e2Var3.a == null) {
                    }
                } else if (!W.c(this, e2Var2, e2Var4)) {
                }
                e2Var2 = e2Var4;
            }
            return;
        }
    }

    public boolean i(Throwable th) {
        th.getClass();
        if (!W.b(this, null, new a2(th))) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.R instanceof z1;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.R != null;
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.R instanceof z1) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                strG = g();
            } catch (RuntimeException e) {
                strG = "Exception thrown from implementation: " + e.getClass();
            }
            if (strG != null && !strG.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strG);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        e2 e2Var = e2.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.R;
            if (obj2 != null) {
                return e(obj2);
            }
            e2 e2Var2 = this.T;
            if (e2Var2 != e2Var) {
                e2 e2Var3 = new e2();
                do {
                    y16 y16Var = W;
                    y16Var.e(e2Var3, e2Var2);
                    if (y16Var.c(this, e2Var2, e2Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.R;
                            } else {
                                h(e2Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    e2Var2 = this.T;
                } while (e2Var2 != e2Var);
            }
            return e(this.R);
        }
        throw new InterruptedException();
    }
}
