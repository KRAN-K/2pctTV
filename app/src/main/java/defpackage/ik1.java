package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ik1 extends kk1 {
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        lk1 lk1Var = this.R;
        lk1Var.getClass();
        int iJ = lk1Var.j(xc6.e(key), key);
        return iJ != -1 && b16.a(lk1Var.R[iJ], value);
    }

    @Override // defpackage.kk1
    public final Object d(int i) {
        return new fk1(this.R, i, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        int iE = xc6.e(key);
        lk1 lk1Var = this.R;
        int iJ = lk1Var.j(iE, key);
        if (iJ == -1 || !b16.a(lk1Var.R[iJ], value)) {
            return false;
        }
        lk1Var.q(iJ, iE);
        return true;
    }
}
