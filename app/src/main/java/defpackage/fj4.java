package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fj4 {
    public static final String c;
    public static final String d;
    public final aj4 a;
    public final st1 b;

    static {
        int i = lw4.a;
        c = Integer.toString(0, 36);
        d = Integer.toString(1, 36);
    }

    public fj4(aj4 aj4Var, int i) {
        this(aj4Var, st1.q(Integer.valueOf(i)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fj4.class == obj.getClass()) {
            fj4 fj4Var = (fj4) obj;
            if (this.a.equals(fj4Var.a) && this.b.equals(fj4Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public fj4(aj4 aj4Var, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= aj4Var.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = aj4Var;
        this.b = st1.m(list);
    }
}
