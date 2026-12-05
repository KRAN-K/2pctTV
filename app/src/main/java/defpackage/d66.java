package defpackage;

import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class d66 {
    public static final f40 a(qj0 qj0Var) {
        f40 f40Var;
        f40 f40Var2;
        if (!(qj0Var instanceof gw0)) {
            return new f40(1, qj0Var);
        }
        gw0 gw0Var = (gw0) qj0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = gw0.Y;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(gw0Var);
            f40Var = null;
            y11 y11Var = e65.b;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gw0Var, y11Var);
                f40Var2 = null;
                break;
            }
            if (obj instanceof f40) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(gw0Var, obj, y11Var)) {
                        f40Var2 = (f40) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(gw0Var) == obj);
            } else if (obj != y11Var && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (f40Var2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f40.X;
            Object obj2 = atomicReferenceFieldUpdater2.get(f40Var2);
            if (!(obj2 instanceof ge0) || ((ge0) obj2).d == null) {
                f40.W.set(f40Var2, 536870911);
                atomicReferenceFieldUpdater2.set(f40Var2, p4.a);
                f40Var = f40Var2;
            } else {
                f40Var2.q();
            }
            if (f40Var != null) {
                return f40Var;
            }
        }
        return new f40(2, qj0Var);
    }

    public static final Bundle b(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        throw new IllegalArgumentException(cd2.p("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }
}
