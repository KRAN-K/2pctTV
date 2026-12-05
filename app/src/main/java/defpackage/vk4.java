package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vk4 implements Serializable {
    public final Object R;
    public final Object S;
    public final Object T;

    public vk4(Object obj, Object obj2, Object obj3) {
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk4)) {
            return false;
        }
        vk4 vk4Var = (vk4) obj;
        return xv1.a(this.R, vk4Var.R) && xv1.a(this.S, vk4Var.S) && xv1.a(this.T, vk4Var.T);
    }

    public final int hashCode() {
        Object obj = this.R;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.S;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.T;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.R + ", " + this.S + ", " + this.T + ')';
    }
}
