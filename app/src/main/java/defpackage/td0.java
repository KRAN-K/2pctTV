package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class td0 extends AbstractSet {
    public final /* synthetic */ int R;
    public final /* synthetic */ Map S;

    public /* synthetic */ td0(int i, Map map) {
        this.R = i;
        this.S = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.R) {
            case 0:
                ((ud0) this.S).clear();
                break;
            case 1:
                ((ud0) this.S).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.R) {
            case 0:
                ud0 ud0Var = (ud0) this.S;
                Map mapB = ud0Var.b();
                if (mapB != null) {
                    return mapB.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iD = ud0Var.d(entry.getKey());
                    if (iD != -1 && b16.a(ud0Var.l()[iD], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            case 1:
                return ((ud0) this.S).containsKey(obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.R) {
            case 0:
                ud0 ud0Var = (ud0) this.S;
                Map mapB = ud0Var.b();
                return mapB != null ? mapB.entrySet().iterator() : new sd0(ud0Var, 1);
            case 1:
                ud0 ud0Var2 = (ud0) this.S;
                Map mapB2 = ud0Var2.b();
                return mapB2 != null ? mapB2.keySet().iterator() : new sd0(ud0Var2, 0);
            default:
                return new rg((tg) this.S);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.R) {
            case 0:
                ud0 ud0Var = (ud0) this.S;
                Map mapB = ud0Var.b();
                if (mapB != null) {
                    return mapB.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!ud0Var.h()) {
                        int iC = ud0Var.c();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = ud0Var.R;
                        Objects.requireNonNull(obj2);
                        int iD = b76.d(key, value, iC, obj2, ud0Var.j(), ud0Var.k(), ud0Var.l());
                        if (iD != -1) {
                            ud0Var.f(iD, iC);
                            ud0Var.W--;
                            ud0Var.V += 32;
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                ud0 ud0Var2 = (ud0) this.S;
                Map mapB2 = ud0Var2.b();
                if (mapB2 != null) {
                    return mapB2.keySet().remove(obj);
                }
                return ud0Var2.i(obj) != ud0.a0;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.R) {
            case 0:
                return ((ud0) this.S).size();
            case 1:
                return ((ud0) this.S).size();
            default:
                return ((tg) this.S).T;
        }
    }
}
