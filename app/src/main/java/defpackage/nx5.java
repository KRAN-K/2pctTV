package defpackage;

import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nx5 extends yw5 {
    public final /* synthetic */ px5 T;

    public nx5(px5 px5Var) {
        this.T = px5Var;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        px5 px5Var = this.T;
        lj5.e(i, px5Var.V);
        int i2 = i + i;
        Object[] objArr = px5Var.U;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.T.V;
    }
}
