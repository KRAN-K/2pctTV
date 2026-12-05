package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hj3 extends st1 {
    public final transient Object[] T;
    public final transient int U;
    public final transient int V;

    public hj3(Object[] objArr, int i, int i2) {
        this.T = objArr;
        this.U = i;
        this.V = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        l26.d(i, this.V);
        Object obj = this.T[(i * 2) + this.U];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.mt1
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.V;
    }
}
