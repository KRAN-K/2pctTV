package defpackage;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ke5 extends tc5 {
    public final /* synthetic */ oe5 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ke5(oe5 oe5Var) {
        super(0);
        this.V = oe5Var;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        oe5 oe5Var = this.V;
        k06.q(i, oe5Var.X);
        Object[] objArr = oe5Var.W;
        int i2 = i + i;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.V.X;
    }
}
