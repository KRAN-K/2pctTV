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
public abstract class a1 implements s42 {
    public static final boolean U = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger V = Logger.getLogger(a1.class.getName());
    public static final u16 W;
    public static final Object X;
    public volatile Object R;
    public volatile j0 S;
    public volatile y0 T;

    static {
        u16 p0Var;
        try {
            p0Var = new l0(AtomicReferenceFieldUpdater.newUpdater(y0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(y0.class, y0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a1.class, y0.class, "T"), AtomicReferenceFieldUpdater.newUpdater(a1.class, j0.class, "S"), AtomicReferenceFieldUpdater.newUpdater(a1.class, Object.class, "R"));
            th = null;
        } catch (Throwable th) {
            th = th;
            p0Var = new p0();
        }
        W = p0Var;
        if (th != null) {
            V.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        X = new Object();
    }

    public static void c(a1 a1Var) {
        j0 j0Var;
        j0 j0Var2;
        j0 j0Var3 = null;
        while (true) {
            y0 y0Var = a1Var.T;
            if (W.c(a1Var, y0Var, y0.c)) {
                while (y0Var != null) {
                    Thread thread = y0Var.a;
                    if (thread != null) {
                        y0Var.a = null;
                        LockSupport.unpark(thread);
                    }
                    y0Var = y0Var.b;
                }
                do {
                    j0Var = a1Var.S;
                } while (!W.a(a1Var, j0Var, j0.d));
                while (true) {
                    j0Var2 = j0Var3;
                    j0Var3 = j0Var;
                    if (j0Var3 == null) {
                        break;
                    }
                    j0Var = j0Var3.c;
                    j0Var3.c = j0Var2;
                }
                while (j0Var2 != null) {
                    j0Var3 = j0Var2.c;
                    Runnable runnable = j0Var2.a;
                    if (runnable instanceof n0) {
                        n0 n0Var = (n0) runnable;
                        a1Var = n0Var.R;
                        if (a1Var.R == n0Var) {
                            if (W.b(a1Var, n0Var, f(n0Var.S))) {
                            }
                        } else {
                            continue;
                        }
                    } else {
                        d(runnable, j0Var2.b);
                    }
                    j0Var2 = j0Var3;
                }
                return;
            }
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
        if (obj instanceof e0) {
            Throwable th = ((e0) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof h0) {
            throw new ExecutionException(((h0) obj).a);
        }
        if (obj == X) {
            return null;
        }
        return obj;
    }

    public static Object f(s42 s42Var) {
        Object obj;
        if (s42Var instanceof a1) {
            Object obj2 = ((a1) s42Var).R;
            if (!(obj2 instanceof e0)) {
                return obj2;
            }
            e0 e0Var = (e0) obj2;
            if (e0Var.a) {
                return e0Var.b != null ? new e0(false, e0Var.b) : e0.d;
            }
            return obj2;
        }
        boolean zIsCancelled = s42Var.isCancelled();
        boolean z = true;
        if ((!U) && zIsCancelled) {
            return e0.d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    obj = s42Var.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e) {
                if (zIsCancelled) {
                    return new e0(false, e);
                }
                return new h0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + s42Var, e));
            } catch (ExecutionException e2) {
                return new h0(e2.getCause());
            } catch (Throwable th2) {
                return new h0(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj == null ? X : obj;
    }

    @Override // defpackage.s42
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        j0 j0Var = this.S;
        j0 j0Var2 = j0.d;
        if (j0Var != j0Var2) {
            j0 j0Var3 = new j0(runnable, executor);
            do {
                j0Var3.c = j0Var;
                if (W.a(this, j0Var, j0Var3)) {
                    return;
                } else {
                    j0Var = this.S;
                }
            } while (j0Var != j0Var2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        e0 e0Var;
        Object obj = this.R;
        if (!(obj == null) && !(obj instanceof n0)) {
            return false;
        }
        if (U) {
            e0Var = new e0(z, new CancellationException("Future.cancel() was called."));
        } else {
            e0Var = z ? e0.c : e0.d;
        }
        a1 a1Var = this;
        boolean z2 = false;
        while (true) {
            if (W.b(a1Var, obj, e0Var)) {
                c(a1Var);
                if (!(obj instanceof n0)) {
                    break;
                }
                s42 s42Var = ((n0) obj).S;
                if (!(s42Var instanceof a1)) {
                    s42Var.cancel(z);
                    break;
                }
                a1Var = (a1) s42Var;
                obj = a1Var.R;
                if (!(obj == null) && !(obj instanceof n0)) {
                    break;
                }
                z2 = true;
            } else {
                obj = a1Var.R;
                if (!(obj instanceof n0)) {
                    return z2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String g() {
        Object obj = this.R;
        if (obj instanceof n0) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            s42 s42Var = ((n0) obj).S;
            return sc0.i(sb, s42Var == this ? "this future" : String.valueOf(s42Var), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        y0 y0Var = y0.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.R;
        if ((obj != null) && (!(obj instanceof n0))) {
            return e(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            y0 y0Var2 = this.T;
            if (y0Var2 != y0Var) {
                y0 y0Var3 = new y0();
                z = true;
                while (true) {
                    u16 u16Var = W;
                    u16Var.e(y0Var3, y0Var2);
                    if (u16Var.c(this, y0Var2, y0Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                h(y0Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.R;
                            if ((obj2 != null) && (!(obj2 instanceof n0))) {
                                return e(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        h(y0Var3);
                        break;
                    }
                    y0Var2 = this.T;
                    if (y0Var2 == y0Var) {
                    }
                }
            }
            return e(this.R);
        }
        z = true;
        while (nanos > 0) {
            Object obj3 = this.R;
            if ((obj3 != null ? z : false) && (!(obj3 instanceof n0))) {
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
            boolean z2 = (jConvert == 0 || nanos2 > 1000) ? z : false;
            if (jConvert > 0) {
                String strP2 = strP + jConvert + " " + lowerCase;
                if (z2) {
                    strP2 = t00.p(strP2, ",");
                }
                strP = t00.p(strP2, " ");
            }
            if (z2) {
                strP = strP + nanos2 + " nanoseconds ";
            }
            string3 = t00.p(strP, "delay)");
        }
        if (isDone()) {
            throw new TimeoutException(t00.p(string3, " but future completed as timeout expired"));
        }
        throw new TimeoutException(sc0.f(string3, " for ", string));
    }

    public final void h(y0 y0Var) {
        y0Var.a = null;
        while (true) {
            y0 y0Var2 = this.T;
            if (y0Var2 == y0.c) {
                return;
            }
            y0 y0Var3 = null;
            while (y0Var2 != null) {
                y0 y0Var4 = y0Var2.b;
                if (y0Var2.a != null) {
                    y0Var3 = y0Var2;
                } else if (y0Var3 != null) {
                    y0Var3.b = y0Var4;
                    if (y0Var3.a == null) {
                    }
                } else if (!W.c(this, y0Var2, y0Var4)) {
                }
                y0Var2 = y0Var4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.R instanceof e0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.R;
        return (!(obj instanceof n0)) & (obj != null);
    }

    public final String toString() {
        String strG;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.R instanceof e0) {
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
        y0 y0Var = y0.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.R;
            if ((obj2 != null) & (!(obj2 instanceof n0))) {
                return e(obj2);
            }
            y0 y0Var2 = this.T;
            if (y0Var2 != y0Var) {
                y0 y0Var3 = new y0();
                do {
                    u16 u16Var = W;
                    u16Var.e(y0Var3, y0Var2);
                    if (u16Var.c(this, y0Var2, y0Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.R;
                            } else {
                                h(y0Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof n0))));
                        return e(obj);
                    }
                    y0Var2 = this.T;
                } while (y0Var2 != y0Var);
            }
            return e(this.R);
        }
        throw new InterruptedException();
    }
}
