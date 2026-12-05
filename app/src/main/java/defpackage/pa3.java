package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pa3 implements es3 {
    public final String a;
    public final oa3 b;

    public pa3(String str, oa3 oa3Var) {
        xv1.f(oa3Var, "kind");
        this.a = str;
        this.b = oa3Var;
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
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.es3
    public final int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pa3)) {
            return false;
        }
        pa3 pa3Var = (pa3) obj;
        return xv1.a(this.a, pa3Var.a) && xv1.a(this.b, pa3Var.b);
    }

    @Override // defpackage.es3
    public final String f(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.es3
    public final List g(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.es3
    public final List getAnnotations() {
        return j21.R;
    }

    @Override // defpackage.es3
    public final p66 getKind() {
        return this.b;
    }

    @Override // defpackage.es3
    public final es3 h(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // defpackage.es3
    public final boolean i(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // defpackage.es3
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
