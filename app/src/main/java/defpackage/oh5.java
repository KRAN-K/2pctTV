package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oh5 extends wg5 {
    public static final oh5 V = new oh5(new Object[0], 0);
    public final transient Object[] T;
    public final transient int U;

    public oh5(Object[] objArr, int i) {
        this.T = objArr;
        this.U = i;
    }

    @Override // defpackage.wg5, defpackage.kg5
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.T;
        int i = this.U;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.kg5
    public final int e() {
        return this.U;
    }

    @Override // defpackage.kg5
    public final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rh5.c(i, this.U);
        Object obj = this.T[i];
        obj.getClass();
        return obj;
    }

    @Override // defpackage.kg5
    public final boolean h() {
        return false;
    }

    @Override // defpackage.kg5
    public final Object[] i() {
        return this.T;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.U;
    }
}
