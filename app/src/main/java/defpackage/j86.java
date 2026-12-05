package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class j86 {
    public static void a(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            me0 me0Var = (me0) obj;
            tl0 tl0Var = new tl0(me0Var);
            for (Class cls : me0Var.a) {
                boolean z = me0Var.d == 0;
                ul0 ul0Var = new ul0(cls, !z);
                if (!map.containsKey(ul0Var)) {
                    map.put(ul0Var, new HashSet());
                }
                Set set = (Set) map.get(ul0Var);
                if (!set.isEmpty() && z) {
                    throw new IllegalArgumentException("Multiple components provide " + cls + ".");
                }
                set.add(tl0Var);
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            for (tl0 tl0Var2 : (Set) it.next()) {
                for (nt0 nt0Var : tl0Var2.a.b) {
                    if (nt0Var.c == 0) {
                        Set<tl0> set2 = (Set) map.get(new ul0(nt0Var.a, nt0Var.b == 2));
                        if (set2 != null) {
                            for (tl0 tl0Var3 : set2) {
                                tl0Var2.b.add(tl0Var3);
                                tl0Var3.c.add(tl0Var2);
                            }
                        }
                    }
                }
            }
        }
        HashSet<tl0> hashSet = new HashSet();
        Iterator it2 = map.values().iterator();
        while (it2.hasNext()) {
            hashSet.addAll((Set) it2.next());
        }
        HashSet hashSet2 = new HashSet();
        for (tl0 tl0Var4 : hashSet) {
            if (tl0Var4.c.isEmpty()) {
                hashSet2.add(tl0Var4);
            }
        }
        while (!hashSet2.isEmpty()) {
            tl0 tl0Var5 = (tl0) hashSet2.iterator().next();
            hashSet2.remove(tl0Var5);
            i++;
            for (tl0 tl0Var6 : tl0Var5.b) {
                tl0Var6.c.remove(tl0Var5);
                if (tl0Var6.c.isEmpty()) {
                    hashSet2.add(tl0Var6);
                }
            }
        }
        if (i == arrayList.size()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (tl0 tl0Var7 : hashSet) {
            if (!tl0Var7.c.isEmpty() && !tl0Var7.b.isEmpty()) {
                arrayList2.add(tl0Var7.a);
            }
        }
        throw new pt0("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
    }
}
