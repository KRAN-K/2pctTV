package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class js5 extends yq5 {
    public final transient Object[] V;
    public final transient int W;
    public final transient int X;

    public js5(Object[] objArr, int i, int i2) {
        super(1);
        this.V = objArr;
        this.W = i;
        this.X = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qi5.i(i, this.X);
        Object obj = this.V[i + i + this.W];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.X;
    }
}
