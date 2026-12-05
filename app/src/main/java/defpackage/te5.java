package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class te5 extends tc5 {
    public final transient Object[] V;
    public final transient int W;
    public final transient int X;

    public te5(Object[] objArr, int i, int i2) {
        super(0);
        this.V = objArr;
        this.W = i;
        this.X = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        k06.q(i, this.X);
        Object obj = this.V[i + i + this.W];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.X;
    }
}
