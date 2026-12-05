package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ey extends ov2 implements Serializable {
    public final nf1 R;
    public final ov2 S;

    public ey(nf1 nf1Var, ov2 ov2Var) {
        this.R = nf1Var;
        this.S = ov2Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        nf1 nf1Var = this.R;
        return this.S.compare(nf1Var.apply(obj), nf1Var.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ey) {
            ey eyVar = (ey) obj;
            if (this.R.equals(eyVar.R) && this.S.equals(eyVar.S)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, this.S});
    }

    public final String toString() {
        return this.S + ".onResultOf(" + this.R + ")";
    }
}
