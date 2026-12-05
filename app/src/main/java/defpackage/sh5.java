package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sh5 extends fh5 {
    public final transient ci5 T;
    public final transient Object[] U;
    public final transient int V;

    public sh5(ci5 ci5Var, Object[] objArr, int i) {
        this.T = ci5Var;
        this.U = objArr;
        this.V = i;
    }

    @Override // defpackage.kg5, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.T.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kg5
    public final int d(Object[] objArr) {
        return g().d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return g().listIterator(0);
    }

    @Override // defpackage.fh5
    public final uu4 j() {
        return g().listIterator(0);
    }

    @Override // defpackage.fh5
    public final wg5 l() {
        return new qh5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.V;
    }
}
