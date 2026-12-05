package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nk1 {
    public static final uy d;
    public static final uy e;
    public static final uy f;
    public static final uy g;
    public static final uy h;
    public static final uy i;
    public final uy a;
    public final uy b;
    public final int c;

    static {
        uy uyVar = uy.U;
        d = rv5.p(":");
        e = rv5.p(":status");
        f = rv5.p(":method");
        g = rv5.p(":path");
        h = rv5.p(":scheme");
        i = rv5.p(":authority");
    }

    public nk1(uy uyVar, uy uyVar2) {
        xv1.f(uyVar, "name");
        xv1.f(uyVar2, "value");
        this.a = uyVar;
        this.b = uyVar2;
        this.c = uyVar2.c() + uyVar.c() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk1)) {
            return false;
        }
        nk1 nk1Var = (nk1) obj;
        return xv1.a(this.a, nk1Var.a) && xv1.a(this.b, nk1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.k() + ": " + this.b.k();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nk1(String str, String str2) {
        this(rv5.p(str), rv5.p(str2));
        xv1.f(str, "name");
        xv1.f(str2, "value");
        uy uyVar = uy.U;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nk1(uy uyVar, String str) {
        this(uyVar, rv5.p(str));
        xv1.f(uyVar, "name");
        xv1.f(str, "value");
        uy uyVar2 = uy.U;
    }
}
