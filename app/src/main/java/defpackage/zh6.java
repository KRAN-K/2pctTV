package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zh6 extends ke6 implements RandomAccess {
    public static final zh6 U = new zh6(new Object[0], 0, false);
    public Object[] S;
    public int T;

    public zh6(Object[] objArr, int i, boolean z) {
        super(z);
        this.S = objArr;
        this.T = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        d();
        if (i < 0 || i > (i2 = this.T)) {
            throw new IndexOutOfBoundsException(t00.k(i, this.T, "Index:", ", Size:"));
        }
        int i3 = i + 1;
        Object[] objArr = this.S;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[cd2.A(i2, 3, 2, 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.S, i, objArr2, i3, this.T - i);
            this.S = objArr2;
        }
        this.S[i] = obj;
        this.T++;
        ((AbstractList) this).modCount++;
    }

    public final void e(int i) {
        if (i < 0 || i >= this.T) {
            throw new IndexOutOfBoundsException(t00.k(i, this.T, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        e(i);
        return this.S[i];
    }

    @Override // defpackage.ke6, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        e(i);
        Object[] objArr = this.S;
        Object obj = objArr[i];
        int i2 = this.T;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.T--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        e(i);
        Object[] objArr = this.S;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.T;
    }

    @Override // defpackage.gg6
    public final /* bridge */ /* synthetic */ gg6 zzg(int i) {
        if (i >= this.T) {
            return new zh6(Arrays.copyOf(this.S, i), this.T, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.ke6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i = this.T;
        Object[] objArr = this.S;
        if (i == objArr.length) {
            this.S = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.S;
        int i2 = this.T;
        this.T = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
