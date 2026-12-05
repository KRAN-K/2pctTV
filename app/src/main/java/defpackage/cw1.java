package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cw1 extends AbstractList implements RandomAccess, Serializable {
    public final int[] R;
    public final int S;
    public final int T;

    public cw1(int i, int i2, int[] iArr) {
        this.R = iArr;
        this.S = i;
        this.T = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            return ex2.g(this.R, ((Integer) obj).intValue(), this.S, this.T) != -1;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cw1)) {
            return super.equals(obj);
        }
        cw1 cw1Var = (cw1) obj;
        int size = size();
        if (cw1Var.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (this.R[this.S + i] != cw1Var.R[cw1Var.S + i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        l26.d(i, size());
        return Integer.valueOf(this.R[this.S + i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = this.S; i2 < this.T; i2++) {
            i = (i * 31) + this.R[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.T;
        int[] iArr = this.R;
        int i2 = this.S;
        int iG = ex2.g(iArr, iIntValue, i2, i);
        if (iG >= 0) {
            return iG - i2;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i;
        if (obj instanceof Integer) {
            int iIntValue = ((Integer) obj).intValue();
            int i2 = this.T;
            do {
                i2--;
                i = this.S;
                if (i2 < i) {
                    i2 = -1;
                    break;
                }
            } while (this.R[i2] != iIntValue);
            if (i2 >= 0) {
                return i2 - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Integer num = (Integer) obj;
        l26.d(i, size());
        int i2 = this.S + i;
        int[] iArr = this.R;
        int i3 = iArr[i2];
        num.getClass();
        iArr[i2] = num.intValue();
        return Integer.valueOf(i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.T - this.S;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        l26.g(i, i2, size());
        if (i == i2) {
            return Collections.EMPTY_LIST;
        }
        int i3 = this.S;
        return new cw1(i + i3, i3 + i2, this.R);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.R;
        int i = this.S;
        sb.append(iArr[i]);
        while (true) {
            i++;
            if (i >= this.T) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i]);
        }
    }
}
