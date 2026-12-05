package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rf3 {
    public static final rf3 c;
    public final qf3 a;
    public final qf3 b;

    static {
        qf3 qf3Var = new qf3(-1, -1, -1);
        c = new rf3(qf3Var, qf3Var);
    }

    public rf3(qf3 qf3Var, qf3 qf3Var2) {
        this.a = qf3Var;
        this.b = qf3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rf3.class != obj.getClass()) {
            return false;
        }
        rf3 rf3Var = (rf3) obj;
        if (this.a.equals(rf3Var.a)) {
            return this.b.equals(rf3Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public final String toString() {
        return this.a + "-" + this.b;
    }
}
