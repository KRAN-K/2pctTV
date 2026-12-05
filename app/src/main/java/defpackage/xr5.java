package defpackage;

import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xr5 extends yq5 {
    public final /* synthetic */ as5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr5(as5 as5Var) {
        super(1);
        this.V = as5Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        as5 as5Var = this.V;
        qi5.i(i, as5Var.Y);
        Object[] objArr = as5Var.X;
        int i2 = i + i;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.V.Y;
    }
}
