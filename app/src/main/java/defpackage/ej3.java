package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ej3 extends st1 {
    public final /* synthetic */ fj3 T;

    public ej3(fj3 fj3Var) {
        this.T = fj3Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        fj3 fj3Var = this.T;
        l26.d(i, fj3Var.X);
        Object[] objArr = fj3Var.V;
        int i2 = i * 2;
        int i3 = fj3Var.W;
        Object obj = objArr[i2 + i3];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + (i3 ^ 1)];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // defpackage.mt1
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.T.X;
    }
}
