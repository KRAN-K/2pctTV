package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class mx implements z70 {
    public static final /* synthetic */ AtomicLongFieldUpdater S = AtomicLongFieldUpdater.newUpdater(mx.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater T = AtomicLongFieldUpdater.newUpdater(mx.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater U = AtomicLongFieldUpdater.newUpdater(mx.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater V = AtomicLongFieldUpdater.newUpdater(mx.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(mx.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater X = AtomicReferenceFieldUpdater.newUpdater(mx.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(mx.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Z = AtomicReferenceFieldUpdater.newUpdater(mx.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater a0 = AtomicReferenceFieldUpdater.newUpdater(mx.class, Object.class, "closeHandler$volatile");
    public final int R;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public mx(int i) {
        this.R = i;
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Invalid channel capacity: ", i, ", should be >=0").toString());
        }
        e80 e80Var = ox.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = U.get(this);
        e80 e80Var2 = new e80(0L, null, this, 3);
        this.sendSegment$volatile = e80Var2;
        this.receiveSegment$volatile = e80Var2;
        if (x()) {
            e80Var2 = ox.a;
            xv1.d(e80Var2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = e80Var2;
        this._closeCause$volatile = ox.s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object B(mx mxVar, sj0 sj0Var) {
        kx kxVar;
        e80 e80Var;
        if (sj0Var instanceof kx) {
            kxVar = (kx) sj0Var;
            int i = kxVar.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                kxVar.T = i - Integer.MIN_VALUE;
            } else {
                kxVar = new kx(mxVar, sj0Var);
            }
        } else {
            kxVar = new kx(mxVar, sj0Var);
        }
        kx kxVar2 = kxVar;
        Object obj = kxVar2.R;
        tk0 tk0Var = tk0.R;
        int i2 = kxVar2.T;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return ((d80) obj).a;
        }
        o56.d(obj);
        e80 e80Var2 = (e80) X.get(mxVar);
        while (!mxVar.u()) {
            long andIncrement = T.getAndIncrement(mxVar);
            long j = ox.b;
            long j2 = andIncrement / j;
            int i3 = (int) (andIncrement % j);
            if (e80Var2.c != j2) {
                e80 e80VarN = mxVar.n(j2, e80Var2);
                if (e80VarN == null) {
                    continue;
                } else {
                    e80Var = e80VarN;
                }
            } else {
                e80Var = e80Var2;
            }
            mx mxVar2 = mxVar;
            Object objG = mxVar2.G(e80Var, i3, andIncrement, null);
            if (objG == ox.m) {
                throw new IllegalStateException("unexpected");
            }
            if (objG != ox.o) {
                if (objG != ox.n) {
                    e80Var.a();
                    return objG;
                }
                kxVar2.T = 1;
                Object objC = mxVar2.C(e80Var, i3, andIncrement, kxVar2);
                return objC == tk0Var ? tk0Var : objC;
            }
            if (andIncrement < mxVar2.r()) {
                e80Var.a();
            }
            mxVar = mxVar2;
            e80Var2 = e80Var;
        }
        return new b80(mxVar.o());
    }

    public static boolean F(Object obj) {
        if (obj instanceof e40) {
            return ox.a((e40) obj, pu4.a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public static final e80 a(mx mxVar, long j, e80 e80Var) {
        Object objB;
        mx mxVar2;
        e80 e80Var2 = ox.a;
        nx nxVar = nx.R;
        loop0: while (true) {
            objB = bv2.b(e80Var, j, nxVar);
            if (!j66.d(objB)) {
                dr3 dr3VarC = j66.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W;
                    dr3 dr3Var = (dr3) atomicReferenceFieldUpdater.get(mxVar);
                    if (dr3Var.c >= dr3VarC.c) {
                        break loop0;
                    }
                    if (!dr3VarC.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(mxVar, dr3Var, dr3VarC)) {
                            if (!dr3Var.f()) {
                                break loop0;
                            }
                            dr3Var.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(mxVar) == dr3Var);
                    if (dr3VarC.f()) {
                        dr3VarC.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zD = j66.d(objB);
        AtomicLongFieldUpdater atomicLongFieldUpdater = T;
        if (zD) {
            mxVar.v();
            if (e80Var.c * ((long) ox.b) < atomicLongFieldUpdater.get(mxVar)) {
                e80Var.a();
                return null;
            }
        } else {
            e80 e80Var3 = (e80) j66.c(objB);
            long j2 = e80Var3.c;
            if (j2 <= j) {
                return e80Var3;
            }
            long j3 = ((long) ox.b) * j2;
            while (true) {
                long j4 = S.get(mxVar);
                long j5 = 1152921504606846975L & j4;
                if (j5 >= j3) {
                    mxVar2 = mxVar;
                    break;
                }
                mxVar2 = mxVar;
                if (S.compareAndSet(mxVar2, j4, (((long) ((int) (j4 >> 60))) << 60) + j5)) {
                    break;
                }
                mxVar = mxVar2;
            }
            if (j2 * ((long) ox.b) < atomicLongFieldUpdater.get(mxVar2)) {
                e80Var3.a();
            }
        }
        return null;
    }

    public static final void c(mx mxVar, du1 du1Var, f40 f40Var) {
        f40Var.resumeWith(o56.a(mxVar.q()));
    }

    public static final int e(mx mxVar, e80 e80Var, int i, Object obj, long j, Object obj2, boolean z) {
        e80Var.n(i, obj);
        if (z) {
            return mxVar.H(e80Var, i, obj, j, obj2, z);
        }
        Object objL = e80Var.l(i);
        if (objL == null) {
            if (mxVar.f(j)) {
                if (e80Var.k(i, null, ox.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (e80Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof x25) {
            e80Var.n(i, null);
            if (mxVar.E(objL, obj)) {
                e80Var.o(i, ox.i);
                return 0;
            }
            y11 y11Var = ox.k;
            if (e80Var.f.getAndSet((i * 2) + 1, y11Var) == y11Var) {
                return 5;
            }
            e80Var.m(i, true);
            return 5;
        }
        return mxVar.H(e80Var, i, obj, j, obj2, z);
    }

    public static void s(mx mxVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = V;
        if ((atomicLongFieldUpdater.addAndGet(mxVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(mxVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final Object A(qj0 qj0Var) throws Throwable {
        e80 e80Var;
        Throwable th;
        e80 e80Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
        e80 e80Var3 = (e80) atomicReferenceFieldUpdater.get(this);
        while (!u()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = T;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j = ox.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (e80Var3.c != j2) {
                e80 e80VarN = n(j2, e80Var3);
                if (e80VarN == null) {
                    continue;
                } else {
                    e80Var = e80VarN;
                }
            } else {
                e80Var = e80Var3;
            }
            Object objG = G(e80Var, i, andIncrement, null);
            y11 y11Var = ox.m;
            if (objG == y11Var) {
                throw new IllegalStateException("unexpected");
            }
            y11 y11Var2 = ox.o;
            if (objG == y11Var2) {
                if (andIncrement < r()) {
                    e80Var.a();
                }
                e80Var3 = e80Var;
            } else {
                if (objG != ox.n) {
                    e80Var.a();
                    return objG;
                }
                f40 f40VarA = d66.a(bv2.d(qj0Var));
                mx mxVar = this;
                try {
                    Object objG2 = mxVar.G(e80Var, i, andIncrement, f40VarA);
                    if (objG2 != y11Var) {
                        if (objG2 == y11Var2) {
                            if (andIncrement < r()) {
                                e80Var.a();
                            }
                            e80 e80Var4 = (e80) atomicReferenceFieldUpdater.get(this);
                            while (true) {
                                if (u()) {
                                    f40VarA.resumeWith(o56.a(p()));
                                    break;
                                }
                                f40 f40Var = f40VarA;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j3 = ox.b;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (e80Var4.c != j4) {
                                        try {
                                            e80 e80VarN2 = n(j4, e80Var4);
                                            if (e80VarN2 == null) {
                                                f40VarA = f40Var;
                                            } else {
                                                e80Var2 = e80VarN2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            f40VarA = f40Var;
                                            f40VarA.B();
                                            throw th;
                                        }
                                    } else {
                                        e80Var2 = e80Var4;
                                    }
                                    objG2 = mxVar.G(e80Var2, i2, andIncrement2, f40Var);
                                    e80 e80Var5 = e80Var2;
                                    f40VarA = f40Var;
                                    if (objG2 == ox.m) {
                                        f40VarA.b(e80Var5, i2);
                                        break;
                                    }
                                    if (objG2 == ox.o) {
                                        if (andIncrement2 < r()) {
                                            e80Var5.a();
                                        }
                                        mxVar = this;
                                        e80Var4 = e80Var5;
                                    } else {
                                        if (objG2 == ox.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        e80Var5.a();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    f40VarA = f40Var;
                                    th = th;
                                    f40VarA.B();
                                    throw th;
                                }
                            }
                        } else {
                            e80Var.a();
                        }
                        f40VarA.e(objG2, null);
                        break;
                    }
                    f40VarA.b(e80Var, i);
                    Object objT = f40VarA.t();
                    tk0 tk0Var = tk0.R;
                    return objT;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thP = p();
        int i3 = kz3.a;
        throw thP;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object C(e80 e80Var, int i, long j, sj0 sj0Var) {
        lx lxVar;
        e80 e80Var2;
        if (sj0Var instanceof lx) {
            lxVar = (lx) sj0Var;
            int i2 = lxVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lxVar.T = i2 - Integer.MIN_VALUE;
            } else {
                lxVar = new lx(this, sj0Var);
            }
        } else {
            lxVar = new lx(this, sj0Var);
        }
        Object objT = lxVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = lxVar.T;
        if (i3 == 0) {
            o56.d(objT);
            lxVar.T = 1;
            f40 f40VarA = d66.a(bv2.d(lxVar));
            try {
                mg3 mg3Var = new mg3(f40VarA);
                Object objG = G(e80Var, i, j, mg3Var);
                if (objG == ox.m) {
                    mg3Var.b(e80Var, i);
                } else if (objG == ox.o) {
                    if (j < r()) {
                        e80Var.a();
                    }
                    e80 e80Var3 = (e80) X.get(this);
                    while (true) {
                        if (u()) {
                            f40VarA.resumeWith(new d80(new b80(o())));
                            break;
                        }
                        long andIncrement = T.getAndIncrement(this);
                        long j2 = ox.b;
                        long j3 = andIncrement / j2;
                        int i4 = (int) (andIncrement % j2);
                        if (e80Var3.c != j3) {
                            e80 e80VarN = n(j3, e80Var3);
                            if (e80VarN != null) {
                                e80Var2 = e80VarN;
                            }
                        } else {
                            e80Var2 = e80Var3;
                        }
                        Object objG2 = G(e80Var2, i4, andIncrement, mg3Var);
                        e80 e80Var4 = e80Var2;
                        if (objG2 == ox.m) {
                            mg3Var.b(e80Var4, i4);
                            break;
                        }
                        if (objG2 != ox.o) {
                            if (objG2 == ox.n) {
                                throw new IllegalStateException("unexpected");
                            }
                            e80Var4.a();
                            f40VarA.e(new d80(objG2), null);
                            break;
                        }
                        if (andIncrement < r()) {
                            e80Var4.a();
                        }
                        e80Var3 = e80Var4;
                    }
                } else {
                    e80Var.a();
                    f40VarA.e(new d80(objG), null);
                }
                objT = f40VarA.t();
                tk0 tk0Var2 = tk0.R;
                if (objT == tk0Var) {
                    return tk0Var;
                }
            } catch (Throwable th) {
                f40VarA.B();
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objT);
        }
        return ((d80) objT).a;
    }

    public final void D(x25 x25Var, boolean z) {
        if (x25Var instanceof e40) {
            ((qj0) x25Var).resumeWith(o56.a(z ? p() : q()));
            return;
        }
        if (x25Var instanceof mg3) {
            ((mg3) x25Var).R.resumeWith(new d80(new b80(o())));
            return;
        }
        if (!(x25Var instanceof jx)) {
            throw new IllegalStateException(("Unexpected waiter: " + x25Var).toString());
        }
        jx jxVar = (jx) x25Var;
        f40 f40Var = jxVar.S;
        xv1.c(f40Var);
        jxVar.S = null;
        jxVar.R = ox.l;
        Throwable thO = jxVar.T.o();
        if (thO == null) {
            f40Var.resumeWith(Boolean.FALSE);
        } else {
            f40Var.resumeWith(o56.a(thO));
        }
    }

    public final boolean E(Object obj, Object obj2) {
        if (obj instanceof mg3) {
            return ox.a(((mg3) obj).R, new d80(obj2), null);
        }
        if (!(obj instanceof jx)) {
            if (obj instanceof e40) {
                return ox.a((e40) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        jx jxVar = (jx) obj;
        f40 f40Var = jxVar.S;
        xv1.c(f40Var);
        jxVar.S = null;
        jxVar.R = obj2;
        return ox.a(f40Var, Boolean.TRUE, null);
    }

    public final Object G(e80 e80Var, int i, long j, Object obj) {
        Object objL = e80Var.l(i);
        AtomicReferenceArray atomicReferenceArray = e80Var.f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = S;
        if (objL == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return ox.n;
                }
                if (e80Var.k(i, objL, obj)) {
                    m();
                    return ox.m;
                }
            }
        } else if (objL == ox.d && e80Var.k(i, objL, ox.i)) {
            m();
            Object obj2 = atomicReferenceArray.get(i * 2);
            e80Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object objL2 = e80Var.l(i);
            if (objL2 == null || objL2 == ox.e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (e80Var.k(i, objL2, ox.h)) {
                        m();
                        return ox.o;
                    }
                } else {
                    if (obj == null) {
                        return ox.n;
                    }
                    if (e80Var.k(i, objL2, obj)) {
                        m();
                        return ox.m;
                    }
                }
            } else if (objL2 != ox.d) {
                y11 y11Var = ox.j;
                if (objL2 == y11Var) {
                    return ox.o;
                }
                if (objL2 == ox.h) {
                    return ox.o;
                }
                if (objL2 == ox.l) {
                    m();
                    return ox.o;
                }
                if (objL2 != ox.g && e80Var.k(i, objL2, ox.f)) {
                    boolean z = objL2 instanceof y25;
                    if (z) {
                        objL2 = ((y25) objL2).a;
                    }
                    if (F(objL2)) {
                        e80Var.o(i, ox.i);
                        m();
                        Object obj3 = atomicReferenceArray.get(i * 2);
                        e80Var.n(i, null);
                        return obj3;
                    }
                    e80Var.o(i, y11Var);
                    e80Var.i();
                    if (z) {
                        m();
                    }
                    return ox.o;
                }
            } else if (e80Var.k(i, objL2, ox.i)) {
                m();
                Object obj4 = atomicReferenceArray.get(i * 2);
                e80Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int H(e80 e80Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object objL = e80Var.l(i);
            if (objL == null) {
                if (!f(j) || z) {
                    if (z) {
                        if (e80Var.k(i, null, ox.j)) {
                            e80Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (e80Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (e80Var.k(i, null, ox.d)) {
                    break;
                }
            } else {
                if (objL != ox.e) {
                    y11 y11Var = ox.k;
                    if (objL == y11Var) {
                        e80Var.n(i, null);
                        return 5;
                    }
                    if (objL == ox.h) {
                        e80Var.n(i, null);
                        return 5;
                    }
                    if (objL == ox.l) {
                        e80Var.n(i, null);
                        v();
                        return 4;
                    }
                    e80Var.n(i, null);
                    if (objL instanceof y25) {
                        objL = ((y25) objL).a;
                    }
                    if (E(objL, obj)) {
                        e80Var.o(i, ox.i);
                        return 0;
                    }
                    if (e80Var.f.getAndSet((i * 2) + 1, y11Var) != y11Var) {
                        e80Var.m(i, true);
                    }
                    return 5;
                }
                if (e80Var.k(i, objL, ox.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void I(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        mx mxVar = this;
        if (mxVar.x()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = U;
            if (atomicLongFieldUpdater.get(mxVar) > j) {
                break;
            } else {
                mxVar = this;
            }
        }
        int i = ox.c;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = V;
            if (i2 < i) {
                long j2 = atomicLongFieldUpdater.get(mxVar);
                if (j2 == (4611686018427387903L & atomicLongFieldUpdater2.get(mxVar)) && j2 == atomicLongFieldUpdater.get(mxVar)) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    long j3 = atomicLongFieldUpdater2.get(mxVar);
                    if (atomicLongFieldUpdater2.compareAndSet(mxVar, j3, (j3 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        mxVar = this;
                    }
                }
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(mxVar);
                    long j5 = atomicLongFieldUpdater2.get(mxVar);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(mxVar)) {
                        break;
                    }
                    if (z) {
                        mxVar = this;
                    } else {
                        mxVar = this;
                        atomicLongFieldUpdater2.compareAndSet(mxVar, j5, 4611686018427387904L + j6);
                    }
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater2.get(mxVar);
                    if (atomicLongFieldUpdater2.compareAndSet(mxVar, j7, j7 & 4611686018427387903L)) {
                        return;
                    } else {
                        mxVar = this;
                    }
                }
            }
        }
    }

    @Override // defpackage.ng3
    public final Object b() {
        e80 e80Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = T;
        long j = atomicLongFieldUpdater.get(this);
        long j2 = S.get(this);
        if (t(j2, true)) {
            return new b80(o());
        }
        long j3 = j2 & 1152921504606846975L;
        c80 c80Var = d80.b;
        if (j >= j3) {
            return c80Var;
        }
        Object obj = ox.k;
        e80 e80Var2 = (e80) X.get(this);
        while (!u()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = ox.b;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (e80Var2.c != j5) {
                e80 e80VarN = n(j5, e80Var2);
                if (e80VarN == null) {
                    continue;
                } else {
                    e80Var = e80VarN;
                }
            } else {
                e80Var = e80Var2;
            }
            Object objG = G(e80Var, i, andIncrement, obj);
            e80 e80Var3 = e80Var;
            if (objG == ox.m) {
                x25 x25Var = obj instanceof x25 ? (x25) obj : null;
                if (x25Var != null) {
                    x25Var.b(e80Var3, i);
                }
                I(andIncrement);
                e80Var3.i();
                return c80Var;
            }
            if (objG != ox.o) {
                if (objG == ox.n) {
                    throw new IllegalStateException("unexpected");
                }
                e80Var3.a();
                return objG;
            }
            if (andIncrement < r()) {
                e80Var3.a();
            }
            e80Var2 = e80Var3;
        }
        return new b80(o());
    }

    @Override // defpackage.ng3
    public final void d(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        g(true, cancellationException);
    }

    public final boolean f(long j) {
        return j < U.get(this) || j < T.get(this) + ((long) this.R);
    }

    public final boolean g(boolean z, Throwable th) {
        mx mxVar;
        boolean z2;
        long j;
        long j2;
        long j3;
        Object obj;
        long j4;
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater = S;
        if (!z) {
            mxVar = this;
            break;
        }
        do {
            j5 = atomicLongFieldUpdater.get(this);
            if (((int) (j5 >> 60)) != 0) {
                mxVar = this;
                break;
            }
            e80 e80Var = ox.a;
            mxVar = this;
        } while (!atomicLongFieldUpdater.compareAndSet(mxVar, j5, (j5 & 1152921504606846975L) + (((long) 1) << 60)));
        y11 y11Var = ox.s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Z;
            if (atomicReferenceFieldUpdater.compareAndSet(this, y11Var, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != y11Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j4 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(mxVar, j4, (((long) 3) << 60) + (j4 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(this);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = j & 1152921504606846975L;
                    j3 = 2;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = j & 1152921504606846975L;
                    j3 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(mxVar, j, (j3 << 60) + j2));
        }
        v();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a0;
                obj = atomicReferenceFieldUpdater2.get(this);
                y11 y11Var2 = obj == null ? ox.q : ox.r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, y11Var2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                ft4.b(1, obj);
                ((df1) obj).invoke(o());
                return z2;
            }
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x0170  */
    /* JADX WARN: Code duplicated, block: B:94:0x0173 A[RETURN] */
    @Override // defpackage.ur3
    public Object h(du1 du1Var, gd0 gd0Var) throws Throwable {
        pu4 pu4Var;
        Object objT;
        tk0 tk0Var;
        du1 du1Var2;
        mx mxVar;
        e80 e80Var;
        boolean z;
        mx mxVar2 = this;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W;
        e80 e80Var2 = (e80) atomicReferenceFieldUpdater.get(mxVar2);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = S;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(mxVar2);
            long j = andIncrement & 1152921504606846975L;
            boolean zT = mxVar2.t(andIncrement, false);
            int i = ox.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            long j4 = e80Var2.c;
            pu4Var = pu4.a;
            if (j4 != j3) {
                e80 e80VarA = a(mxVar2, j3, e80Var2);
                if (e80VarA != null) {
                    e80Var2 = e80VarA;
                } else if (zT) {
                    Object objZ = z(du1Var, gd0Var);
                    if (objZ != tk0.R) {
                        break;
                    }
                    return objZ;
                }
            }
            int iE = e(mxVar2, e80Var2, i2, du1Var, j, null, zT);
            if (iE == 0) {
                e80Var2.a();
                return pu4Var;
            }
            if (iE == 1) {
                break;
            }
            if (iE != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = T;
                if (iE == 3) {
                    f40 f40VarA = d66.a(bv2.d(gd0Var));
                    du1 du1Var3 = du1Var;
                    try {
                        int iE2 = e(mxVar2, e80Var2, i2, du1Var3, j, f40VarA, false);
                        try {
                            if (iE2 != 0) {
                                if (iE2 == 1) {
                                    f40VarA.resumeWith(pu4Var);
                                } else if (iE2 != 2) {
                                    if (iE2 != 4) {
                                        String str = "unexpected";
                                        if (iE2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        e80Var2.a();
                                        e80 e80Var3 = (e80) atomicReferenceFieldUpdater.get(mxVar2);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(mxVar2);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean zT2 = mxVar2.t(andIncrement2, false);
                                            int i3 = ox.b;
                                            atomicLongFieldUpdater = atomicLongFieldUpdater;
                                            long j6 = i3;
                                            str = str;
                                            long j7 = j5 / j6;
                                            int i4 = (int) (j5 % j6);
                                            atomicLongFieldUpdater2 = atomicLongFieldUpdater2;
                                            if (e80Var3.c != j7) {
                                                e80 e80VarA2 = a(mxVar2, j7, e80Var3);
                                                if (e80VarA2 != null) {
                                                    z = zT2;
                                                    e80Var = e80VarA2;
                                                } else if (zT2) {
                                                    c(mxVar2, du1Var3, f40VarA);
                                                    break;
                                                }
                                            } else {
                                                e80Var = e80Var3;
                                                z = zT2;
                                            }
                                            int iE3 = e(mxVar2, e80Var, i4, du1Var3, j5, f40VarA, z);
                                            du1 du1Var4 = du1Var3;
                                            mxVar = mxVar2;
                                            e80 e80Var4 = e80Var;
                                            du1Var2 = du1Var4;
                                            if (iE3 == 0) {
                                                e80Var4.a();
                                            } else if (iE3 != 1) {
                                                if (iE3 == 2) {
                                                    if (!z) {
                                                        f40VarA.b(e80Var4, i4 + i3);
                                                        break;
                                                    }
                                                    e80Var4.i();
                                                } else {
                                                    if (iE3 == 3) {
                                                        throw new IllegalStateException(str);
                                                    }
                                                    if (iE3 != 4) {
                                                        if (iE3 == 5) {
                                                            e80Var4.a();
                                                        }
                                                        e80Var3 = e80Var4;
                                                        mxVar2 = mxVar;
                                                        du1Var3 = du1Var2;
                                                    } else if (j5 < atomicLongFieldUpdater2.get(mxVar)) {
                                                        e80Var4.a();
                                                    }
                                                }
                                            }
                                        }
                                        f40VarA.B();
                                        throw th;
                                    }
                                    du1Var2 = du1Var3;
                                    mxVar = mxVar2;
                                    if (j < atomicLongFieldUpdater2.get(mxVar)) {
                                        e80Var2.a();
                                    }
                                    c(mxVar, du1Var2, f40VarA);
                                    break;
                                } else {
                                    f40VarA.b(e80Var2, i2 + i);
                                }
                                objT = f40VarA.t();
                                tk0Var = tk0.R;
                                if (objT != tk0Var) {
                                    objT = pu4Var;
                                }
                                if (objT == tk0Var) {
                                    return objT;
                                }
                            } else {
                                e80Var2.a();
                            }
                            f40VarA.resumeWith(pu4Var);
                            objT = f40VarA.t();
                            tk0Var = tk0.R;
                            if (objT != tk0Var) {
                                objT = pu4Var;
                            }
                            if (objT == tk0Var) {
                                return objT;
                            }
                        } catch (Throwable th) {
                            th = th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (iE == 4) {
                        if (j < atomicLongFieldUpdater2.get(mxVar2)) {
                            e80Var2.a();
                        }
                        Object objZ2 = z(du1Var, gd0Var);
                        if (objZ2 != tk0.R) {
                            break;
                        }
                        return objZ2;
                    }
                    if (iE == 5) {
                        e80Var2.a();
                    }
                }
            } else if (zT) {
                e80Var2.i();
                Object objZ3 = z(du1Var, gd0Var);
                if (objZ3 == tk0.R) {
                    return objZ3;
                }
            }
            return pu4Var;
        }
        return pu4Var;
    }

    public final e80 i(long j) {
        Object objE;
        long j2;
        Object obj = Y.get(this);
        e80 e80Var = (e80) W.get(this);
        if (e80Var.c > ((e80) obj).c) {
            obj = e80Var;
        }
        e80 e80Var2 = (e80) X.get(this);
        if (e80Var2.c > ((e80) obj).c) {
            obj = e80Var2;
        }
        cg0 cg0Var = (cg0) obj;
        loop0: while (true) {
            cg0Var.getClass();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = cg0.a;
            Object obj2 = atomicReferenceFieldUpdater.get(cg0Var);
            objE = null;
            y11 y11Var = bv2.a;
            if (obj2 == y11Var) {
                break;
            }
            cg0 cg0Var2 = (cg0) obj2;
            if (cg0Var2 == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(cg0Var, null, y11Var)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(cg0Var) == null);
            } else {
                cg0Var = cg0Var2;
            }
        }
        e80 e80Var3 = (e80) cg0Var;
        if (w()) {
            e80 e80Var4 = e80Var3;
            loop2: while (true) {
                int i = ox.b - 1;
                while (true) {
                    if (-1 < i) {
                        j2 = (e80Var4.c * ((long) ox.b)) + ((long) i);
                        if (j2 >= T.get(this)) {
                            while (true) {
                                Object objL = e80Var4.l(i);
                                if (objL != null && objL != ox.e) {
                                    if (objL != ox.d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (e80Var4.k(i, objL, ox.l)) {
                                    e80Var4.i();
                                    break;
                                }
                            }
                            i--;
                        }
                    } else {
                        e80Var4 = (e80) ((cg0) cg0.b.get(e80Var4));
                        if (e80Var4 == null) {
                        }
                    }
                    j2 = -1;
                    break;
                }
            }
            if (j2 != -1) {
                k(j2);
            }
        }
        loop5: for (e80 e80Var5 = e80Var3; e80Var5 != null; e80Var5 = (e80) ((cg0) cg0.b.get(e80Var5))) {
            for (int i2 = ox.b - 1; -1 < i2; i2--) {
                if ((e80Var5.c * ((long) ox.b)) + ((long) i2) < j) {
                    break loop5;
                }
                while (true) {
                    Object objL2 = e80Var5.l(i2);
                    if (objL2 != null && objL2 != ox.e) {
                        if (!(objL2 instanceof y25)) {
                            if (!(objL2 instanceof x25)) {
                                break;
                            }
                            if (e80Var5.k(i2, objL2, ox.l)) {
                                objE = t72.e(objE, objL2);
                                e80Var5.m(i2, true);
                                break;
                            }
                        } else {
                            if (e80Var5.k(i2, objL2, ox.l)) {
                                objE = t72.e(objE, ((y25) objL2).a);
                                e80Var5.m(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (e80Var5.k(i2, objL2, ox.l)) {
                            e80Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objE != null) {
            if (!(objE instanceof ArrayList)) {
                D((x25) objE, true);
                return e80Var3;
            }
            ArrayList arrayList = (ArrayList) objE;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                D((x25) arrayList.get(size), true);
            }
        }
        return e80Var3;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x007d A[SYNTHETIC] */
    @Override // defpackage.ur3
    public Object j(Object obj) {
        int iE;
        pu4 pu4Var;
        x25 x25Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = S;
        long j = atomicLongFieldUpdater.get(this);
        boolean z = false;
        long j2 = 1152921504606846975L;
        boolean z2 = t(j, false) ? false : !f(j & 1152921504606846975L);
        c80 c80Var = d80.b;
        if (z2) {
            return c80Var;
        }
        sz szVar = ox.j;
        e80 e80Var = (e80) W.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & j2;
            boolean zT = t(andIncrement, z);
            int i = ox.b;
            long j4 = i;
            long j5 = j3 / j4;
            int i2 = (int) (j3 % j4);
            if (e80Var.c == j5) {
                iE = e(this, e80Var, i2, obj, j3, szVar, zT);
                pu4Var = pu4.a;
                if (iE != 0) {
                    e80Var.a();
                    return pu4Var;
                }
                if (iE != 1) {
                    return pu4Var;
                }
                if (iE != 2) {
                    if (zT) {
                        e80Var.i();
                        return new b80(q());
                    }
                    if (szVar instanceof x25) {
                        x25Var = (x25) szVar;
                    } else {
                        x25Var = null;
                    }
                    if (x25Var != null) {
                        x25Var.b(e80Var, i2 + i);
                    }
                    e80Var.i();
                    return c80Var;
                }
                if (iE != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iE != 4) {
                    if (j3 < T.get(this)) {
                        e80Var.a();
                    }
                    return new b80(q());
                }
                if (iE == 5) {
                    e80Var.a();
                }
                z = false;
            } else {
                e80 e80VarA = a(this, j5, e80Var);
                if (e80VarA != null) {
                    e80Var = e80VarA;
                    iE = e(this, e80Var, i2, obj, j3, szVar, zT);
                    pu4Var = pu4.a;
                    if (iE != 0) {
                        e80Var.a();
                        return pu4Var;
                    }
                    if (iE != 1) {
                        return pu4Var;
                    }
                    if (iE != 2) {
                        if (zT) {
                            e80Var.i();
                            return new b80(q());
                        }
                        if (szVar instanceof x25) {
                            x25Var = (x25) szVar;
                        } else {
                            x25Var = null;
                        }
                        if (x25Var != null) {
                            x25Var.b(e80Var, i2 + i);
                        }
                        e80Var.i();
                        return c80Var;
                    }
                    if (iE != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iE != 4) {
                        if (j3 < T.get(this)) {
                            e80Var.a();
                        }
                        return new b80(q());
                    }
                    if (iE == 5) {
                        e80Var.a();
                    }
                    z = false;
                } else {
                    if (zT) {
                        return new b80(q());
                    }
                    z = false;
                }
            }
            j2 = 1152921504606846975L;
        }
    }

    public final void k(long j) {
        e80 e80Var = (e80) X.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = T;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(((long) this.R) + j2, U.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j2, 1 + j2)) {
                long j3 = ox.b;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (e80Var.c != j4) {
                    e80 e80VarN = n(j4, e80Var);
                    if (e80VarN != null) {
                        e80Var = e80VarN;
                    }
                }
                e80 e80Var2 = e80Var;
                if (G(e80Var2, i, j2, null) != ox.o || j2 < r()) {
                    e80Var2.a();
                }
                e80Var = e80Var2;
            }
        }
    }

    @Override // defpackage.ng3
    public final Object l(id0 id0Var) {
        return B(this, id0Var);
    }

    public final void m() {
        Object objB;
        if (x()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
        e80 e80Var = (e80) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = U.getAndIncrement(this);
            long j = andIncrement / ((long) ox.b);
            if (r() <= andIncrement) {
                if (e80Var.c < j && e80Var.c() != null) {
                    y(j, e80Var);
                }
                s(this);
                return;
            }
            if (e80Var.c != j) {
                nx nxVar = nx.R;
                while (true) {
                    objB = bv2.b(e80Var, j, nxVar);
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
                e80 e80Var2 = null;
                if (j66.d(objB)) {
                    v();
                    y(j, e80Var);
                    s(this);
                } else {
                    e80 e80Var3 = (e80) j66.c(objB);
                    long j2 = e80Var3.c;
                    if (j2 > j) {
                        long j3 = j2 * ((long) ox.b);
                        if (U.compareAndSet(this, 1 + andIncrement, j3)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = V;
                            if ((atomicLongFieldUpdater.addAndGet(this, j3 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            s(this);
                        }
                    } else {
                        e80Var2 = e80Var3;
                    }
                }
                if (e80Var2 == null) {
                    continue;
                } else {
                    e80Var = e80Var2;
                }
            }
            int i = (int) (andIncrement % ((long) ox.b));
            Object objL = e80Var.l(i);
            boolean z = objL instanceof x25;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = T;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !e80Var.k(i, objL, ox.g)) {
                while (true) {
                    Object objL2 = e80Var.l(i);
                    if (objL2 instanceof x25) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (e80Var.k(i, objL2, new y25((x25) objL2))) {
                                s(this);
                                return;
                            }
                        } else if (e80Var.k(i, objL2, ox.g)) {
                            if (!F(objL2)) {
                                e80Var.o(i, ox.j);
                                e80Var.i();
                                break;
                            } else {
                                e80Var.o(i, ox.d);
                                s(this);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == ox.j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (e80Var.k(i, objL2, ox.e)) {
                                s(this);
                                return;
                            }
                        } else if (objL2 == ox.d || objL2 == ox.h || objL2 == ox.i || objL2 == ox.k || objL2 == ox.l) {
                            s(this);
                            return;
                        } else if (objL2 != ox.f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objL2).toString());
                        }
                    }
                }
                s(this);
            } else if (F(objL)) {
                e80Var.o(i, ox.d);
                s(this);
                return;
            } else {
                e80Var.o(i, ox.j);
                e80Var.i();
                s(this);
            }
        }
    }

    public final e80 n(long j, e80 e80Var) {
        Object objB;
        long j2;
        e80 e80Var2 = ox.a;
        nx nxVar = nx.R;
        loop0: while (true) {
            objB = bv2.b(e80Var, j, nxVar);
            if (!j66.d(objB)) {
                dr3 dr3VarC = j66.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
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
        if (j66.d(objB)) {
            v();
            if (e80Var.c * ((long) ox.b) < r()) {
                e80Var.a();
                return null;
            }
        } else {
            e80 e80Var3 = (e80) j66.c(objB);
            long j3 = e80Var3.c;
            if (!x() && j <= U.get(this) / ((long) ox.b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Y;
                    dr3 dr3Var2 = (dr3) atomicReferenceFieldUpdater2.get(this);
                    if (dr3Var2.c >= j3 || !e80Var3.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, dr3Var2, e80Var3)) {
                            if (!dr3Var2.f()) {
                                break loop3;
                            }
                            dr3Var2.e();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == dr3Var2);
                    if (e80Var3.f()) {
                        e80Var3.e();
                    }
                }
            }
            if (j3 <= j) {
                return e80Var3;
            }
            long j4 = j3 * ((long) ox.b);
            do {
                j2 = T.get(this);
                if (j2 >= j4) {
                    break;
                }
            } while (!T.compareAndSet(this, j2, j4));
            if (j3 * ((long) ox.b) < r()) {
                e80Var3.a();
            }
        }
        return null;
    }

    public final Throwable o() {
        return (Throwable) Z.get(this);
    }

    public final Throwable p() {
        Throwable thO = o();
        return thO == null ? new ac0("Channel was closed") : thO;
    }

    public final Throwable q() {
        Throwable thO = o();
        return thO == null ? new bc0("Channel was closed") : thO;
    }

    public final long r() {
        return S.get(this) & 1152921504606846975L;
    }

    public final boolean t(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = T;
            if (i == 2) {
                i(1152921504606846975L & j);
                if (z) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
                        e80 e80VarN = (e80) atomicReferenceFieldUpdater.get(this);
                        long j2 = atomicLongFieldUpdater.get(this);
                        if (r() <= j2) {
                            break;
                        }
                        long j3 = ox.b;
                        long j4 = j2 / j3;
                        if (e80VarN.c != j4 && (e80VarN = n(j4, e80VarN)) == null) {
                            if (((e80) atomicReferenceFieldUpdater.get(this)).c < j4) {
                                break;
                            }
                        } else {
                            e80VarN.a();
                            int i2 = (int) (j2 % j3);
                            while (true) {
                                Object objL = e80VarN.l(i2);
                                if (objL != null && objL != ox.e) {
                                    if (objL != ox.d && (objL == ox.j || objL == ox.l || objL == ox.i || objL == ox.h || (objL != ox.g && (objL == ox.f || j2 != atomicLongFieldUpdater.get(this))))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (e80VarN.k(i2, objL, ox.h)) {
                                    m();
                                    break;
                                }
                            }
                            T.compareAndSet(this, j2, j2 + 1);
                        }
                    }
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException(cd2.l(i, "unexpected close status: ").toString());
                }
                e80 e80VarI = i(1152921504606846975L & j);
                Object objE = null;
                loop0: do {
                    for (int i3 = ox.b - 1; -1 < i3; i3--) {
                        long j5 = (e80VarI.c * ((long) ox.b)) + ((long) i3);
                        while (true) {
                            Object objL2 = e80VarI.l(i3);
                            if (objL2 == ox.i) {
                                break loop0;
                            }
                            if (objL2 != ox.d) {
                                if (objL2 != ox.e && objL2 != null) {
                                    if (!(objL2 instanceof x25) && !(objL2 instanceof y25)) {
                                        y11 y11Var = ox.g;
                                        if (objL2 == y11Var || objL2 == ox.f) {
                                            break loop0;
                                        }
                                        if (objL2 != y11Var) {
                                            break;
                                        }
                                    } else {
                                        if (j5 < atomicLongFieldUpdater.get(this)) {
                                            break loop0;
                                        }
                                        x25 x25Var = objL2 instanceof y25 ? ((y25) objL2).a : (x25) objL2;
                                        if (e80VarI.k(i3, objL2, ox.l)) {
                                            objE = t72.e(objE, x25Var);
                                            e80VarI.n(i3, null);
                                            e80VarI.i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (e80VarI.k(i3, objL2, ox.l)) {
                                        e80VarI.i();
                                        break;
                                    }
                                }
                            } else {
                                if (j5 < atomicLongFieldUpdater.get(this)) {
                                    break loop0;
                                }
                                if (e80VarI.k(i3, objL2, ox.l)) {
                                    e80VarI.n(i3, null);
                                    e80VarI.i();
                                    break;
                                }
                            }
                        }
                    }
                    e80VarI = (e80) ((cg0) cg0.b.get(e80VarI));
                } while (e80VarI != null);
                if (objE != null) {
                    if (objE instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objE;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            D((x25) arrayList.get(size), false);
                        }
                    } else {
                        D((x25) objE, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i = (int) (S.get(this) >> 60);
        if (i == 2) {
            sb.append("closed,");
        } else if (i == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.R + ',');
        sb.append("data=[");
        int i2 = 0;
        boolean z = true;
        List listV = jc0.v(X.get(this), W.get(this), Y.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV) {
            if (((e80) obj) != ox.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((e80) next).c;
            do {
                Object next2 = it.next();
                long j2 = ((e80) next2).c;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        e80 e80Var = (e80) next;
        long j3 = T.get(this);
        long jR = r();
        loop2: while (true) {
            int i3 = ox.b;
            int i4 = i2;
            while (i4 < i3) {
                long j4 = (e80Var.c * ((long) ox.b)) + ((long) i4);
                if (j4 >= jR && j4 >= j3) {
                    break loop2;
                }
                Object objL = e80Var.l(i4);
                boolean z2 = z;
                Object obj2 = e80Var.f.get(i4 * 2);
                if (objL instanceof e40) {
                    string = (j4 >= j3 || j4 < jR) ? (j4 >= jR || j4 < j3) ? "cont" : "send" : "receive";
                } else if (objL instanceof mg3) {
                    string = "receiveCatching";
                } else if (objL instanceof y25) {
                    string = "EB(" + objL + ')';
                } else if (xv1.a(objL, ox.f) ? z2 : xv1.a(objL, ox.g)) {
                    string = "resuming_sender";
                } else {
                    if (!(objL == null ? z2 : objL.equals(ox.e) ? z2 : xv1.a(objL, ox.i) ? z2 : xv1.a(objL, ox.h) ? z2 : xv1.a(objL, ox.k) ? z2 : xv1.a(objL, ox.j) ? z2 : xv1.a(objL, ox.l))) {
                        string = objL.toString();
                    }
                    i4++;
                    z = z2;
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
                i4++;
                z = z2;
            }
            boolean z3 = z;
            e80Var = (e80) e80Var.c();
            if (e80Var == null) {
                break;
            }
            z = z3;
            i2 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(c24.D(sb)) == ',') {
            xv1.e(sb.deleteCharAt(sb.length() - 1), "deleteCharAt(...)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final boolean u() {
        return t(S.get(this), true);
    }

    public final boolean v() {
        return t(S.get(this), false);
    }

    public boolean w() {
        return false;
    }

    public final boolean x() {
        long j = U.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }

    public final void y(long j, e80 e80Var) {
        e80 e80Var2;
        e80 e80Var3;
        while (e80Var.c < j && (e80Var3 = (e80) e80Var.c()) != null) {
            e80Var = e80Var3;
        }
        while (true) {
            if (!e80Var.d() || (e80Var2 = (e80) e80Var.c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
                    dr3 dr3Var = (dr3) atomicReferenceFieldUpdater.get(this);
                    if (dr3Var.c >= e80Var.c) {
                        return;
                    }
                    if (!e80Var.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, dr3Var, e80Var)) {
                            if (dr3Var.f()) {
                                dr3Var.e();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == dr3Var);
                    if (e80Var.f()) {
                        e80Var.e();
                    }
                }
            } else {
                e80Var = e80Var2;
            }
        }
    }

    public final Object z(du1 du1Var, gd0 gd0Var) {
        f40 f40Var = new f40(1, bv2.d(gd0Var));
        f40Var.u();
        f40Var.resumeWith(o56.a(q()));
        Object objT = f40Var.t();
        return objT == tk0.R ? objT : pu4.a;
    }
}
