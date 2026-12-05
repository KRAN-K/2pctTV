package defpackage;

import java.util.Locale;
import java.util.Objects;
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
public abstract class z0 extends uv1 implements s42 {
    public static final boolean U;
    public static final fj0 V;
    public static final p16 W;
    public static final Object X;
    public volatile Object R;
    public volatile i0 S;
    public volatile x0 T;

    static {
        boolean z;
        Throwable th;
        p16 o0Var;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        U = z;
        V = new fj0(z0.class);
        Throwable th2 = null;
        try {
            o0Var = new w0();
            th = null;
        } catch (Error | Exception e) {
            th = e;
            try {
                o0Var = new k0(AtomicReferenceFieldUpdater.newUpdater(x0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(x0.class, x0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(z0.class, x0.class, "T"), AtomicReferenceFieldUpdater.newUpdater(z0.class, i0.class, "S"), AtomicReferenceFieldUpdater.newUpdater(z0.class, Object.class, "R"));
            } catch (Error | Exception e2) {
                th2 = e2;
                o0Var = new o0();
            }
        }
        W = o0Var;
        if (th2 != null) {
            fj0 fj0Var = V;
            Logger loggerA = fj0Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            fj0Var.a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        X = new Object();
    }

    public static void e(z0 z0Var, boolean z) {
        i0 i0Var = null;
        while (true) {
            for (x0 x0VarE = W.e(z0Var); x0VarE != null; x0VarE = x0VarE.b) {
                Thread thread = x0VarE.a;
                if (thread != null) {
                    x0VarE.a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                z = false;
            }
            z0Var.c();
            i0 i0Var2 = i0Var;
            i0 i0VarD = W.d(z0Var);
            i0 i0Var3 = i0Var2;
            while (i0VarD != null) {
                i0 i0Var4 = i0VarD.c;
                i0VarD.c = i0Var3;
                i0Var3 = i0VarD;
                i0VarD = i0Var4;
            }
            while (i0Var3 != null) {
                i0Var = i0Var3.c;
                Runnable runnable = i0Var3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof m0) {
                    m0 m0Var = (m0) runnable;
                    z0Var = m0Var.R;
                    if (z0Var.R == m0Var) {
                        if (W.b(z0Var, m0Var, h(m0Var.S))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = i0Var3.b;
                    Objects.requireNonNull(executor);
                    f(runnable, executor);
                }
                i0Var3 = i0Var;
            }
            return;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            V.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object g(Object obj) throws ExecutionException {
        if (obj instanceof d0) {
            Throwable th = ((d0) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof g0) {
            throw new ExecutionException(((g0) obj).a);
        }
        if (obj == X) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object h(s42 s42Var) {
        Object obj;
        Throwable th;
        if (s42Var instanceof q0) {
            Object d0Var = ((z0) s42Var).R;
            if (d0Var instanceof d0) {
                d0 d0Var2 = (d0) d0Var;
                if (d0Var2.a) {
                    d0Var = d0Var2.b != null ? new d0(false, d0Var2.b) : d0.d;
                }
            }
            Objects.requireNonNull(d0Var);
            return d0Var;
        }
        if (s42Var instanceof uv1) {
            z0 z0Var = (z0) ((uv1) s42Var);
            if (z0Var instanceof q0) {
                Object obj2 = z0Var.R;
                th = obj2 instanceof g0 ? ((g0) obj2).a : null;
                if (th != null) {
                    return new g0(th);
                }
            } else {
                z0Var.getClass();
            }
            if (th != null) {
                return new g0(th);
            }
        }
        boolean zIsCancelled = s42Var.isCancelled();
        boolean z = true;
        if ((!U) && zIsCancelled) {
            d0 d0Var3 = d0.d;
            Objects.requireNonNull(d0Var3);
            return d0Var3;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    try {
                        obj = s42Var.get();
                        break;
                    } catch (Error e) {
                        e = e;
                        return new g0(e);
                    }
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th2) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (Error | Exception e2) {
                e = e2;
                return new g0(e);
            } catch (CancellationException e3) {
                if (zIsCancelled) {
                    return new d0(false, e3);
                }
                return new g0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + s42Var, e3));
            } catch (ExecutionException e4) {
                if (!zIsCancelled) {
                    return new g0(e4.getCause());
                }
                return new d0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + s42Var, e4));
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (!zIsCancelled) {
            return obj == null ? X : obj;
        }
        return new d0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + s42Var));
    }

    @Override // defpackage.s42
    public void a(Runnable runnable, Executor executor) {
        i0 i0Var;
        i0 i0Var2 = i0.d;
        l26.e(executor, "Executor was null.");
        if (!isDone() && (i0Var = this.S) != i0Var2) {
            i0 i0Var3 = new i0(runnable, executor);
            do {
                i0Var3.c = i0Var;
                if (W.a(this, i0Var, i0Var3)) {
                    return;
                } else {
                    i0Var = this.S;
                }
            } while (i0Var != i0Var2);
        }
        f(runnable, executor);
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
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        d(sb, obj);
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        d0 d0Var;
        Object obj = this.R;
        if (!(obj == null) && !(obj instanceof m0)) {
            return false;
        }
        if (U) {
            d0Var = new d0(z, new CancellationException("Future.cancel() was called."));
        } else {
            d0Var = z ? d0.c : d0.d;
            Objects.requireNonNull(d0Var);
        }
        z0 z0Var = this;
        boolean z2 = false;
        while (true) {
            if (W.b(z0Var, obj, d0Var)) {
                e(z0Var, z);
                if (obj instanceof m0) {
                    s42 s42Var = ((m0) obj).S;
                    if (s42Var instanceof q0) {
                        z0Var = (z0) s42Var;
                        obj = z0Var.R;
                        if ((obj == null) | (obj instanceof m0)) {
                            z2 = true;
                        }
                    } else {
                        s42Var.cancel(z);
                    }
                }
                return true;
            }
            obj = z0Var.R;
            if (!(obj instanceof m0)) {
                return z2;
            }
        }
    }

    public final void d(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        boolean z;
        long j2;
        x0 x0Var = x0.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.R;
        if ((obj != null) && (!(obj instanceof m0))) {
            return g(obj);
        }
        long j3 = 0;
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            x0 x0Var2 = this.T;
            if (x0Var2 != x0Var) {
                x0 x0Var3 = new x0();
                z = true;
                while (true) {
                    p16 p16Var = W;
                    p16Var.f(x0Var3, x0Var2);
                    if (p16Var.c(this, x0Var2, x0Var3)) {
                        j2 = j3;
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                j(x0Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.R;
                            if ((obj2 != null) && (!(obj2 instanceof m0))) {
                                return g(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        j(x0Var3);
                        break;
                    }
                    long j4 = j3;
                    x0Var2 = this.T;
                    if (x0Var2 != x0Var) {
                        j3 = j4;
                    }
                }
            }
            Object obj3 = this.R;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        z = true;
        j2 = 0;
        while (nanos > j2) {
            Object obj4 = this.R;
            if ((obj4 != null ? z : false) && (!(obj4 instanceof m0))) {
                return g(obj4);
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
        if (nanos + 1000 < j2) {
            String strP = t00.p(string3, " (plus ");
            long j5 = -nanos;
            long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
            long nanos2 = j5 - timeUnit.toNanos(jConvert);
            boolean z2 = (jConvert == j2 || nanos2 > 1000) ? z : false;
            if (jConvert > j2) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public String i() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public boolean isCancelled() {
        return this.R instanceof d0;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        Object obj = this.R;
        return (!(obj instanceof m0)) & (obj != null);
    }

    public final void j(x0 x0Var) {
        x0Var.a = null;
        while (true) {
            x0 x0Var2 = this.T;
            if (x0Var2 == x0.c) {
                return;
            }
            x0 x0Var3 = null;
            while (x0Var2 != null) {
                x0 x0Var4 = x0Var2.b;
                if (x0Var2.a != null) {
                    x0Var3 = x0Var2;
                } else if (x0Var3 != null) {
                    x0Var3.b = x0Var4;
                    if (x0Var3.a == null) {
                    }
                } else if (!W.c(this, x0Var2, x0Var4)) {
                }
                x0Var2 = x0Var4;
            }
            return;
        }
    }

    public boolean k(Throwable th) {
        if (!W.b(this, null, new g0(th))) {
            return false;
        }
        e(this, false);
        return true;
    }

    public final String toString() {
        String strI;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.R;
            if (obj instanceof m0) {
                sb.append(", setFuture=[");
                s42 s42Var = ((m0) obj).S;
                try {
                    if (s42Var == this) {
                        sb.append("this future");
                    } else {
                        sb.append(s42Var);
                    }
                } catch (Exception e) {
                    e = e;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                } catch (StackOverflowError e2) {
                    e = e2;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                }
                sb.append("]");
            } else {
                try {
                    strI = i();
                    if (strI == null || strI.isEmpty()) {
                        strI = null;
                    }
                } catch (Exception | StackOverflowError e3) {
                    strI = "Exception thrown from implementation: " + e3.getClass();
                }
                if (strI != null) {
                    sb.append(", info=[");
                    sb.append(strI);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                b(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void c() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        x0 x0Var = x0.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.R;
            if ((obj2 != null) & (!(obj2 instanceof m0))) {
                return g(obj2);
            }
            x0 x0Var2 = this.T;
            if (x0Var2 != x0Var) {
                x0 x0Var3 = new x0();
                do {
                    p16 p16Var = W;
                    p16Var.f(x0Var3, x0Var2);
                    if (p16Var.c(this, x0Var2, x0Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.R;
                            } else {
                                j(x0Var3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof m0))));
                        return g(obj);
                    }
                    x0Var2 = this.T;
                } while (x0Var2 != x0Var);
            }
            Object obj3 = this.R;
            Objects.requireNonNull(obj3);
            return g(obj3);
        }
        throw new InterruptedException();
    }
}
