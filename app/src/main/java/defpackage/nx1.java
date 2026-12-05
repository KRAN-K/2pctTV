package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class nx1 implements dx1, hx2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater R = AtomicReferenceFieldUpdater.newUpdater(nx1.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater S = AtomicReferenceFieldUpdater.newUpdater(nx1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public nx1(boolean z) {
        this._state$volatile = z ? ki5.g : ki5.f;
    }

    public static b90 U(n62 n62Var) {
        while (n62Var.j()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n62.S;
            n62 n62VarF = n62Var.f();
            if (n62VarF == null) {
                Object obj = atomicReferenceFieldUpdater.get(n62Var);
                while (true) {
                    n62Var = (n62) obj;
                    if (!n62Var.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(n62Var);
                }
            } else {
                n62Var = n62VarF;
            }
        }
        while (true) {
            n62Var = n62Var.i();
            if (!n62Var.j()) {
                if (n62Var instanceof b90) {
                    return (b90) n62Var;
                }
                if (n62Var instanceof tq2) {
                    return null;
                }
            }
        }
    }

    public static String a0(Object obj) {
        if (!(obj instanceof lx1)) {
            if (obj instanceof yt1) {
                return ((yt1) obj).a() ? "Active" : "New";
            }
            return obj instanceof ie0 ? "Cancelled" : "Completed";
        }
        lx1 lx1Var = (lx1) obj;
        if (lx1Var.e()) {
            return "Cancelling";
        }
        return lx1Var.f() ? "Completing" : "Active";
    }

    public boolean A(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return u(th) && F();
    }

    public final void B(yt1 yt1Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
        a90 a90Var = (a90) atomicReferenceFieldUpdater.get(this);
        if (a90Var != null) {
            a90Var.e();
            atomicReferenceFieldUpdater.set(this, wq2.R);
        }
        ke0 ke0Var = null;
        ie0 ie0Var = obj instanceof ie0 ? (ie0) obj : null;
        Throwable th = ie0Var != null ? ie0Var.a : null;
        if (yt1Var instanceof ix1) {
            try {
                ((ix1) yt1Var).b(th);
                return;
            } catch (Throwable th2) {
                N(new ke0("Exception in completion handler " + yt1Var + " for " + this, th2));
                return;
            }
        }
        tq2 tq2VarD = yt1Var.d();
        if (tq2VarD != null) {
            Object objH = tq2VarD.h();
            xv1.d(objH, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (n62 n62VarI = (n62) objH; !n62VarI.equals(tq2VarD); n62VarI = n62VarI.i()) {
                if (n62VarI instanceof ix1) {
                    ix1 ix1Var = (ix1) n62VarI;
                    try {
                        ix1Var.b(th);
                    } catch (Throwable th3) {
                        if (ke0Var != null) {
                            pa6.a(ke0Var, th3);
                        } else {
                            ke0Var = new ke0("Exception in completion handler " + ix1Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (ke0Var != null) {
                N(ke0Var);
            }
        }
    }

    public final Throwable C(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        nx1 nx1Var = (nx1) ((hx2) obj);
        Object objI = nx1Var.I();
        if (objI instanceof lx1) {
            thC = ((lx1) objI).c();
        } else if (objI instanceof ie0) {
            thC = ((ie0) objI).a;
        } else {
            if (objI instanceof yt1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objI).toString());
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new ex1("Parent job is ".concat(a0(objI)), thC, nx1Var) : cancellationException;
    }

    public final Object D(lx1 lx1Var, Object obj) {
        Throwable thE;
        ie0 ie0Var = obj instanceof ie0 ? (ie0) obj : null;
        Throwable th = ie0Var != null ? ie0Var.a : null;
        synchronized (lx1Var) {
            lx1Var.e();
            ArrayList arrayListG = lx1Var.g(th);
            thE = E(lx1Var, arrayListG);
            if (thE != null && arrayListG.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                int size = arrayListG.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayListG.get(i);
                    i++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != thE && th2 != thE && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        pa6.a(thE, th2);
                    }
                }
            }
        }
        if (thE != null && thE != th) {
            obj = new ie0(false, thE);
        }
        if (thE != null && (x(thE) || M(thE))) {
            xv1.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ie0.b.compareAndSet((ie0) obj, 0, 1);
        }
        W(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R;
        Object zt1Var = obj instanceof yt1 ? new zt1((yt1) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, lx1Var, zt1Var) && atomicReferenceFieldUpdater.get(this) == lx1Var) {
        }
        B(lx1Var, obj);
        return obj;
    }

    public final Throwable E(lx1 lx1Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (lx1Var.e()) {
                return new ex1(y(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (((Throwable) obj) instanceof CancellationException);
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof tb4) {
            int size2 = arrayList.size();
            while (i < size2) {
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof tb4)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean F() {
        return true;
    }

    public boolean G() {
        return this instanceof ce0;
    }

    public final tq2 H(yt1 yt1Var) {
        tq2 tq2VarD = yt1Var.d();
        if (tq2VarD != null) {
            return tq2VarD;
        }
        if (yt1Var instanceof f21) {
            return new tq2();
        }
        if (yt1Var instanceof ix1) {
            Y((ix1) yt1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + yt1Var).toString());
    }

    public final Object I() {
        while (true) {
            Object obj = R.get(this);
            if (!(obj instanceof zu2)) {
                return obj;
            }
            ((zu2) obj).a(this);
        }
    }

    @Override // defpackage.kk0
    public final kk0 J(kk0 kk0Var) {
        return y76.c(this, kk0Var);
    }

    @Override // defpackage.kk0
    public final ik0 K(jk0 jk0Var) {
        xv1.f(jk0Var, "key");
        if (xv1.a(df6.Y, jk0Var)) {
            return this;
        }
        return null;
    }

    public boolean M(Throwable th) {
        return false;
    }

    public final void O(dx1 dx1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
        wq2 wq2Var = wq2.R;
        if (dx1Var == null) {
            atomicReferenceFieldUpdater.set(this, wq2Var);
            return;
        }
        dx1Var.start();
        a90 a90VarK = dx1Var.k(this);
        atomicReferenceFieldUpdater.set(this, a90VarK);
        if (i()) {
            a90VarK.e();
            atomicReferenceFieldUpdater.set(this, wq2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:98:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00c0 A[EDGE_INSN: B:99:0x00c0->B:78:0x00c0 BREAK  A[LOOP:0: B:18:0x0028->B:108:0x0028], SYNTHETIC] */
    public final ow0 P(boolean z, boolean z2, sv1 sv1Var) {
        ix1 pw0Var;
        Throwable thC;
        if (z) {
            pw0Var = sv1Var instanceof fx1 ? (fx1) sv1Var : null;
            if (pw0Var == null) {
                pw0Var = new hw1(sv1Var);
            }
        } else {
            pw0Var = sv1Var instanceof ix1 ? (ix1) sv1Var : null;
            if (pw0Var == null) {
                pw0Var = new pw0(sv1Var, 1);
            }
        }
        pw0Var.U = this;
        loop0: while (true) {
            Object objI = I();
            if (objI instanceof f21) {
                f21 f21Var = (f21) objI;
                if (f21Var.R) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R;
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, objI, pw0Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != objI) {
                        }
                    }
                    break loop0;
                }
                tq2 tq2Var = new tq2();
                yt1 xt1Var = f21Var.R ? tq2Var : new xt1(tq2Var);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = R;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, f21Var, xt1Var) && atomicReferenceFieldUpdater2.get(this) == f21Var) {
                }
            } else {
                if (!(objI instanceof yt1)) {
                    if (z2) {
                        ie0 ie0Var = objI instanceof ie0 ? (ie0) objI : null;
                        sv1Var.b(ie0Var != null ? ie0Var.a : null);
                    }
                    return wq2.R;
                }
                yt1 yt1Var = (yt1) objI;
                tq2 tq2VarD = yt1Var.d();
                if (tq2VarD == null) {
                    Y((ix1) objI);
                } else {
                    ow0 ow0Var = wq2.R;
                    if (z && (objI instanceof lx1)) {
                        synchronized (objI) {
                            try {
                                thC = ((lx1) objI).c();
                                if (thC == null || ((sv1Var instanceof b90) && !((lx1) objI).f())) {
                                    if (o((yt1) objI, tq2VarD, pw0Var)) {
                                        if (thC == null) {
                                            return pw0Var;
                                        }
                                        ow0Var = pw0Var;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thC != null) {
                            if (z2) {
                                sv1Var.b(thC);
                            }
                            return ow0Var;
                        }
                        if (o(yt1Var, tq2VarD, pw0Var)) {
                            break;
                            break;
                        }
                    } else {
                        thC = null;
                        if (thC != null) {
                            if (z2) {
                                sv1Var.b(thC);
                            }
                            return ow0Var;
                        }
                        if (o(yt1Var, tq2VarD, pw0Var)) {
                            break;
                        }
                    }
                }
            }
        }
        return pw0Var;
    }

    @Override // defpackage.dx1
    public final Object Q(sj0 sj0Var) {
        Object objI;
        pu4 pu4Var;
        do {
            objI = I();
            boolean z = objI instanceof yt1;
            pu4Var = pu4.a;
            if (!z) {
                qw4.b(sj0Var.getContext());
                return pu4Var;
            }
        } while (Z(objI) < 0);
        f40 f40Var = new f40(1, bv2.d(sj0Var));
        f40Var.u();
        f40Var.x(new z30(qw4.d(this, new pw0(f40Var, 3), 3), 2));
        Object objT = f40Var.t();
        tk0 tk0Var = tk0.R;
        if (objT != tk0Var) {
            objT = pu4Var;
        }
        return objT == tk0Var ? objT : pu4Var;
    }

    public boolean R() {
        return this instanceof ou;
    }

    public final Object S(Object obj) {
        Object objB0;
        do {
            objB0 = b0(I(), obj);
            if (objB0 == ki5.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ie0 ie0Var = obj instanceof ie0 ? (ie0) obj : null;
                throw new IllegalStateException(str, ie0Var != null ? ie0Var.a : null);
            }
        } while (objB0 == ki5.c);
        return objB0;
    }

    public String T() {
        return getClass().getSimpleName();
    }

    public final void V(tq2 tq2Var, Throwable th) {
        Object objH = tq2Var.h();
        xv1.d(objH, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        ke0 ke0Var = null;
        for (n62 n62VarI = (n62) objH; !n62VarI.equals(tq2Var); n62VarI = n62VarI.i()) {
            if (n62VarI instanceof fx1) {
                ix1 ix1Var = (ix1) n62VarI;
                try {
                    ix1Var.b(th);
                } catch (Throwable th2) {
                    if (ke0Var != null) {
                        pa6.a(ke0Var, th2);
                    } else {
                        ke0Var = new ke0("Exception in completion handler " + ix1Var + " for " + this, th2);
                    }
                }
            }
        }
        if (ke0Var != null) {
            N(ke0Var);
        }
        x(th);
    }

    public final void Y(ix1 ix1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        tq2 tq2Var = new tq2();
        ix1Var.getClass();
        n62.S.set(tq2Var, ix1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = n62.R;
        atomicReferenceFieldUpdater2.set(tq2Var, ix1Var);
        loop0: while (ix1Var.h() == ix1Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(ix1Var, ix1Var, tq2Var)) {
                    tq2Var.g(ix1Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(ix1Var) == ix1Var);
        }
        n62 n62VarI = ix1Var.i();
        do {
            atomicReferenceFieldUpdater = R;
            if (atomicReferenceFieldUpdater.compareAndSet(this, ix1Var, n62VarI)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == ix1Var);
    }

    public final int Z(Object obj) {
        boolean z = obj instanceof f21;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R;
        if (z) {
            if (((f21) obj).R) {
                return 0;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ki5.g)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            X();
            return 1;
        }
        if (!(obj instanceof xt1)) {
            return 0;
        }
        tq2 tq2Var = ((xt1) obj).R;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, tq2Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        X();
        return 1;
    }

    @Override // defpackage.dx1
    public boolean a() {
        Object objI = I();
        return (objI instanceof yt1) && ((yt1) objI).a();
    }

    public final Object b0(Object obj, Object obj2) {
        if (!(obj instanceof yt1)) {
            return ki5.a;
        }
        if (((obj instanceof f21) || (obj instanceof ix1)) && !(obj instanceof b90) && !(obj2 instanceof ie0)) {
            yt1 yt1Var = (yt1) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R;
            Object zt1Var = obj2 instanceof yt1 ? new zt1((yt1) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, yt1Var, zt1Var)) {
                if (atomicReferenceFieldUpdater.get(this) != yt1Var) {
                    return ki5.c;
                }
            }
            W(obj2);
            B(yt1Var, obj2);
            return obj2;
        }
        yt1 yt1Var2 = (yt1) obj;
        tq2 tq2VarH = H(yt1Var2);
        if (tq2VarH == null) {
            return ki5.c;
        }
        b90 b90VarU = null;
        lx1 lx1Var = yt1Var2 instanceof lx1 ? (lx1) yt1Var2 : null;
        if (lx1Var == null) {
            lx1Var = new lx1(tq2VarH, null);
        }
        synchronized (lx1Var) {
            if (lx1Var.f()) {
                return ki5.a;
            }
            lx1.S.set(lx1Var, 1);
            if (lx1Var != yt1Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = R;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, yt1Var2, lx1Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != yt1Var2) {
                        return ki5.c;
                    }
                }
            }
            boolean zE = lx1Var.e();
            ie0 ie0Var = obj2 instanceof ie0 ? (ie0) obj2 : null;
            if (ie0Var != null) {
                lx1Var.b(ie0Var.a);
            }
            Throwable thC = lx1Var.c();
            if (zE) {
                thC = null;
            }
            if (thC != null) {
                V(tq2VarH, thC);
            }
            b90 b90Var = yt1Var2 instanceof b90 ? (b90) yt1Var2 : null;
            if (b90Var == null) {
                tq2 tq2VarD = yt1Var2.d();
                if (tq2VarD != null) {
                    b90VarU = U(tq2VarD);
                }
            } else {
                b90VarU = b90Var;
            }
            if (b90VarU != null) {
                while (qw4.d(b90VarU.V, new kx1(this, lx1Var, b90VarU, obj2), 1) == wq2.R) {
                    b90VarU = U(b90VarU);
                    if (b90VarU == null) {
                    }
                }
                return ki5.b;
            }
            return D(lx1Var, obj2);
        }
    }

    @Override // defpackage.dx1, defpackage.ng3
    public void d(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new ex1(y(), null, this);
        }
        w(cancellationException);
    }

    @Override // defpackage.ik0
    public final jk0 getKey() {
        return df6.Y;
    }

    public final boolean i() {
        return !(I() instanceof yt1);
    }

    @Override // defpackage.dx1
    public final a90 k(nx1 nx1Var) {
        ow0 ow0VarD = qw4.d(this, new b90(nx1Var), 2);
        xv1.d(ow0VarD, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (a90) ow0VarD;
    }

    @Override // defpackage.dx1
    public final CancellationException n() {
        CancellationException cancellationException;
        Object objI = I();
        if (!(objI instanceof lx1)) {
            if (objI instanceof yt1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objI instanceof ie0)) {
                return new ex1(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((ie0) objI).a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new ex1(y(), th, this) : cancellationException;
        }
        Throwable thC = ((lx1) objI).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = y();
        }
        return new ex1(strConcat, thC, this);
    }

    public final boolean o(yt1 yt1Var, tq2 tq2Var, ix1 ix1Var) {
        n62 n62VarF;
        mx1 mx1Var = new mx1(ix1Var, this, yt1Var);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n62.S;
            n62VarF = tq2Var.f();
            if (n62VarF == null) {
                Object obj = atomicReferenceFieldUpdater.get(tq2Var);
                while (true) {
                    n62VarF = (n62) obj;
                    if (!n62VarF.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(n62VarF);
                }
            }
            n62.S.set(ix1Var, n62VarF);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = n62.R;
            atomicReferenceFieldUpdater2.set(ix1Var, tq2Var);
            mx1Var.c = tq2Var;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(n62VarF, tq2Var, mx1Var)) {
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(n62VarF) == tq2Var);
        }
        return mx1Var.a(n62VarF) == null;
    }

    @Override // defpackage.kk0
    public final Object q(Object obj, rf1 rf1Var) {
        return rf1Var.invoke(obj, this);
    }

    @Override // defpackage.kk0
    public final kk0 r(jk0 jk0Var) {
        return y76.b(this, jk0Var);
    }

    public void s(Object obj) {
        p(obj);
    }

    @Override // defpackage.dx1
    public final boolean start() {
        int iZ;
        do {
            iZ = Z(I());
            if (iZ == 0) {
                return false;
            }
        } while (iZ != 1);
        return true;
    }

    public final Object t(qj0 qj0Var) throws Throwable {
        Object objI;
        do {
            objI = I();
            if (!(objI instanceof yt1)) {
                if (objI instanceof ie0) {
                    throw ((ie0) objI).a;
                }
                return ki5.c(objI);
            }
        } while (Z(objI) < 0);
        jx1 jx1Var = new jx1(bv2.d(qj0Var), this);
        jx1Var.u();
        int i = 2;
        jx1Var.x(new z30(qw4.d(this, new pw0(jx1Var, i), 3), i));
        Object objT = jx1Var.t();
        tk0 tk0Var = tk0.R;
        return objT;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(T() + '{' + a0(I()) + '}');
        sb.append('@');
        sb.append(sn0.b(this));
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r0
  0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v12 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x0049, B:29:0x005b, B:34:0x0063, B:36:0x006c, B:37:0x0070), top: B:81:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[Catch: all -> 0x0061, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x0049, B:29:0x005b, B:34:0x0063, B:36:0x006c, B:37:0x0070), top: B:81:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x006c A[Catch: all -> 0x0061, TryCatch #0 {, blocks: (B:24:0x0049, B:29:0x005b, B:34:0x0063, B:36:0x006c, B:37:0x0070), top: B:81:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0102  */
    /* JADX WARN: Code duplicated, block: B:81:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:? A[LOOP:2: B:56:0x00b0->B:98:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003e, please report this as an issue */
    public final boolean u(Object obj) {
        Throwable thC;
        Object objI;
        boolean z;
        Throwable thC2;
        y11 y11Var;
        yt1 yt1Var;
        tq2 tq2VarH;
        lx1 lx1Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objB0;
        Object objB1 = ki5.a;
        if (G()) {
            do {
                Object objI2 = I();
                if (!(objI2 instanceof yt1) || ((objI2 instanceof lx1) && ((lx1) objI2).f())) {
                    objB1 = ki5.a;
                    break;
                }
                objB1 = b0(objI2, new ie0(false, C(obj)));
            } while (objB1 == ki5.c);
            if (objB1 != ki5.b) {
                if (objB1 == ki5.a) {
                    thC = null;
                    loop1: while (true) {
                        objI = I();
                        if (objI instanceof lx1) {
                            synchronized (objI) {
                                if (lx1.U.get((lx1) objI) == ki5.e) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    y11Var = ki5.d;
                                } else {
                                    boolean zE = ((lx1) objI).e();
                                    if (thC == null) {
                                        thC = C(obj);
                                    }
                                    ((lx1) objI).b(thC);
                                    thC2 = zE ? null : ((lx1) objI).c();
                                    if (thC2 != null) {
                                        V(((lx1) objI).R, thC2);
                                    }
                                    y11Var = ki5.a;
                                }
                            }
                        } else if (objI instanceof yt1) {
                            if (thC == null) {
                                thC = C(obj);
                            }
                            yt1Var = (yt1) objI;
                            if (yt1Var.a()) {
                                tq2VarH = H(yt1Var);
                                if (tq2VarH == null) {
                                    continue;
                                } else {
                                    lx1Var = new lx1(tq2VarH, thC);
                                    atomicReferenceFieldUpdater = R;
                                    while (true) {
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, yt1Var, lx1Var)) {
                                            V(tq2VarH, thC);
                                            y11Var = ki5.a;
                                        } else if (atomicReferenceFieldUpdater.get(this) != yt1Var) {
                                        }
                                    }
                                }
                            } else {
                                objB0 = b0(objI, new ie0(false, thC));
                                if (objB0 != ki5.a) {
                                    throw new IllegalStateException(("Cannot happen in " + objI).toString());
                                }
                                if (objB0 != ki5.c) {
                                    objB1 = objB0;
                                    break;
                                }
                            }
                        } else {
                            y11Var = ki5.d;
                        }
                        objB1 = y11Var;
                        break;
                    }
                }
                if (objB1 != ki5.a && objB1 != ki5.b) {
                    if (objB1 == ki5.d) {
                        return false;
                    }
                    p(objB1);
                    return true;
                }
            }
        } else {
            if (objB1 == ki5.a) {
                thC = null;
                loop1: while (true) {
                    objI = I();
                    if (objI instanceof lx1) {
                        synchronized (objI) {
                            if (lx1.U.get((lx1) objI) == ki5.e) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                y11Var = ki5.d;
                            } else {
                                boolean zE2 = ((lx1) objI).e();
                                if (thC == null) {
                                    thC = C(obj);
                                }
                                ((lx1) objI).b(thC);
                                if (zE2) {
                                }
                                if (thC2 != null) {
                                    V(((lx1) objI).R, thC2);
                                }
                                y11Var = ki5.a;
                            }
                        }
                    } else if (objI instanceof yt1) {
                        if (thC == null) {
                            thC = C(obj);
                        }
                        yt1Var = (yt1) objI;
                        if (yt1Var.a()) {
                            tq2VarH = H(yt1Var);
                            if (tq2VarH == null) {
                                continue;
                            } else {
                                lx1Var = new lx1(tq2VarH, thC);
                                atomicReferenceFieldUpdater = R;
                                while (true) {
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, yt1Var, lx1Var)) {
                                        V(tq2VarH, thC);
                                        y11Var = ki5.a;
                                    } else if (atomicReferenceFieldUpdater.get(this) != yt1Var) {
                                    }
                                }
                            }
                        } else {
                            objB0 = b0(objI, new ie0(false, thC));
                            if (objB0 != ki5.a) {
                                throw new IllegalStateException(("Cannot happen in " + objI).toString());
                            }
                            if (objB0 != ki5.c) {
                                objB1 = objB0;
                                break;
                            }
                        }
                    } else {
                        y11Var = ki5.d;
                    }
                    objB1 = y11Var;
                    break;
                }
            }
            if (objB1 != ki5.a) {
                if (objB1 == ki5.d) {
                    return false;
                }
                p(objB1);
                return true;
            }
        }
        return true;
    }

    @Override // defpackage.dx1
    public final ow0 v(boolean z, boolean z2, n nVar) {
        return P(z, z2, new rv1(nVar));
    }

    public void w(CancellationException cancellationException) {
        u(cancellationException);
    }

    public final boolean x(Throwable th) {
        if (R()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        a90 a90Var = (a90) S.get(this);
        if (a90Var == null || a90Var == wq2.R) {
            return z;
        }
        return a90Var.c(th) || z;
    }

    public String y() {
        return "Job was cancelled";
    }

    public void X() {
    }

    public void N(ke0 ke0Var) {
        throw ke0Var;
    }

    public void W(Object obj) {
    }

    public void p(Object obj) {
    }
}
