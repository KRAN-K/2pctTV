package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fs3 implements es3, iz {
    public final es3 a;
    public final String b;
    public final Set c;

    public fs3(es3 es3Var) {
        Set setB;
        xv1.f(es3Var, "original");
        this.a = es3Var;
        this.b = es3Var.a() + '?';
        xv1.f(es3Var, "<this>");
        if (es3Var instanceof iz) {
            setB = ((iz) es3Var).b();
        } else {
            HashSet hashSet = new HashSet(es3Var.e());
            int iE = es3Var.e();
            for (int i = 0; i < iE; i++) {
                hashSet.add(es3Var.f(i));
            }
            setB = hashSet;
        }
        this.c = setB;
    }

    @Override // defpackage.es3
    public final String a() {
        return this.b;
    }

    @Override // defpackage.iz
    public final Set b() {
        return this.c;
    }

    @Override // defpackage.es3
    public final boolean c() {
        return true;
    }

    @Override // defpackage.es3
    public final int d(String str) {
        xv1.f(str, "name");
        return this.a.d(str);
    }

    @Override // defpackage.es3
    public final int e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fs3) {
            return xv1.a(this.a, ((fs3) obj).a);
        }
        return false;
    }

    @Override // defpackage.es3
    public final String f(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.es3
    public final List g(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.es3
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.es3
    public final p66 getKind() {
        return this.a.getKind();
    }

    @Override // defpackage.es3
    public final es3 h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.es3
    public final boolean i(int i) {
        return this.a.i(i);
    }

    @Override // defpackage.es3
    public final boolean isInline() {
        return this.a.isInline();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
