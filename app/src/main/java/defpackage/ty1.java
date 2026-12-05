package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ty1 extends gz1 {
    public final boolean R;
    public final String S;

    public ty1(String str, boolean z) {
        xv1.f(str, "body");
        this.R = z;
        this.S = str.toString();
    }

    @Override // defpackage.gz1
    public final String d() {
        return this.S;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ty1.class != obj.getClass()) {
            return false;
        }
        ty1 ty1Var = (ty1) obj;
        return this.R == ty1Var.R && xv1.a(this.S, ty1Var.S);
    }

    public final int hashCode() {
        return this.S.hashCode() + (Boolean.hashCode(this.R) * 31);
    }

    @Override // defpackage.gz1
    public final String toString() {
        boolean z = this.R;
        String str = this.S;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        v14.a(sb, str);
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }
}
