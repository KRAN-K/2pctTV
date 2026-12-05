package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dj3 extends st1 {
    public static final dj3 V = new dj3(new Object[0], 0);
    public final transient Object[] T;
    public final transient int U;

    public dj3(Object[] objArr, int i) {
        this.T = objArr;
        this.U = i;
    }

    @Override // defpackage.st1, defpackage.mt1
    public final int e(int i, Object[] objArr) {
        Object[] objArr2 = this.T;
        int i2 = this.U;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.mt1
    public final Object[] f() {
        return this.T;
    }

    @Override // defpackage.mt1
    public final int g() {
        return this.U;
    }

    @Override // java.util.List
    public final Object get(int i) {
        l26.d(i, this.U);
        Object obj = this.T[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.mt1
    public final int h() {
        return 0;
    }

    @Override // defpackage.mt1
    public final boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.U;
    }
}
