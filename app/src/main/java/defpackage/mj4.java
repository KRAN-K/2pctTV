package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mj4 {
    public static final mj4 b;
    public static final String c;
    public final st1 a;

    static {
        qt1 qt1Var = st1.S;
        b = new mj4(dj3.V);
        int i = lw4.a;
        c = Integer.toString(0, 36);
    }

    public mj4(dj3 dj3Var) {
        this.a = st1.m(dj3Var);
    }

    public final boolean a(int i) {
        int i2 = 0;
        while (true) {
            st1 st1Var = this.a;
            if (i2 >= st1Var.size()) {
                return false;
            }
            lj4 lj4Var = (lj4) st1Var.get(i2);
            if (lj4Var.b() && lj4Var.b.c == i) {
                return true;
            }
            i2++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mj4.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((mj4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
