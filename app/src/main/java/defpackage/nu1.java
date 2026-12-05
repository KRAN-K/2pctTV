package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nu1 extends r73 {
    public final boolean l;

    public nu1(String str, ou1 ou1Var) {
        super(str, ou1Var, 1);
        this.l = true;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, x12] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, x12] */
    @Override // defpackage.r73
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nu1) {
            es3 es3Var = (es3) obj;
            if (this.a.equals(es3Var.a())) {
                nu1 nu1Var = (nu1) obj;
                if (nu1Var.l && Arrays.equals((es3[]) this.j.getValue(), (es3[]) nu1Var.j.getValue())) {
                    int iE = es3Var.e();
                    int i = this.c;
                    if (i == iE) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (xv1.a(h(i2).a(), es3Var.h(i2).a()) && xv1.a(h(i2).getKind(), es3Var.h(i2).getKind())) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.r73
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // defpackage.r73, defpackage.es3
    public final boolean isInline() {
        return this.l;
    }
}
