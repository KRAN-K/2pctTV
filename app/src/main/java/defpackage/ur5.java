package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ur5 extends yq5 {
    public static final ur5 X = new ur5(new Object[0], 0);
    public final transient Object[] V;
    public final transient int W;

    public ur5(Object[] objArr, int i) {
        super(1);
        this.V = objArr;
        this.W = i;
    }

    @Override // defpackage.yq5, defpackage.ja5
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.V;
        int i = this.W;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.ja5
    public final int e() {
        return this.W;
    }

    @Override // defpackage.ja5
    public final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qi5.i(i, this.W);
        Object obj = this.V[i];
        obj.getClass();
        return obj;
    }

    @Override // defpackage.ja5
    public final Object[] h() {
        return this.V;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.W;
    }
}
