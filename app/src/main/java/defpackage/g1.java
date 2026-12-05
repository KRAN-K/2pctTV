package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class g1 extends v1 implements Serializable {
    public final transient Map U;
    public transient int V;

    public g1(Map map) {
        l26.c(map.isEmpty());
        this.U = map;
    }

    @Override // defpackage.v1
    public final Map a() {
        Map map = this.T;
        if (map != null) {
            return map;
        }
        k1 k1VarC = c();
        this.T = k1VarC;
        return k1VarC;
    }

    public final void b() {
        Map map = this.U;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.V = 0;
    }

    public k1 c() {
        return new k1(this, this.U);
    }

    public abstract Collection d();

    public l1 e() {
        return new l1(this, this.U);
    }

    public final List f(Object obj) {
        Collection collectionD = (Collection) this.U.get(obj);
        if (collectionD == null) {
            collectionD = d();
        }
        List list = (List) collectionD;
        return list instanceof RandomAccess ? new o1(this, obj, list, null) : new s1(this, obj, list, null);
    }

    public final boolean g(Object obj, Object obj2) {
        Map map = this.U;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.V++;
            return true;
        }
        Collection collectionD = d();
        if (!collectionD.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.V++;
        map.put(obj, collectionD);
        return true;
    }
}
