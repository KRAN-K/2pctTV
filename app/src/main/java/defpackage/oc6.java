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
public abstract class oc6 extends nk5 implements s42 {
    public static final boolean V;
    public static final Logger W;
    public static final jk5 X;
    public static final Object Y;
    public volatile Object S;
    public volatile gc6 T;
    public volatile lc6 U;

    static {
        boolean z;
        jk5 ic6Var;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        V = z;
        W = Logger.getLogger(oc6.class.getName());
        try {
            ic6Var = new kc6();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e) {
            try {
                th = null;
                th2 = e;
                ic6Var = new hc6(AtomicReferenceFieldUpdater.newUpdater(lc6.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(lc6.class, lc6.class, "b"), AtomicReferenceFieldUpdater.newUpdater(oc6.class, lc6.class, "U"), AtomicReferenceFieldUpdater.newUpdater(oc6.class, gc6.class, "T"), AtomicReferenceFieldUpdater.newUpdater(oc6.class, Object.class, "S"));
            } catch (Error | RuntimeException e2) {
                ic6Var = new ic6();
                th = e2;
                th2 = e;
            }
        }
        X = ic6Var;
        if (th != null) {
            Logger logger = W;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        Y = new Object();
    }

    public static Object g(oc6 oc6Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = oc6Var.get();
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

    public static void i(oc6 oc6Var) {
        for (lc6 lc6VarF = X.f(oc6Var); lc6VarF != null; lc6VarF = lc6VarF.b) {
            Thread thread = lc6VarF.a;
            if (thread != null) {
                lc6VarF.a = null;
                LockSupport.unpark(thread);
            }
        }
        oc6Var.f();
        gc6 gc6VarE = X.e(oc6Var);
        gc6 gc6Var = null;
        while (gc6VarE != null) {
            gc6 gc6Var2 = gc6VarE.c;
            gc6VarE.c = gc6Var;
            gc6Var = gc6VarE;
            gc6VarE = gc6Var2;
        }
        while (gc6Var != null) {
            Runnable runnable = gc6Var.a;
            gc6 gc6Var3 = gc6Var.c;
            runnable.getClass();
            Executor executor = gc6Var.b;
            executor.getClass();
            j(runnable, executor);
            gc6Var = gc6Var3;
        }
    }

    public static void j(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            W.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", sc0.g("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    public static final Object l(Object obj) throws ExecutionException {
        if (obj instanceof ec6) {
            Throwable th = ((ec6) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof fc6) {
            throw new ExecutionException(((fc6) obj).a);
        }
        if (obj == Y) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.s42
    public final void a(Runnable runnable, Executor executor) {
        gc6 gc6Var;
        gc6 gc6Var2 = gc6.d;
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        if (!isDone() && (gc6Var = this.T) != gc6Var2) {
            gc6 gc6Var3 = new gc6(runnable, executor);
            do {
                gc6Var3.c = gc6Var;
                if (X.i(this, gc6Var, gc6Var3)) {
                    return;
                } else {
                    gc6Var = this.T;
                }
            } while (gc6Var != gc6Var2);
        }
        j(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ec6 ec6Var;
        Object obj = this.S;
        if (obj != null) {
            return false;
        }
        if (V) {
            ec6Var = new ec6(z, new CancellationException("Future.cancel() was called."));
        } else {
            ec6Var = z ? ec6.c : ec6.d;
            ec6Var.getClass();
        }
        if (!X.j(this, obj, ec6Var)) {
            return false;
        }
        i(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String e() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        lc6 lc6Var = lc6.c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.S;
        if (obj2 != null) {
            return l(obj2);
        }
        lc6 lc6Var2 = this.U;
        if (lc6Var2 != lc6Var) {
            lc6 lc6Var3 = new lc6();
            do {
                jk5 jk5Var = X;
                jk5Var.g(lc6Var3, lc6Var2);
                if (jk5Var.k(this, lc6Var2, lc6Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            k(lc6Var3);
                            throw new InterruptedException();
                        }
                        obj = this.S;
                    } while (obj == null);
                    return l(obj);
                }
                lc6Var2 = this.U;
            } while (lc6Var2 != lc6Var);
        }
        Object obj3 = this.S;
        obj3.getClass();
        return l(obj3);
    }

    public final void h(StringBuilder sb) {
        try {
            Object objG = g(this);
            sb.append("SUCCESS, result=[");
            if (objG == null) {
                sb.append("null");
            } else if (objG == this) {
                sb.append("this future");
            } else {
                sb.append(objG.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objG)));
            }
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
    public final boolean isCancelled() {
        return this.S instanceof ec6;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.S != null;
    }

    public final void k(lc6 lc6Var) {
        lc6Var.a = null;
        while (true) {
            lc6 lc6Var2 = this.U;
            if (lc6Var2 != lc6.c) {
                lc6 lc6Var3 = null;
                while (lc6Var2 != null) {
                    lc6 lc6Var4 = lc6Var2.b;
                    if (lc6Var2.a != null) {
                        lc6Var3 = lc6Var2;
                    } else if (lc6Var3 != null) {
                        lc6Var3.b = lc6Var4;
                        if (lc6Var3.a == null) {
                        }
                    } else if (!X.k(this, lc6Var2, lc6Var4)) {
                    }
                    lc6Var2 = lc6Var4;
                }
                return;
            }
            return;
        }
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.S instanceof ec6) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            h(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                strConcat = e();
                int i = kp5.a;
                if (strConcat == null || strConcat.isEmpty()) {
                    strConcat = null;
                }
            } catch (RuntimeException | StackOverflowError e) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e.getClass()));
            }
            if (strConcat != null) {
                sb.append(", info=[");
                sb.append(strConcat);
                sb.append("]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                h(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        lc6 lc6Var = lc6.c;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.S;
            if (obj != null) {
                return l(obj);
            }
            long j3 = 0;
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                lc6 lc6Var2 = this.U;
                if (lc6Var2 != lc6Var) {
                    lc6 lc6Var3 = new lc6();
                    while (true) {
                        jk5 jk5Var = X;
                        jk5Var.g(lc6Var3, lc6Var2);
                        if (jk5Var.k(this, lc6Var2, lc6Var3)) {
                            j2 = j3;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.S;
                                    if (obj2 != null) {
                                        return l(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    k(lc6Var3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            k(lc6Var3);
                            break;
                        }
                        long j4 = j3;
                        lc6Var2 = this.U;
                        if (lc6Var2 != lc6Var) {
                            j3 = j4;
                        }
                    }
                }
                Object obj3 = this.S;
                obj3.getClass();
                return l(obj3);
            }
            j2 = 0;
            while (nanos > j2) {
                Object obj4 = this.S;
                if (obj4 != null) {
                    return l(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j2) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j5 = -nanos;
                long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
                long nanos2 = j5 - timeUnit.toNanos(jConvert);
                boolean z = true;
                if (jConvert != j2 && nanos2 <= 1000) {
                    z = false;
                }
                if (jConvert > j2) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(sc0.f(strConcat, " for ", string));
        }
        throw new InterruptedException();
    }

    public void f() {
    }
}
