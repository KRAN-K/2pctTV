package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yf0 extends ov2 implements Serializable {
    public final Comparator[] R;

    public yf0(ey eyVar, ey eyVar2) {
        this.R = new Comparator[]{eyVar, eyVar2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = 0;
        while (true) {
            Comparator[] comparatorArr = this.R;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof yf0) {
            return Arrays.equals(this.R, ((yf0) obj).R);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.R);
    }

    public final String toString() {
        return sc0.i(new StringBuilder("Ordering.compound("), Arrays.toString(this.R), ")");
    }
}
