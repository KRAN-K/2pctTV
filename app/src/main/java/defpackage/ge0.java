package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ge0 {
    public final Object a;
    public final a40 b;
    public final df1 c;
    public final Object d;
    public final Throwable e;

    public ge0(Object obj, a40 a40Var, df1 df1Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = a40Var;
        this.c = df1Var;
        this.d = obj2;
        this.e = th;
    }

    public static ge0 a(ge0 ge0Var, a40 a40Var, Throwable th, int i) {
        Object obj = ge0Var.a;
        if ((i & 2) != 0) {
            a40Var = ge0Var.b;
        }
        a40 a40Var2 = a40Var;
        df1 df1Var = ge0Var.c;
        Object obj2 = ge0Var.d;
        if ((i & 16) != 0) {
            th = ge0Var.e;
        }
        return new ge0(obj, a40Var2, df1Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ge0)) {
            return false;
        }
        ge0 ge0Var = (ge0) obj;
        return xv1.a(this.a, ge0Var.a) && xv1.a(this.b, ge0Var.b) && xv1.a(this.c, ge0Var.c) && xv1.a(this.d, ge0Var.d) && xv1.a(this.e, ge0Var.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        a40 a40Var = this.b;
        int iHashCode2 = (iHashCode + (a40Var == null ? 0 : a40Var.hashCode())) * 31;
        df1 df1Var = this.c;
        int iHashCode3 = (iHashCode2 + (df1Var == null ? 0 : df1Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ ge0(Object obj, a40 a40Var, df1 df1Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : a40Var, (i & 4) != 0 ? null : df1Var, (Object) null, (i & 16) != 0 ? null : th);
    }
}
