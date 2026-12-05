package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uq0 extends wb6 implements Map {
    public final Map S;

    public uq0(Map map) {
        this.S = map;
    }

    @Override // defpackage.wb6
    public final Object b() {
        return this.S;
    }

    @Override // java.util.Map
    public final void clear() {
        this.S.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && this.S.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        Iterator it = ((zt3) entrySet()).iterator();
        it.getClass();
        if (obj == null) {
            while (it.hasNext()) {
                if (((Map.Entry) it.next()).getValue() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(((Map.Entry) it.next()).getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return s66.c(this.S.entrySet(), new tq0(0));
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && mj5.c(this, obj);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.S.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return s66.d(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        Map map = this.S;
        return map.isEmpty() || (map.size() == 1 && map.containsKey(null));
    }

    @Override // java.util.Map
    public final Set keySet() {
        return s66.c(this.S.keySet(), new tq0(1));
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.S.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.S.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.S.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        Map map = this.S;
        return map.size() - (map.containsKey(null) ? 1 : 0);
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.S.values();
    }
}
