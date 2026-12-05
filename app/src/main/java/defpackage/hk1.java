package defpackage;

import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hk1 extends AbstractMap implements st, Serializable {
    public final lk1 R;
    public transient ik1 S;

    public hk1(lk1 lk1Var) {
        this.R = lk1Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.R.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.R.containsValue(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        return this.R.containsKey(obj);
    }

    @Override // defpackage.st
    public final Object e(AdMediaInfo adMediaInfo, Object obj) {
        return this.R.n(adMediaInfo, obj, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        ik1 ik1Var = this.S;
        if (ik1Var != null) {
            return ik1Var;
        }
        ik1 ik1Var2 = new ik1(this.R);
        this.S = ik1Var2;
        return ik1Var2;
    }

    @Override // defpackage.st
    public final st g() {
        return this.R;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        lk1 lk1Var = this.R;
        lk1Var.getClass();
        int iJ = lk1Var.j(xc6.e(obj), obj);
        if (iJ == -1) {
            return null;
        }
        return lk1Var.R[iJ];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        lk1 lk1Var = this.R;
        gk1 gk1Var = lk1Var.e0;
        if (gk1Var != null) {
            return gk1Var;
        }
        gk1 gk1Var2 = new gk1(lk1Var, 2);
        lk1Var.e0 = gk1Var2;
        return gk1Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.R.n(obj, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        lk1 lk1Var = this.R;
        lk1Var.getClass();
        int iE = xc6.e(obj);
        int iJ = lk1Var.j(iE, obj);
        if (iJ == -1) {
            return null;
        }
        Object obj2 = lk1Var.R[iJ];
        lk1Var.q(iJ, iE);
        return obj2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.R.T;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return this.R.keySet();
    }
}
