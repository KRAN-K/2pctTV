package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k30 {
    public static final k30 b;
    public static final k30 c;
    public final LinkedHashSet a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new l22(0));
        b = new k30(linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new l22(1));
        c = new k30(linkedHashSet2);
    }

    public k30(LinkedHashSet linkedHashSet) {
        this.a = linkedHashSet;
    }

    public final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (l22 l22Var : this.a) {
            List<v20> listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            l22Var.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (v20 v20Var : listUnmodifiableList) {
                n26.a("The camera info doesn't contain internal implementation.", v20Var instanceof v20);
                if (v20Var.e() == l22Var.a) {
                    arrayList3.add(v20Var);
                }
            }
            arrayList2 = arrayList3;
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final Integer b() {
        Integer num = null;
        for (l22 l22Var : this.a) {
            if (l22Var instanceof l22) {
                Integer numValueOf = Integer.valueOf(l22Var.a);
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public final x20 c(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((x20) it.next()).n());
        }
        ArrayList arrayListA = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            x20 x20Var = (x20) it2.next();
            if (arrayListA.contains(x20Var.n())) {
                linkedHashSet2.add(x20Var);
            }
        }
        Iterator it3 = linkedHashSet2.iterator();
        if (it3.hasNext()) {
            return (x20) it3.next();
        }
        throw new IllegalArgumentException("No available camera can be found");
    }
}
