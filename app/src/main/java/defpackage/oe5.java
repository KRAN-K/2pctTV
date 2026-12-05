package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oe5 extends be5 {
    public final transient wd5 V;
    public final transient Object[] W;
    public final transient int X;

    public oe5(wd5 wd5Var, Object[] objArr, int i) {
        super(0);
        this.V = wd5Var;
        this.W = objArr;
        this.X = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.V.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ja5
    public final int d(Object[] objArr) {
        tc5 ke5Var = this.U;
        if (ke5Var == null) {
            ke5Var = new ke5(this);
            this.U = ke5Var;
        }
        return ke5Var.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        tc5 ke5Var = this.U;
        if (ke5Var == null) {
            ke5Var = new ke5(this);
            this.U = ke5Var;
        }
        return ke5Var.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.X;
    }
}
