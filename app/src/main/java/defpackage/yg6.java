package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yg6 extends ke6 implements RandomAccess, fg6, vh6 {
    public static final yg6 U = new yg6(new long[0], 0, false);
    public long[] S;
    public int T;

    public yg6(long[] jArr, int i, boolean z) {
        super(z);
        this.S = jArr;
        this.T = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i < 0 || i > (i2 = this.T)) {
            throw new IndexOutOfBoundsException(t00.k(i, this.T, "Index:", ", Size:"));
        }
        int i3 = i + 1;
        long[] jArr = this.S;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[cd2.A(i2, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.S, i, jArr2, i3, this.T - i);
            this.S = jArr2;
        }
        this.S[i] = jLongValue;
        this.T++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.ke6, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = ig6.a;
        collection.getClass();
        if (!(collection instanceof yg6)) {
            return super.addAll(collection);
        }
        yg6 yg6Var = (yg6) collection;
        int i = yg6Var.T;
        if (i == 0) {
            return false;
        }
        int i2 = this.T;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.S;
        if (i3 > jArr.length) {
            this.S = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(yg6Var.S, 0, this.S, this.T, yg6Var.T);
        this.T = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void e(int i) {
        if (i < 0 || i >= this.T) {
            throw new IndexOutOfBoundsException(t00.k(i, this.T, "Index:", ", Size:"));
        }
    }

    @Override // defpackage.ke6, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yg6)) {
            return super.equals(obj);
        }
        yg6 yg6Var = (yg6) obj;
        if (this.T != yg6Var.T) {
            return false;
        }
        long[] jArr = yg6Var.S;
        for (int i = 0; i < this.T; i++) {
            if (this.S[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        e(i);
        return Long.valueOf(this.S[i]);
    }

    @Override // defpackage.ke6, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.T; i2++) {
            long j = this.S[i2];
            Charset charset = ig6.a;
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.T;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.S[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.ke6, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        e(i);
        long[] jArr = this.S;
        long j = jArr[i];
        int i2 = this.T;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.T--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.S;
        System.arraycopy(jArr, i2, jArr, i, this.T - i2);
        this.T -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        e(i);
        long[] jArr = this.S;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.T;
    }

    @Override // defpackage.gg6
    public final /* bridge */ /* synthetic */ gg6 zzg(int i) {
        if (i >= this.T) {
            return new yg6(Arrays.copyOf(this.S, i), this.T, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.ke6, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        int i = this.T;
        long[] jArr = this.S;
        if (i == jArr.length) {
            long[] jArr2 = new long[cd2.A(i, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.S = jArr2;
        }
        long[] jArr3 = this.S;
        int i2 = this.T;
        this.T = i2 + 1;
        jArr3[i2] = jLongValue;
        return true;
    }
}
