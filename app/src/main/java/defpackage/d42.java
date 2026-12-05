package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d42 implements es3 {
    public final es3 a;

    public d42(es3 es3Var) {
        this.a = es3Var;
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
        throw new IllegalArgumentException(str.concat(" is not a valid list index"));
    }

    @Override // defpackage.es3
    public final int e() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d42)) {
            return false;
        }
        d42 d42Var = (d42) obj;
        return xv1.a(this.a, d42Var.a) && xv1.a(a(), d42Var.a());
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
        StringBuilder sbL = sc0.l(i, "Illegal index ", ", ");
        sbL.append(a());
        sbL.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbL.toString().toString());
    }

    @Override // defpackage.es3
    public final List getAnnotations() {
        return j21.R;
    }

    @Override // defpackage.es3
    public final p66 getKind() {
        return r24.c;
    }

    @Override // defpackage.es3
    public final es3 h(int i) {
        if (i >= 0) {
            return this.a;
        }
        StringBuilder sbL = sc0.l(i, "Illegal index ", ", ");
        sbL.append(a());
        sbL.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbL.toString().toString());
    }

    public final int hashCode() {
        return a().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.es3
    public final boolean i(int i) {
        if (i >= 0) {
            return false;
        }
        StringBuilder sbL = sc0.l(i, "Illegal index ", ", ");
        sbL.append(a());
        sbL.append(" expects only non-negative indices");
        throw new IllegalArgumentException(sbL.toString().toString());
    }

    @Override // defpackage.es3
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return a() + '(' + this.a + ')';
    }
}
