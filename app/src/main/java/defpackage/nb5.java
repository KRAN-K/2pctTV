package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nb5 extends ra5 implements RandomAccess, pb5, mc5 {
    public static final nb5 U;
    public int[] S;
    public int T;

    static {
        nb5 nb5Var = new nb5(new int[0], 0);
        U = nb5Var;
        nb5Var.R = false;
    }

    public nb5(int[] iArr, int i) {
        this.S = iArr;
        this.T = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        d();
        if (i < 0 || i > (i2 = this.T)) {
            throw new IndexOutOfBoundsException(t00.k(i, this.T, "Index:", ", Size:"));
        }
        int[] iArr = this.S;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[cd2.A(i2, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.S, i, iArr2, i + 1, this.T - i);
            this.S = iArr2;
        }
        this.S[i] = iIntValue;
        this.T++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.ra5, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = rb5.a;
        collection.getClass();
        if (!(collection instanceof nb5)) {
            return super.addAll(collection);
        }
        nb5 nb5Var = (nb5) collection;
        int i = nb5Var.T;
        if (i == 0) {
            return false;
        }
        int i2 = this.T;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.S;
        if (i3 > iArr.length) {
            this.S = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(nb5Var.S, 0, this.S, this.T, nb5Var.T);
        this.T = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i) {
        d();
        int i2 = this.T;
        int[] iArr = this.S;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[cd2.A(i2, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.S = iArr2;
        }
        int[] iArr3 = this.S;
        int i3 = this.T;
        this.T = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // defpackage.ra5, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb5)) {
            return super.equals(obj);
        }
        nb5 nb5Var = (nb5) obj;
        if (this.T != nb5Var.T) {
            return false;
        }
        int[] iArr = nb5Var.S;
        for (int i = 0; i < this.T; i++) {
            if (this.S[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i) {
        if (i < 0 || i >= this.T) {
            throw new IndexOutOfBoundsException(t00.k(i, this.T, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        f(i);
        return Integer.valueOf(this.S[i]);
    }

    @Override // defpackage.ra5, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.T; i2++) {
            i = (i * 31) + this.S[i2];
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
        for (int i2 = 0; i2 < i; i2++) {
            if (this.S[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.ra5, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        f(i);
        int[] iArr = this.S;
        int i2 = iArr[i];
        int i3 = this.T;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.T--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.S;
        System.arraycopy(iArr, i2, iArr, i, this.T - i2);
        this.T -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        d();
        f(i);
        int[] iArr = this.S;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.T;
    }

    @Override // defpackage.qb5
    public final /* bridge */ /* synthetic */ qb5 zzd(int i) {
        if (i >= this.T) {
            return new nb5(Arrays.copyOf(this.S, i), this.T);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.ra5, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }
}
