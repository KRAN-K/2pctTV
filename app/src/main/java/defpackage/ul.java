package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ul extends f51 {
    public final Integer a;
    public final Object b;
    public final ra3 c;

    public ul(Integer num, Object obj, ra3 ra3Var) {
        this.a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.b = obj;
        this.c = ra3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f51) {
            f51 f51Var = (f51) obj;
            Integer num = this.a;
            if (num != null ? num.equals(((ul) f51Var).a) : ((ul) f51Var).a == null) {
                ul ulVar = (ul) f51Var;
                if (this.b.equals(ulVar.b) && this.c.equals(ulVar.c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + "}";
    }
}
