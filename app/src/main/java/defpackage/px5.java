package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class px5 extends jx5 {
    public final transient vx5 T;
    public final transient Object[] U;
    public final transient int V;

    public px5(vx5 vx5Var, Object[] objArr, int i) {
        this.T = vx5Var;
        this.U = objArr;
        this.V = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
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

    @Override // defpackage.sw5
    public final int d(Object[] objArr) {
        return h().d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return h().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.V;
    }
}
