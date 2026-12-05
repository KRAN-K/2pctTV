package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pe5 extends be5 {
    public final transient ve5 V;
    public final transient te5 W;

    public pe5(ve5 ve5Var, te5 te5Var) {
        super(0);
        this.V = ve5Var;
        this.W = te5Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.V.get(obj) != null;
    }

    @Override // defpackage.ja5
    public final int d(Object[] objArr) {
        return this.W.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.W.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.V.W;
    }
}
