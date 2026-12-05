package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x51 implements zs4, Cloneable {
    public static final x51 T;
    public List R;
    public List S;

    static {
        x51 x51Var = new x51();
        List list = Collections.EMPTY_LIST;
        x51Var.R = list;
        x51Var.S = list;
        T = x51Var;
    }

    public static boolean c(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || (cls.getModifiers() & 8) != 0) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    @Override // defpackage.zs4
    public final ys4 a(jj jjVar, gt4 gt4Var) {
        boolean z;
        boolean z2;
        boolean zC = c(gt4Var.getRawType());
        if (zC) {
            z = true;
        } else {
            b(true);
            z = false;
        }
        if (zC) {
            z2 = true;
        } else {
            b(false);
            z2 = false;
        }
        if (z || z2) {
            return new w51(this, z2, z, jjVar, gt4Var);
        }
        return null;
    }

    public final void b(boolean z) {
        Iterator it = (z ? this.R : this.S).iterator();
        if (it.hasNext()) {
            throw cd2.k(it);
        }
    }

    public final Object clone() {
        try {
            return (x51) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
