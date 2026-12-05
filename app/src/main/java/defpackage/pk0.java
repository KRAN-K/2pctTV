package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pk0 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater Z = AtomicIntegerFieldUpdater.newUpdater(pk0.class, "workerCtl$volatile");
    public final n65 R;
    public final yh3 S;
    public qk0 T;
    public long U;
    public long V;
    public int W;
    public boolean X;
    public final /* synthetic */ rk0 Y;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public pk0(rk0 rk0Var, int i) {
        this.Y = rk0Var;
        setDaemon(true);
        setContextClassLoader(rk0.class.getClassLoader());
        this.R = new n65();
        this.S = new yh3();
        this.T = qk0.U;
        this.nextParkedWorker = rk0.b0;
        int iNanoTime = (int) System.nanoTime();
        this.W = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final e94 a(boolean z) {
        e94 e94VarE;
        e94 e94VarE2;
        long j;
        qk0 qk0Var = this.T;
        qk0 qk0Var2 = qk0.R;
        rk0 rk0Var = this.Y;
        e94 e94Var = null;
        n65 n65Var = this.R;
        if (qk0Var != qk0Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = rk0.Z;
            do {
                j = atomicLongFieldUpdater.get(rk0Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    n65Var.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n65.b;
                        e94 e94Var2 = (e94) atomicReferenceFieldUpdater.get(n65Var);
                        if (e94Var2 == null || e94Var2.S.R != 1) {
                            int i = n65.d.get(n65Var);
                            int i2 = n65.c.get(n65Var);
                            while (i != i2 && n65.e.get(n65Var) != 0) {
                                i2--;
                                e94 e94VarC = n65Var.c(i2, true);
                                if (e94VarC != null) {
                                    e94Var = e94VarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(n65Var, e94Var2, null)) {
                                e94Var = e94Var2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(n65Var) == e94Var2);
                    }
                    if (e94Var != null) {
                        return e94Var;
                    }
                    e94 e94Var3 = (e94) rk0Var.W.d();
                    return e94Var3 == null ? i(1) : e94Var3;
                }
            } while (!rk0.Z.compareAndSet(rk0Var, j, j - 4398046511104L));
            this.T = qk0.R;
        }
        if (z) {
            boolean z2 = d(rk0Var.R * 2) == 0;
            if (z2 && (e94VarE2 = e()) != null) {
                return e94VarE2;
            }
            n65Var.getClass();
            e94 e94VarB = (e94) n65.b.getAndSet(n65Var, null);
            if (e94VarB == null) {
                e94VarB = n65Var.b();
            }
            if (e94VarB != null) {
                return e94VarB;
            }
            if (!z2 && (e94VarE = e()) != null) {
                return e94VarE;
            }
        } else {
            e94 e94VarE3 = e();
            if (e94VarE3 != null) {
                return e94VarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.W;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.W = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
    }

    public final e94 e() {
        int iD = d(2);
        rk0 rk0Var = this.Y;
        if (iD == 0) {
            e94 e94Var = (e94) rk0Var.V.d();
            return e94Var != null ? e94Var : (e94) rk0Var.W.d();
        }
        e94 e94Var2 = (e94) rk0Var.W.d();
        return e94Var2 != null ? e94Var2 : (e94) rk0Var.V.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.Y.U);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(qk0 qk0Var) {
        qk0 qk0Var2 = this.T;
        boolean z = qk0Var2 == qk0.R;
        if (z) {
            rk0.Z.addAndGet(this.Y, 4398046511104L);
        }
        if (qk0Var2 != qk0Var) {
            this.T = qk0Var;
        }
        return z;
    }

    public final e94 i(int i) {
        long j;
        e94 e94VarC;
        long j2;
        long j3;
        e94 e94Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = rk0.Z;
        rk0 rk0Var = this.Y;
        int i2 = (int) (atomicLongFieldUpdater.get(rk0Var) & 2097151);
        e94 e94Var2 = null;
        if (i2 < 2) {
            return null;
        }
        int iD = d(i2);
        int i3 = 0;
        long jMin = Long.MAX_VALUE;
        while (i3 < i2) {
            iD++;
            if (iD > i2) {
                iD = 1;
            }
            pk0 pk0Var = (pk0) rk0Var.X.b(iD);
            if (pk0Var != null && pk0Var != this) {
                n65 n65Var = pk0Var.R;
                if (i != 3) {
                    n65Var.getClass();
                    int i4 = n65.d.get(n65Var);
                    int i5 = n65.c.get(n65Var);
                    boolean z = i == 1;
                    while (true) {
                        if (i4 != i5) {
                            j = 0;
                            if (!z || n65.e.get(n65Var) != 0) {
                                int i6 = i4 + 1;
                                e94VarC = n65Var.c(i4, z);
                                if (e94VarC != null) {
                                    break;
                                }
                                i4 = i6;
                            }
                        } else {
                            j = 0;
                        }
                        e94VarC = e94Var2;
                        break;
                    }
                } else {
                    e94VarC = n65Var.b();
                    j = 0;
                }
                yh3 yh3Var = this.S;
                if (e94VarC == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n65.b;
                        e94 e94Var3 = (e94) atomicReferenceFieldUpdater.get(n65Var);
                        if (e94Var3 == null) {
                            j2 = -1;
                        } else {
                            j2 = -1;
                            if (((e94Var3.S.R == 1 ? 1 : 2) & i) != 0) {
                                n94.f.getClass();
                                n65 n65Var2 = n65Var;
                                long jNanoTime = System.nanoTime() - e94Var3.R;
                                long j4 = n94.b;
                                if (jNanoTime < j4) {
                                    j3 = j4 - jNanoTime;
                                    e94Var = null;
                                    break;
                                }
                                do {
                                    e94Var = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(n65Var2, e94Var3, null)) {
                                        yh3Var.R = e94Var3;
                                        j3 = -1;
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(n65Var2) == e94Var3);
                                n65Var = n65Var2;
                                e94Var2 = null;
                            }
                        }
                        j3 = -2;
                        e94Var = e94Var2;
                        break;
                    }
                } else {
                    yh3Var.R = e94VarC;
                    e94Var = e94Var2;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    e94 e94Var4 = (e94) yh3Var.R;
                    yh3Var.R = e94Var;
                    return e94Var4;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i3++;
            e94Var2 = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.V = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (rk0.a0.get(this.Y) == 0) {
                    qk0 qk0Var = this.T;
                    qk0 qk0Var2 = qk0.V;
                    if (qk0Var == qk0Var2) {
                        break loop0;
                    }
                    e94 e94VarA = a(this.X);
                    if (e94VarA != null) {
                        this.V = 0L;
                        rk0 rk0Var = this.Y;
                        int i = e94VarA.S.R;
                        this.U = 0L;
                        if (this.T == qk0.T) {
                            this.T = qk0.S;
                        }
                        if (i != 0 && h(qk0.S) && !rk0Var.q() && !rk0Var.n(rk0.Z.get(rk0Var))) {
                            rk0Var.q();
                        }
                        try {
                            e94VarA.run();
                        } catch (Throwable th) {
                            Thread threadCurrentThread = Thread.currentThread();
                            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                        }
                        if (i != 0) {
                            rk0.Z.addAndGet(rk0Var, -2097152L);
                            if (this.T == qk0Var2) {
                                break;
                            }
                            this.T = qk0.U;
                            break;
                        }
                        break;
                    }
                    this.X = false;
                    if (this.V == 0) {
                        Object obj = this.nextParkedWorker;
                        y11 y11Var = rk0.b0;
                        if (obj != y11Var) {
                            Z.set(this, -1);
                            while (this.nextParkedWorker != rk0.b0) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = Z;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                rk0 rk0Var2 = this.Y;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = rk0.a0;
                                if (atomicIntegerFieldUpdater2.get(rk0Var2) != 0) {
                                    break;
                                }
                                qk0 qk0Var3 = this.T;
                                qk0 qk0Var4 = qk0.V;
                                if (qk0Var3 == qk0Var4) {
                                    break;
                                }
                                h(qk0.T);
                                Thread.interrupted();
                                if (this.U == 0) {
                                    j = 2097151;
                                    this.U = System.nanoTime() + this.Y.T;
                                } else {
                                    j = 2097151;
                                }
                                LockSupport.parkNanos(this.Y.T);
                                if (System.nanoTime() - this.U >= 0) {
                                    this.U = 0L;
                                    rk0 rk0Var3 = this.Y;
                                    synchronized (rk0Var3.X) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(rk0Var3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = rk0.Z;
                                                if (((int) (atomicLongFieldUpdater.get(rk0Var3) & j)) > rk0Var3.R) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i2 = this.indexInArray;
                                                        f(0);
                                                        rk0Var3.k(this, i2, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(rk0Var3) & j);
                                                        if (andDecrement != i2) {
                                                            Object objB = rk0Var3.X.b(andDecrement);
                                                            xv1.c(objB);
                                                            pk0 pk0Var = (pk0) objB;
                                                            rk0Var3.X.c(i2, pk0Var);
                                                            pk0Var.f(i2);
                                                            rk0Var3.k(pk0Var, andDecrement, i2);
                                                        }
                                                        rk0Var3.X.c(andDecrement, null);
                                                        this.T = qk0Var4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                        } else {
                            rk0 rk0Var4 = this.Y;
                            if (this.nextParkedWorker == y11Var) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = rk0.Y;
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(rk0Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = rk0Var4.X.b((int) (j2 & 2097151));
                                    rk0 rk0Var5 = rk0Var4;
                                    if (rk0.Y.compareAndSet(rk0Var5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i3))) {
                                        break;
                                    } else {
                                        rk0Var4 = rk0Var5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z) {
                            h(qk0.T);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.V);
                            this.V = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(qk0.V);
    }
}
