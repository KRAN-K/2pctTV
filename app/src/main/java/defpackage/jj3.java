package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jj3 extends wt1 {
    public static final Object[] Z;
    public static final jj3 a0;
    public final transient Object[] U;
    public final transient int V;
    public final transient Object[] W;
    public final transient int X;
    public final transient int Y;

    static {
        Object[] objArr = new Object[0];
        Z = objArr;
        a0 = new jj3(objArr, 0, objArr, 0, 0);
    }

    public jj3(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.U = objArr;
        this.V = i;
        this.W = objArr2;
        this.X = i2;
        this.Y = i3;
    }

    @Override // defpackage.mt1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.W;
            if (objArr.length != 0) {
                int iE = xc6.e(obj);
                while (true) {
                    int i = iE & this.X;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iE = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.mt1
    public final int e(int i, Object[] objArr) {
        Object[] objArr2 = this.U;
        int i2 = this.Y;
        System.arraycopy(objArr2, 0, objArr, i, i2);
        return i + i2;
    }

    @Override // defpackage.mt1
    public final Object[] f() {
        return this.U;
    }

    @Override // defpackage.mt1
    public final int g() {
        return this.Y;
    }

    @Override // defpackage.mt1
    public final int h() {
        return 0;
    }

    @Override // defpackage.wt1, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.V;
    }

    @Override // defpackage.mt1
    public final boolean i() {
        return false;
    }

    @Override // defpackage.mt1
    /* JADX INFO: renamed from: j */
    public final uu4 iterator() {
        return d().listIterator(0);
    }

    @Override // defpackage.wt1
    public final st1 n() {
        return st1.k(this.Y, this.U);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.Y;
    }
}
