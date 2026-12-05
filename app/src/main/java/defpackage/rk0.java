package defpackage;

import androidx.media3.exoplayer.ima.ImaAdsLoader;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rk0 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater Y = AtomicLongFieldUpdater.newUpdater(rk0.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater Z = AtomicLongFieldUpdater.newUpdater(rk0.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater a0 = AtomicIntegerFieldUpdater.newUpdater(rk0.class, "_isTerminated$volatile");
    public static final y11 b0 = new y11("NOT_IN_STACK", 4);
    public final int R;
    public final int S;
    public final long T;
    public final String U;
    public final yh1 V;
    public final yh1 W;
    public final uk3 X;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public rk0(int i, int i2, long j, String str) {
        this.R = i;
        this.S = i2;
        this.T = j;
        this.U = str;
        if (i < 1) {
            throw new IllegalArgumentException(t00.o("Core pool size ", i, " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(t00.k(i2, i, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(t00.o("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.V = new yh1();
        this.W = new yh1();
        this.X = new uk3((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void f(rk0 rk0Var, Runnable runnable, int i) {
        rk0Var.d(runnable, n94.g, (i & 4) == 0);
    }

    public final int a() {
        synchronized (this.X) {
            try {
                if (a0.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = Z;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.R) {
                    return 0;
                }
                if (i >= this.S) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.X.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                pk0 pk0Var = new pk0(this, i3);
                this.X.c(i3, pk0Var);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                pk0Var.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        e94 e94VarA;
        if (a0.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            pk0 pk0Var = threadCurrentThread instanceof pk0 ? (pk0) threadCurrentThread : null;
            if (pk0Var == null || !xv1.a(pk0Var.Y, this)) {
                pk0Var = null;
            }
            synchronized (this.X) {
                i = (int) (Z.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objB = this.X.b(i2);
                    xv1.c(objB);
                    pk0 pk0Var2 = (pk0) objB;
                    if (pk0Var2 != pk0Var) {
                        while (pk0Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(pk0Var2);
                            pk0Var2.join(ImaAdsLoader.Builder.DEFAULT_AD_PRELOAD_TIMEOUT_MS);
                        }
                        n65 n65Var = pk0Var2.R;
                        yh1 yh1Var = this.W;
                        n65Var.getClass();
                        e94 e94Var = (e94) n65.b.getAndSet(n65Var, null);
                        if (e94Var != null) {
                            yh1Var.a(e94Var);
                        }
                        while (true) {
                            e94 e94VarB = n65Var.b();
                            if (e94VarB == null) {
                                break;
                            } else {
                                yh1Var.a(e94VarB);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.W.b();
            this.V.b();
            while (true) {
                if (pk0Var != null) {
                    e94VarA = pk0Var.a(true);
                    if (e94VarA == null) {
                        e94VarA = (e94) this.V.d();
                        if (e94VarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    e94VarA = (e94) this.V.d();
                    if (e94VarA == null && (e94VarA = (e94) this.W.d()) == null) {
                        break;
                    }
                }
                try {
                    e94VarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (pk0Var != null) {
                pk0Var.h(qk0.V);
            }
            Y.set(this, 0L);
            Z.set(this, 0L);
        }
    }

    public final void d(Runnable runnable, z62 z62Var, boolean z) {
        e94 k94Var;
        qk0 qk0Var;
        n94.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof e94) {
            k94Var = (e94) runnable;
            k94Var.R = jNanoTime;
            k94Var.S = z62Var;
        } else {
            k94Var = new k94(runnable, jNanoTime, z62Var);
        }
        boolean z2 = false;
        boolean z3 = k94Var.S.R == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = Z;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        pk0 pk0Var = threadCurrentThread instanceof pk0 ? (pk0) threadCurrentThread : null;
        if (pk0Var == null || !xv1.a(pk0Var.Y, this)) {
            pk0Var = null;
        }
        if (pk0Var != null && (qk0Var = pk0Var.T) != qk0.V && (k94Var.S.R != 0 || qk0Var != qk0.S)) {
            pk0Var.X = true;
            n65 n65Var = pk0Var.R;
            if (z) {
                k94Var = n65Var.a(k94Var);
            } else {
                n65Var.getClass();
                e94 e94Var = (e94) n65.b.getAndSet(n65Var, k94Var);
                k94Var = e94Var == null ? null : n65Var.a(e94Var);
            }
        }
        if (k94Var != null) {
            if (!(k94Var.S.R == 1 ? this.W.a(k94Var) : this.V.a(k94Var))) {
                throw new RejectedExecutionException(sc0.i(new StringBuilder(), this.U, " was terminated"));
            }
        }
        if (z && pk0Var != null) {
            z2 = true;
        }
        if (z3) {
            if (z2 || q() || n(jAddAndGet)) {
                return;
            }
            q();
            return;
        }
        if (z2 || q() || n(atomicLongFieldUpdater.get(this))) {
            return;
        }
        q();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f(this, runnable, 6);
    }

    public final void k(pk0 pk0Var, int i, int i2) {
        while (true) {
            long j = Y.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = pk0Var.c();
                    while (true) {
                        if (objC == b0) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        pk0 pk0Var2 = (pk0) objC;
                        int iB = pk0Var2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = pk0Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                if (Y.compareAndSet(this, j, ((long) i3) | j2)) {
                    return;
                }
            }
        }
    }

    public final boolean n(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.R;
        if (i < i2) {
            int iA = a();
            if (iA == 1 && i2 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean q() {
        y11 y11Var;
        int iB;
        while (true) {
            long j = Y.get(this);
            pk0 pk0Var = (pk0) this.X.b((int) (2097151 & j));
            if (pk0Var == null) {
                pk0Var = null;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objC = pk0Var.c();
                while (true) {
                    y11Var = b0;
                    if (objC == y11Var) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    pk0 pk0Var2 = (pk0) objC;
                    iB = pk0Var2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = pk0Var2.c();
                }
                if (iB >= 0) {
                    if (Y.compareAndSet(this, j, ((long) iB) | j2)) {
                        pk0Var.g(y11Var);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (pk0Var == null) {
                return false;
            }
            if (pk0.Z.compareAndSet(pk0Var, -1, 0)) {
                LockSupport.unpark(pk0Var);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        uk3 uk3Var = this.X;
        int iA = uk3Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            pk0 pk0Var = (pk0) uk3Var.b(i6);
            if (pk0Var != null) {
                n65 n65Var = pk0Var.R;
                n65Var.getClass();
                int i7 = n65.b.get(n65Var) != null ? (n65.c.get(n65Var) - n65.d.get(n65Var)) + 1 : n65.c.get(n65Var) - n65.d.get(n65Var);
                int iOrdinal = pk0Var.T.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iOrdinal == 4) {
                    i5++;
                }
            }
        }
        long j = Z.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.U);
        sb4.append('@');
        sb4.append(sn0.b(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.R;
        sb4.append(i8);
        sb4.append(", max = ");
        sc0.t(sb4, this.S, "}, Worker States {CPU = ", i, ", blocking = ");
        sc0.t(sb4, i2, ", parked = ", i3, ", dormant = ");
        sc0.t(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.V.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.W.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
