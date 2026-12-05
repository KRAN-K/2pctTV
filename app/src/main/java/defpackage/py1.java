package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class py1 implements es3 {
    public final f74 a;

    public py1(bf1 bf1Var) {
        this.a = di5.e(bf1Var);
    }

    @Override // defpackage.es3
    public final String a() {
        return b().a();
    }

    public final es3 b() {
        return (es3) this.a.getValue();
    }

    @Override // defpackage.es3
    public final boolean c() {
        return false;
    }

    @Override // defpackage.es3
    public final int d(String str) {
        xv1.f(str, "name");
        return b().d(str);
    }

    @Override // defpackage.es3
    public final int e() {
        return b().e();
    }

    @Override // defpackage.es3
    public final String f(int i) {
        return b().f(i);
    }

    @Override // defpackage.es3
    public final List g(int i) {
        return b().g(i);
    }

    @Override // defpackage.es3
    public final List getAnnotations() {
        return j21.R;
    }

    @Override // defpackage.es3
    public final p66 getKind() {
        return b().getKind();
    }

    @Override // defpackage.es3
    public final es3 h(int i) {
        return b().h(i);
    }

    @Override // defpackage.es3
    public final boolean i(int i) {
        return b().i(i);
    }

    @Override // defpackage.es3
    public final boolean isInline() {
        return false;
    }
}
