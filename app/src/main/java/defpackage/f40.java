package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class f40 extends iw0 implements e40, uk0, x25 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater W = AtomicIntegerFieldUpdater.newUpdater(f40.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater X = AtomicReferenceFieldUpdater.newUpdater(f40.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(f40.class, Object.class, "_parentHandle$volatile");
    public final qj0 U;
    public final kk0 V;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public f40(int i, qj0 qj0Var) {
        super(i);
        this.U = qj0Var;
        this.V = qj0Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = p4.a;
    }

    public static Object E(yq2 yq2Var, Object obj, int i, df1 df1Var) {
        if (obj instanceof ie0) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (df1Var != null || (yq2Var instanceof a40)) {
            return new ge0(obj, yq2Var instanceof a40 ? (a40) yq2Var : null, df1Var, (Throwable) null, 16);
        }
        return obj;
    }

    public static void z(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public String A() {
        return "CancellableContinuation";
    }

    public final void B() {
        qj0 qj0Var = this.U;
        Throwable th = null;
        gw0 gw0Var = qj0Var instanceof gw0 ? (gw0) qj0Var : null;
        if (gw0Var != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = gw0.Y;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(gw0Var);
                y11 y11Var = e65.b;
                if (obj != y11Var) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(gw0Var, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(gw0Var) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(gw0Var, y11Var, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(gw0Var) == y11Var);
            }
            if (th == null) {
                return;
            }
            q();
            p(th);
        }
    }

    public final void C(int i, df1 df1Var, Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof yq2)) {
                if (obj2 instanceof k40) {
                    k40 k40Var = (k40) obj2;
                    if (k40.c.compareAndSet(k40Var, 0, 1)) {
                        if (df1Var != null) {
                            n(df1Var, k40Var.a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objE = E((yq2) obj2, obj, i, df1Var);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objE)) {
                    if (!y()) {
                        q();
                    }
                    r(i);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void D(mk0 mk0Var, Object obj) {
        qj0 qj0Var = this.U;
        gw0 gw0Var = qj0Var instanceof gw0 ? (gw0) qj0Var : null;
        C((gw0Var != null ? gw0Var.U : null) == mk0Var ? 4 : this.T, null, obj);
    }

    public final y11 F(Object obj, df1 df1Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof yq2)) {
                return null;
            }
            Object objE = E((yq2) obj2, obj, this.T, df1Var);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objE)) {
                    boolean zY = y();
                    y11 y11Var = s72.b;
                    if (!zY) {
                        q();
                    }
                    return y11Var;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // defpackage.e40
    public final boolean a() {
        return X.get(this) instanceof yq2;
    }

    @Override // defpackage.x25
    public final void b(dr3 dr3Var, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = W;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        x(dr3Var);
    }

    @Override // defpackage.e40
    public final y11 c(Object obj, df1 df1Var) {
        return F(obj, df1Var);
    }

    @Override // defpackage.iw0
    public final void d(Object obj, CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof yq2) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof ie0) {
                return;
            }
            if (!(obj2 instanceof ge0)) {
                cancellationException2 = cancellationException;
                ge0 ge0Var = new ge0(obj2, (a40) null, (df1) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, ge0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            ge0 ge0Var2 = (ge0) obj2;
            if (ge0Var2.e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            ge0 ge0VarA = ge0.a(ge0Var2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, ge0VarA)) {
                    a40 a40Var = ge0Var2.b;
                    if (a40Var != null) {
                        l(a40Var, cancellationException);
                    }
                    df1 df1Var = ge0Var2.c;
                    if (df1Var != null) {
                        n(df1Var, cancellationException);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
            cancellationException2 = cancellationException;
            cancellationException = cancellationException2;
        }
    }

    @Override // defpackage.e40
    public final void e(Object obj, df1 df1Var) {
        C(this.T, df1Var, obj);
    }

    @Override // defpackage.iw0
    public final qj0 f() {
        return this.U;
    }

    @Override // defpackage.iw0
    public final Throwable g(Object obj) {
        Throwable thG = super.g(obj);
        if (thG != null) {
            return thG;
        }
        return null;
    }

    @Override // defpackage.uk0
    public final uk0 getCallerFrame() {
        qj0 qj0Var = this.U;
        if (qj0Var instanceof uk0) {
            return (uk0) qj0Var;
        }
        return null;
    }

    @Override // defpackage.qj0
    public final kk0 getContext() {
        return this.V;
    }

    @Override // defpackage.iw0
    public final Object h(Object obj) {
        return obj instanceof ge0 ? ((ge0) obj).a : obj;
    }

    @Override // defpackage.e40
    public final boolean i() {
        return !(X.get(this) instanceof yq2);
    }

    @Override // defpackage.iw0
    public final Object k() {
        return X.get(this);
    }

    public final void l(a40 a40Var, Throwable th) {
        try {
            a40Var.b(th);
        } catch (Throwable th2) {
            d86.b(this.V, new ke0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    @Override // defpackage.e40
    public final void m(Object obj) {
        r(this.T);
    }

    public final void n(df1 df1Var, Throwable th) {
        try {
            df1Var.invoke(th);
        } catch (Throwable th2) {
            d86.b(this.V, new ke0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void o(dr3 dr3Var, Throwable th) {
        kk0 kk0Var = this.V;
        int i = W.get(this) & 536870911;
        if (i == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            dr3Var.h(i, kk0Var);
        } catch (Throwable th2) {
            d86.b(kk0Var, new ke0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final boolean p(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof yq2)) {
                return false;
            }
            k40 k40Var = new k40(this, th, (obj instanceof a40) || (obj instanceof dr3));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, k40Var)) {
                    yq2 yq2Var = (yq2) obj;
                    if (yq2Var instanceof a40) {
                        l((a40) obj, th);
                    } else if (yq2Var instanceof dr3) {
                        o((dr3) obj, th);
                    }
                    if (!y()) {
                        q();
                    }
                    r(this.T);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final void q() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
        ow0 ow0Var = (ow0) atomicReferenceFieldUpdater.get(this);
        if (ow0Var == null) {
            return;
        }
        ow0Var.e();
        atomicReferenceFieldUpdater.set(this, wq2.R);
    }

    public final void r(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = W;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z = i == 4;
                qj0 qj0Var = this.U;
                if (!z && (qj0Var instanceof gw0)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.T;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        gw0 gw0Var = (gw0) qj0Var;
                        mk0 mk0Var = gw0Var.U;
                        kk0 context = gw0Var.V.getContext();
                        if (mk0Var.V()) {
                            mk0Var.T(context, this);
                            return;
                        }
                        m51 m51VarA = xa4.a();
                        if (m51VarA.T >= 4294967296L) {
                            m51VarA.Y(this);
                            return;
                        }
                        m51VarA.a0(true);
                        try {
                            i96.a(this, qj0Var, true);
                            do {
                            } while (m51VarA.c0());
                        } catch (Throwable th) {
                            try {
                                j(th, null);
                            } finally {
                                m51VarA.X(true);
                            }
                        }
                        return;
                    }
                }
                i96.a(this, qj0Var, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    @Override // defpackage.qj0
    public final void resumeWith(Object obj) {
        Throwable thA = em3.a(obj);
        if (thA != null) {
            obj = new ie0(false, thA);
        }
        C(this.T, null, obj);
    }

    public Throwable s(nx1 nx1Var) {
        return nx1Var.n();
    }

    public final Object t() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        dx1 dx1Var;
        boolean zY = y();
        do {
            atomicIntegerFieldUpdater = W;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zY) {
                    B();
                }
                Object obj = X.get(this);
                if (obj instanceof ie0) {
                    throw ((ie0) obj).a;
                }
                int i3 = this.T;
                if ((i3 != 1 && i3 != 2) || (dx1Var = (dx1) this.V.K(df6.Y)) == null || dx1Var.a()) {
                    return h(obj);
                }
                CancellationException cancellationExceptionN = dx1Var.n();
                d(obj, cancellationExceptionN);
                throw cancellationExceptionN;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (((ow0) Y.get(this)) == null) {
            v();
        }
        if (zY) {
            B();
        }
        return tk0.R;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(A());
        sb.append('(');
        sb.append(sn0.d(this.U));
        sb.append("){");
        Object obj = X.get(this);
        if (obj instanceof yq2) {
            str = "Active";
        } else {
            str = obj instanceof k40 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(sn0.b(this));
        return sb.toString();
    }

    public final void u() {
        ow0 ow0VarV = v();
        if (ow0VarV != null && i()) {
            ow0VarV.e();
            Y.set(this, wq2.R);
        }
    }

    public final ow0 v() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        dx1 dx1Var = (dx1) this.V.K(df6.Y);
        if (dx1Var == null) {
            return null;
        }
        ow0 ow0VarD = qw4.d(dx1Var, new z80(this), 2);
        do {
            atomicReferenceFieldUpdater = Y;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, ow0VarD)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return ow0VarD;
    }

    public final void w(df1 df1Var) {
        x(new z30(df1Var));
    }

    public final void x(yq2 yq2Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = X;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof p4) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, yq2Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            boolean z = true;
            if (obj instanceof a40 ? true : obj instanceof dr3) {
                z(yq2Var, obj);
                throw null;
            }
            if (obj instanceof ie0) {
                ie0 ie0Var = (ie0) obj;
                if (!ie0.b.compareAndSet(ie0Var, 0, 1)) {
                    z(yq2Var, obj);
                    throw null;
                }
                if (obj instanceof k40) {
                    Throwable th = ie0Var.a;
                    if (yq2Var instanceof a40) {
                        l((a40) yq2Var, th);
                        return;
                    } else {
                        xv1.d(yq2Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        o((dr3) yq2Var, th);
                        return;
                    }
                }
                return;
            }
            if (obj instanceof ge0) {
                ge0 ge0Var = (ge0) obj;
                if (ge0Var.b != null) {
                    z(yq2Var, obj);
                    throw null;
                }
                if (yq2Var instanceof dr3) {
                    return;
                }
                xv1.d(yq2Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                a40 a40Var = (a40) yq2Var;
                Throwable th2 = ge0Var.e;
                if (th2 != null) {
                    l(a40Var, th2);
                    return;
                }
                ge0 ge0VarA = ge0.a(ge0Var, a40Var, null, 29);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ge0VarA)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    return;
                }
            } else {
                if (yq2Var instanceof dr3) {
                    return;
                }
                xv1.d(yq2Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                ge0 ge0Var2 = new ge0(obj, (a40) yq2Var, (df1) null, (Throwable) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ge0Var2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    return;
                }
            }
        }
    }

    public final boolean y() {
        if (this.T != 2) {
            return false;
        }
        qj0 qj0Var = this.U;
        xv1.d(qj0Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return gw0.Y.get((gw0) qj0Var) != null;
    }
}
