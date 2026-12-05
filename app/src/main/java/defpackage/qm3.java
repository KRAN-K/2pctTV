package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qm3 extends ov2 implements Serializable {
    public final ov2 R;

    public qm3(ov2 ov2Var) {
        this.R = ov2Var;
    }

    @Override // defpackage.ov2
    public final ov2 a() {
        return this.R;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.R.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qm3) {
            return this.R.equals(((qm3) obj).R);
        }
        return false;
    }

    public final int hashCode() {
        return -this.R.hashCode();
    }

    public final String toString() {
        return this.R + ".reverse()";
    }
}
