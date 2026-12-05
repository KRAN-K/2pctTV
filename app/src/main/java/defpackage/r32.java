package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r32 implements es3 {
    public final String a;
    public final es3 b;
    public final es3 c;

    public r32(String str, es3 es3Var, es3 es3Var2) {
        this.a = str;
        this.b = es3Var;
        this.c = es3Var2;
    }

    @Override // defpackage.es3
    public final String a() {
        return this.a;
    }

    @Override // defpackage.es3
    public final boolean c() {
        return false;
    }

    @Override // defpackage.es3
    public final int d(String str) {
        xv1.f(str, "name");
        Integer numK = j24.k(str);
        if (numK != null) {
            return numK.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid map index"));
    }

    @Override // defpackage.es3
    public final int e() {
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r32)) {
            return false;
        }
        r32 r32Var = (r32) obj;
        return xv1.a(this.a, r32Var.a) && xv1.a(this.b, r32Var.b) && xv1.a(this.c, r32Var.c);
    }

    @Override // defpackage.es3
    public final String f(int i) {
        return String.valueOf(i);
    }

    @Override // defpackage.es3
    public final List g(int i) {
        if (i >= 0) {
            return j21.R;
        }
        throw new IllegalArgumentException(sc0.i(sc0.l(i, "Illegal index ", ", "), this.a, " expects only non-negative indices").toString());
    }

    @Override // defpackage.es3
    public final List getAnnotations() {
        return j21.R;
    }

    @Override // defpackage.es3
    public final p66 getKind() {
        return r24.d;
    }

    @Override // defpackage.es3
    public final es3 h(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(sc0.i(sc0.l(i, "Illegal index ", ", "), this.a, " expects only non-negative indices").toString());
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.b;
        }
        if (i2 == 1) {
            return this.c;
        }
        throw new IllegalStateException("Unreached");
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @Override // defpackage.es3
    public final boolean i(int i) {
        if (i >= 0) {
            return false;
        }
        throw new IllegalArgumentException(sc0.i(sc0.l(i, "Illegal index ", ", "), this.a, " expects only non-negative indices").toString());
    }

    @Override // defpackage.es3
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return this.a + '(' + this.b + ", " + this.c + ')';
    }
}
