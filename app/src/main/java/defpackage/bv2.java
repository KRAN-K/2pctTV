package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bv2 {
    public static final y11 a = new y11("CLOSED", 4);

    /* JADX WARN: Multi-variable type inference failed */
    public static qj0 a(qj0 qj0Var, qj0 qj0Var2, rf1 rf1Var) {
        xv1.f(rf1Var, "<this>");
        if (rf1Var instanceof nr) {
            return ((nr) rf1Var).create(qj0Var, qj0Var2);
        }
        kk0 context = qj0Var2.getContext();
        return context == h21.R ? new yv1(qj0Var2, qj0Var, rf1Var) : new zv1(qj0Var2, context, rf1Var, qj0Var);
    }

    public static final Object b(dr3 dr3Var, long j, rf1 rf1Var) {
        while (true) {
            if (dr3Var.c >= j && !dr3Var.d()) {
                return dr3Var;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = cg0.a;
            Object obj = atomicReferenceFieldUpdater.get(dr3Var);
            y11 y11Var = a;
            if (obj == y11Var) {
                return y11Var;
            }
            dr3 dr3Var2 = (dr3) ((cg0) obj);
            if (dr3Var2 == null) {
                dr3Var2 = (dr3) rf1Var.invoke(Long.valueOf(dr3Var.c + 1), dr3Var);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(dr3Var, null, dr3Var2)) {
                        if (dr3Var.d()) {
                            dr3Var.e();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(dr3Var) == null);
            }
            dr3Var = dr3Var2;
        }
    }

    public static void c() {
        tk0 tk0Var = tk0.R;
    }

    public static qj0 d(qj0 qj0Var) {
        qj0<Object> qj0VarIntercepted;
        xv1.f(qj0Var, "<this>");
        sj0 sj0Var = qj0Var instanceof sj0 ? (sj0) qj0Var : null;
        return (sj0Var == null || (qj0VarIntercepted = sj0Var.intercepted()) == null) ? qj0Var : qj0VarIntercepted;
    }

    public static Object e(rf1 rf1Var, b0 b0Var, b0 b0Var2) {
        xv1.f(rf1Var, "<this>");
        kk0 context = b0Var2.getContext();
        Object aw1Var = context == h21.R ? new aw1(b0Var2) : new bw1(b0Var2, context);
        ft4.b(2, rf1Var);
        return rf1Var.invoke(b0Var, aw1Var);
    }

    public static int f(int i, int i2) {
        if (i2 < 0) {
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            int iHighestOneBit = Integer.highestOneBit(i2 - 1);
            i3 = iHighestOneBit + iHighestOneBit;
        }
        if (i3 < 0) {
            return Integer.MAX_VALUE;
        }
        return i3;
    }
}
