package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q82 {
    public static final e02[] a = new e02[0];

    public static Object a(Map map, Object obj) {
        xv1.f(map, "<this>");
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        throw new NoSuchElementException("Key " + obj + " is missing in the map.");
    }

    public static LinkedHashMap b(qw2... qw2VarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(c(qw2VarArr.length));
        j(linkedHashMap, qw2VarArr);
        return linkedHashMap;
    }

    public static int c(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) ((i / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map d(qw2 qw2Var) {
        xv1.f(qw2Var, "pair");
        Map mapSingletonMap = Collections.singletonMap(qw2Var.R, qw2Var.S);
        xv1.e(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static Map e(qw2... qw2VarArr) {
        if (qw2VarArr.length <= 0) {
            return k21.R;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(c(qw2VarArr.length));
        j(linkedHashMap, qw2VarArr);
        return linkedHashMap;
    }

    public static LinkedHashMap f(qw2... qw2VarArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(c(qw2VarArr.length));
        j(linkedHashMap, qw2VarArr);
        return linkedHashMap;
    }

    public static final Map g(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size != 0) {
            return size != 1 ? linkedHashMap : o(linkedHashMap);
        }
        return k21.R;
    }

    public static LinkedHashMap h(Map map, Map map2) {
        xv1.f(map, "<this>");
        xv1.f(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static Map i(Map map, qw2 qw2Var) {
        if (map.isEmpty()) {
            return d(qw2Var);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(qw2Var.R, qw2Var.S);
        return linkedHashMap;
    }

    public static final void j(HashMap map, qw2[] qw2VarArr) {
        for (qw2 qw2Var : qw2VarArr) {
            map.put(qw2Var.R, qw2Var.S);
        }
    }

    public static Map k(Iterable iterable) {
        xv1.f(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            m(iterable, linkedHashMap);
            return g(linkedHashMap);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return k21.R;
        }
        if (size == 1) {
            return d((qw2) (iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(c(collection.size()));
        m(iterable, linkedHashMap2);
        return linkedHashMap2;
    }

    public static Map l(LinkedHashMap linkedHashMap) {
        xv1.f(linkedHashMap, "<this>");
        int size = linkedHashMap.size();
        if (size != 0) {
            return size != 1 ? n(linkedHashMap) : o(linkedHashMap);
        }
        return k21.R;
    }

    public static final void m(Iterable iterable, LinkedHashMap linkedHashMap) {
        xv1.f(iterable, "<this>");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            qw2 qw2Var = (qw2) it.next();
            linkedHashMap.put(qw2Var.R, qw2Var.S);
        }
    }

    public static LinkedHashMap n(Map map) {
        xv1.f(map, "<this>");
        return new LinkedHashMap(map);
    }

    public static final Map o(Map map) {
        xv1.f(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        xv1.e(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    public static void p(Object obj, Object obj2) {
        if (obj == null) {
            Objects.toString(obj2);
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }
}
