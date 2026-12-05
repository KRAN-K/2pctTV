package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class rr3 implements or3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(rr3.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(rr3.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(rr3.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(rr3.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(rr3.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a;
    public final y b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public rr3(int i) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException(cd2.l(i, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(cd2.l(i, "The number of acquired permits should be in 0..").toString());
        }
        tr3 tr3Var = new tr3(0L, null, 2);
        this.head$volatile = tr3Var;
        this.tail$volatile = tr3Var;
        this._availablePermits$volatile = i;
        this.b = new y(this, 15);
    }

    public final Object a(v54 v54Var) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i;
        do {
            atomicIntegerFieldUpdater = g;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i = this.a;
        } while (andDecrement > i);
        pu4 pu4Var = pu4.a;
        if (andDecrement <= 0) {
            f40 f40VarA = d66.a(bv2.d(v54Var));
            try {
                if (!b(f40VarA)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i) {
                            if (andDecrement2 > 0) {
                                f40VarA.e(pu4Var, this.b);
                                break;
                            }
                            if (b(f40VarA)) {
                                break;
                            }
                        }
                    }
                }
                Object objT = f40VarA.t();
                tk0 tk0Var = tk0.R;
                if (objT != tk0Var) {
                    objT = pu4Var;
                }
                if (objT == tk0Var) {
                    return objT;
                }
            } catch (Throwable th) {
                f40VarA.B();
                throw th;
            }
        }
        return pu4Var;
    }

    public final boolean b(x25 x25Var) {
        Object objB;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        tr3 tr3Var = (tr3) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f.getAndIncrement(this);
        pr3 pr3Var = pr3.R;
        long j = andIncrement / ((long) sr3.f);
        loop0: while (true) {
            objB = bv2.b(tr3Var, j, pr3Var);
            if (!j66.d(objB)) {
                dr3 dr3VarC = j66.c(objB);
                while (true) {
                    dr3 dr3Var = (dr3) atomicReferenceFieldUpdater.get(this);
                    if (dr3Var.c >= dr3VarC.c) {
                        break loop0;
                    }
                    if (!dr3VarC.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, dr3Var, dr3VarC)) {
                            if (!dr3Var.f()) {
                                break loop0;
                            }
                            dr3Var.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == dr3Var);
                    if (dr3VarC.f()) {
                        dr3VarC.e();
                    }
                }
            } else {
                break;
            }
        }
        tr3 tr3Var2 = (tr3) j66.c(objB);
        AtomicReferenceArray atomicReferenceArray = tr3Var2.e;
        int i = (int) (andIncrement % ((long) sr3.f));
        while (!atomicReferenceArray.compareAndSet(i, null, x25Var)) {
            if (atomicReferenceArray.get(i) != null) {
                y11 y11Var = sr3.b;
                y11 y11Var2 = sr3.c;
                while (!atomicReferenceArray.compareAndSet(i, y11Var, y11Var2)) {
                    if (atomicReferenceArray.get(i) != y11Var) {
                        return false;
                    }
                }
                ((e40) x25Var).e(pu4.a, this.b);
                return true;
            }
        }
        x25Var.b(tr3Var2, i);
        return true;
    }

    public final void c() {
        int i;
        Object objB;
        boolean z;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i2 = this.a;
            if (andIncrement >= i2) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i2) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i2).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            tr3 tr3Var = (tr3) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = d.getAndIncrement(this);
            long j = andIncrement2 / ((long) sr3.f);
            qr3 qr3Var = qr3.R;
            while (true) {
                objB = bv2.b(tr3Var, j, qr3Var);
                if (!j66.d(objB)) {
                    dr3 dr3VarC = j66.c(objB);
                    while (true) {
                        dr3 dr3Var = (dr3) atomicReferenceFieldUpdater.get(this);
                        if (dr3Var.c >= dr3VarC.c) {
                            break;
                        }
                        if (!dr3VarC.j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, dr3Var, dr3VarC)) {
                                if (!dr3Var.f()) {
                                    break;
                                }
                                dr3Var.e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == dr3Var);
                        if (dr3VarC.f()) {
                            dr3VarC.e();
                        }
                    }
                } else {
                    break;
                }
            }
            tr3 tr3Var2 = (tr3) j66.c(objB);
            AtomicReferenceArray atomicReferenceArray = tr3Var2.e;
            tr3Var2.a();
            z = false;
            if (tr3Var2.c <= j) {
                int i3 = (int) (andIncrement2 % ((long) sr3.f));
                Object andSet = atomicReferenceArray.getAndSet(i3, sr3.b);
                if (andSet == null) {
                    int i4 = sr3.a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            y11 y11Var = sr3.b;
                            y11 y11Var2 = sr3.d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i3, y11Var, y11Var2)) {
                                    z = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i3) == y11Var);
                            z = !z;
                            break;
                        }
                        if (atomicReferenceArray.get(i3) == sr3.c) {
                            z = true;
                            break;
                        }
                        i5++;
                    }
                } else if (andSet != sr3.e) {
                    if (!(andSet instanceof e40)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    e40 e40Var = (e40) andSet;
                    y11 y11VarC = e40Var.c(pu4.a, this.b);
                    if (y11VarC != null) {
                        e40Var.m(y11VarC);
                        z = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z);
    }
}
