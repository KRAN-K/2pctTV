package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class n72 implements j83 {
    public final o72 a;
    public int b;
    public Class c;

    public n72(o72 o72Var) {
        this.a = o72Var;
    }

    @Override // defpackage.j83
    public final void a() {
        this.a.V0(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n72) {
            n72 n72Var = (n72) obj;
            if (this.b == n72Var.b && this.c == n72Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 31;
        Class cls = this.c;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.b + "array=" + this.c + '}';
    }
}
