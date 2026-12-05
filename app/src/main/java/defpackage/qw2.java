package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qw2 implements Serializable {
    public final Object R;
    public final Object S;

    public qw2(Object obj, Object obj2) {
        this.R = obj;
        this.S = obj2;
    }

    public final Object a() {
        return this.R;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw2)) {
            return false;
        }
        qw2 qw2Var = (qw2) obj;
        return xv1.a(this.R, qw2Var.R) && xv1.a(this.S, qw2Var.S);
    }

    public final int hashCode() {
        Object obj = this.R;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.S;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.R + ", " + this.S + ')';
    }
}
