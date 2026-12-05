package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ai5 extends wg5 {
    public final transient Object[] T;
    public final transient int U;
    public final transient int V;

    public ai5(Object[] objArr, int i, int i2) {
        this.T = objArr;
        this.U = i;
        this.V = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rh5.c(i, this.V);
        Object obj = this.T[i + i + this.U];
        obj.getClass();
        return obj;
    }

    @Override // defpackage.kg5
    public final boolean h() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.V;
    }
}
