package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class aj2 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public aj2(Object obj) {
        this(obj, -1L);
    }

    public final aj2 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new aj2(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b() {
        return this.b != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aj2)) {
            return false;
        }
        aj2 aj2Var = (aj2) obj;
        return this.a.equals(aj2Var.a) && this.b == aj2Var.b && this.c == aj2Var.c && this.d == aj2Var.d && this.e == aj2Var.e;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public aj2(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public aj2(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public aj2(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }
}
