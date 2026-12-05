package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class jy5 extends qj5 implements Future {
    public static final boolean b0;
    public static final Logger c0;
    public static final pj5 d0;
    public static final Object e0;
    public volatile Object Y;
    public volatile cy5 Z;
    public volatile hy5 a0;

    static {
        boolean z;
        pj5 ey5Var;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        b0 = z;
        c0 = Logger.getLogger(jy5.class.getName());
        try {
            ey5Var = new gy5();
            th = null;
            th2 = null;
        } catch (Error | RuntimeException e) {
            try {
                th = null;
                th2 = e;
                ey5Var = new dy5(AtomicReferenceFieldUpdater.newUpdater(hy5.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(hy5.class, hy5.class, "b"), AtomicReferenceFieldUpdater.newUpdater(jy5.class, hy5.class, "a0"), AtomicReferenceFieldUpdater.newUpdater(jy5.class, cy5.class, "Z"), AtomicReferenceFieldUpdater.newUpdater(jy5.class, Object.class, "Y"));
            } catch (Error | RuntimeException e2) {
                ey5Var = new ey5();
                th = e2;
                th2 = e;
            }
        }
        d0 = ey5Var;
        if (th != null) {
            Logger logger = c0;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        e0 = new Object();
    }

    public static Object e(jy5 jy5Var) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = jy5Var.get();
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

    public static void g(jy5 jy5Var) {
        for (hy5 hy5VarP = d0.p(jy5Var); hy5VarP != null; hy5VarP = hy5VarP.b) {
            Thread thread = hy5VarP.a;
            if (thread != null) {
                hy5VarP.a = null;
                LockSupport.unpark(thread);
            }
        }
        cy5 cy5VarO = d0.o(jy5Var);
        cy5 cy5Var = null;
        while (cy5VarO != null) {
            cy5 cy5Var2 = cy5VarO.a;
            cy5VarO.a = cy5Var;
            cy5Var = cy5VarO;
            cy5VarO = cy5Var2;
        }
        if (cy5Var != null) {
            throw null;
        }
    }

    public static final Object i(Object obj) throws ExecutionException {
        if (obj instanceof ay5) {
            Throwable th = ((ay5) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof by5) {
            throw new ExecutionException((Throwable) null);
        }
        if (obj == e0) {
            return null;
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        ay5 ay5Var;
        Object obj = this.Y;
        if (obj != null) {
            return false;
        }
        if (b0) {
            ay5Var = new ay5(z, new CancellationException("Future.cancel() was called."));
        } else {
            ay5Var = z ? ay5.b : ay5.c;
            ay5Var.getClass();
        }
        if (!d0.s(this, obj, ay5Var)) {
            return false;
        }
        g(this);
        return true;
    }

    public final void f(StringBuilder sb) {
        try {
            Object objE = e(this);
            sb.append("SUCCESS, result=[");
            if (objE == null) {
                sb.append("null");
            } else if (objE == this) {
                sb.append("this future");
            } else {
                sb.append(objE.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(objE)));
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
    public final Object get() throws InterruptedException {
        Object obj;
        hy5 hy5Var = hy5.c;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.Y;
        if (obj2 != null) {
            return i(obj2);
        }
        hy5 hy5Var2 = this.a0;
        if (hy5Var2 != hy5Var) {
            hy5 hy5Var3 = new hy5();
            do {
                pj5 pj5Var = d0;
                pj5Var.q(hy5Var3, hy5Var2);
                if (pj5Var.t(this, hy5Var2, hy5Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            h(hy5Var3);
                            throw new InterruptedException();
                        }
                        obj = this.Y;
                    } while (obj == null);
                    return i(obj);
                }
                hy5Var2 = this.a0;
            } while (hy5Var2 != hy5Var);
        }
        Object obj3 = this.Y;
        obj3.getClass();
        return i(obj3);
    }

    public final void h(hy5 hy5Var) {
        hy5Var.a = null;
        while (true) {
            hy5 hy5Var2 = this.a0;
            if (hy5Var2 != hy5.c) {
                hy5 hy5Var3 = null;
                while (hy5Var2 != null) {
                    hy5 hy5Var4 = hy5Var2.b;
                    if (hy5Var2.a != null) {
                        hy5Var3 = hy5Var2;
                    } else if (hy5Var3 != null) {
                        hy5Var3.b = hy5Var4;
                        if (hy5Var3.a == null) {
                        }
                    } else if (!d0.t(this, hy5Var2, hy5Var4)) {
                    }
                    hy5Var2 = hy5Var4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.Y instanceof ay5;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.Y != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String strConcat;
        String str;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (this.Y instanceof ay5) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            f(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            try {
                strConcat = null;
                if (this instanceof ScheduledFuture) {
                    str = "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
                } else {
                    str = null;
                }
                int i = iw5.a;
                if (str != null && !str.isEmpty()) {
                    strConcat = str;
                }
            } catch (RuntimeException e) {
                e = e;
                Class<?> cls = e.getClass();
                cls.toString();
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(cls));
            } catch (StackOverflowError e2) {
                e = e2;
                Class<?> cls2 = e.getClass();
                cls2.toString();
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(cls2));
            }
            if (strConcat != null) {
                sb.append(", info=[");
                sb.append(strConcat);
                sb.append("]");
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                f(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long j2;
        hy5 hy5Var = hy5.c;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.Y;
            if (obj != null) {
                return i(obj);
            }
            long j3 = 0;
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                hy5 hy5Var2 = this.a0;
                if (hy5Var2 != hy5Var) {
                    hy5 hy5Var3 = new hy5();
                    while (true) {
                        pj5 pj5Var = d0;
                        pj5Var.q(hy5Var3, hy5Var2);
                        if (pj5Var.t(this, hy5Var2, hy5Var3)) {
                            j2 = j3;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.Y;
                                    if (obj2 != null) {
                                        return i(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    h(hy5Var3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            h(hy5Var3);
                            break;
                        }
                        long j4 = j3;
                        hy5Var2 = this.a0;
                        if (hy5Var2 != hy5Var) {
                            j3 = j4;
                        }
                    }
                }
                Object obj3 = this.Y;
                obj3.getClass();
                return i(obj3);
            }
            j2 = 0;
            while (nanos > j2) {
                Object obj4 = this.Y;
                if (obj4 != null) {
                    return i(obj4);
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
            StringBuilder sbR = t00.r("Waited ", j, " ");
            sbR.append(timeUnit.toString().toLowerCase(locale));
            String string3 = sbR.toString();
            if (nanos + 1000 < j2) {
                String strConcat = string3.concat(" (plus ");
                long j5 = -nanos;
                long jConvert = timeUnit.convert(j5, TimeUnit.NANOSECONDS);
                long nanos2 = j5 - timeUnit.toNanos(jConvert);
                boolean z = true;
                if (jConvert != j2 && nanos2 <= 1000) {
                    z = false;
                }
                if (jConvert > j2) {
                    String strConcat2 = strConcat + jConvert + " " + lowerCase;
                    if (z) {
                        strConcat2 = strConcat2.concat(",");
                    }
                    strConcat = strConcat2.concat(" ");
                }
                if (z) {
                    strConcat = strConcat + nanos2 + " nanoseconds ";
                }
                string3 = strConcat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(sc0.f(string3, " for ", string));
        }
        throw new InterruptedException();
    }
}
