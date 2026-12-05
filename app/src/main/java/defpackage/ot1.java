package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ot1 implements Serializable {
    public static final /* synthetic */ int T = 0;
    public final int[] R;
    public final int S;

    static {
        new ot1(new int[0]);
    }

    public ot1(int[] iArr) {
        int length = iArr.length;
        this.R = iArr;
        this.S = length;
    }

    public final boolean equals(Object obj) {
        ot1 ot1Var;
        int i;
        int i2;
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ot1) && (i2 = this.S) == (i = (ot1Var = (ot1) obj).S)) {
            for (int i3 = 0; i3 < i2; i3++) {
                l26.d(i3, i2);
                int i4 = this.R[i3];
                l26.d(i3, i);
                if (i4 == ot1Var.R[i3]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.S; i2++) {
            i = (i * 31) + this.R[i2];
        }
        return i;
    }

    public final String toString() {
        int i = this.S;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        int[] iArr = this.R;
        sb.append(iArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(iArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }
}
