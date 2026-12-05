package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class kv1 implements Iterable, a02 {
    public final int R;
    public final int S;
    public final int T;

    public kv1(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.R = i;
        this.S = a36.b(i, i2, i3);
        this.T = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof kv1)) {
            return false;
        }
        if (isEmpty() && ((kv1) obj).isEmpty()) {
            return true;
        }
        kv1 kv1Var = (kv1) obj;
        return this.R == kv1Var.R && this.S == kv1Var.S && this.T == kv1Var.T;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.R * 31) + this.S) * 31) + this.T;
    }

    public boolean isEmpty() {
        int i = this.T;
        int i2 = this.S;
        int i3 = this.R;
        if (i > 0) {
            return i3 > i2;
        }
        return i3 < i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new lv1(this.R, this.S, this.T);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.S;
        int i2 = this.R;
        int i3 = this.T;
        if (i3 > 0) {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
