package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sl3 {
    public dk3 a;
    public ed3 b;
    public String d;
    public ck1 e;
    public wl3 g;
    public ul3 h;
    public ul3 i;
    public ul3 j;
    public long k;
    public long l;
    public dy m;
    public int c = -1;
    public rk1 f = new rk1();

    public static void b(String str, ul3 ul3Var) {
        if (ul3Var != null) {
            if (ul3Var.X != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (ul3Var.Y != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (ul3Var.Z != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (ul3Var.a0 != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final ul3 a() {
        int i = this.c;
        if (i < 0) {
            throw new IllegalStateException(("code < 0: " + this.c).toString());
        }
        dk3 dk3Var = this.a;
        if (dk3Var == null) {
            throw new IllegalStateException("request == null");
        }
        ed3 ed3Var = this.b;
        if (ed3Var == null) {
            throw new IllegalStateException("protocol == null");
        }
        String str = this.d;
        if (str != null) {
            return new ul3(dk3Var, ed3Var, str, i, this.e, this.f.e(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        throw new IllegalStateException("message == null");
    }

    public final void c(sk1 sk1Var) {
        xv1.f(sk1Var, "headers");
        this.f = sk1Var.f();
    }
}
