package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class as5 extends kr5 {
    public final transient ci5 W;
    public final transient Object[] X;
    public final transient int Y;

    public as5(ci5 ci5Var, Object[] objArr, int i) {
        super(1);
        this.W = ci5Var;
        this.X = objArr;
        this.Y = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.W.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ja5
    public final int d(Object[] objArr) {
        yq5 yq5VarK = this.U;
        if (yq5VarK == null) {
            yq5VarK = k();
            this.U = yq5VarK;
        }
        return yq5VarK.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        yq5 yq5VarK = this.U;
        if (yq5VarK == null) {
            yq5VarK = k();
            this.U = yq5VarK;
        }
        return yq5VarK.listIterator(0);
    }

    public final yq5 k() {
        return new xr5(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.Y;
    }
}
