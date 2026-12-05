package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r12 {
    public final String a;
    public final String b;

    public r12(String str, String str2) {
        xv1.f(str, "code");
        xv1.f(str2, "label");
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r12)) {
            return false;
        }
        r12 r12Var = (r12) obj;
        return xv1.a(this.a, r12Var.a) && xv1.a(this.b, r12Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return cd2.B("Item(code=", this.a, ", label=", this.b, ")");
    }
}
