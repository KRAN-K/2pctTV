package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yf6 extends ke6 implements RandomAccess, bg6, vh6 {
    public static final yf6 U = new yf6(new int[0], 0, false);
    public int[] S;
    public int T;

    public yf6(int[] iArr, int i, boolean z) {
        super(z);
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
        int i3 = i + 1;
        int[] iArr = this.S;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[cd2.A(i2, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.S, i, iArr2, i3, this.T - i);
            this.S = iArr2;
        }
        this.S[i] = iIntValue;
        this.T++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.ke6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = ig6.a;
        collection.getClass();
        if (!(collection instanceof yf6)) {
            return super.addAll(collection);
        }
        yf6 yf6Var = (yf6) collection;
        int i = yf6Var.T;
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
        System.arraycopy(yf6Var.S, 0, this.S, this.T, yf6Var.T);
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

    @Override // defpackage.ke6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yf6)) {
            return super.equals(obj);
        }
        yf6 yf6Var = (yf6) obj;
        if (this.T != yf6Var.T) {
            return false;
        }
        int[] iArr = yf6Var.S;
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

    @Override // defpackage.ke6, java.util.AbstractList, java.util.Collection, java.util.List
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

    @Override // defpackage.ke6, java.util.AbstractList, java.util.List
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

    @Override // defpackage.gg6
    public final gg6 zzg(int i) {
        if (i >= this.T) {
            return new yf6(Arrays.copyOf(this.S, i), this.T, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.ke6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        e(((Integer) obj).intValue());
        return true;
    }
}
