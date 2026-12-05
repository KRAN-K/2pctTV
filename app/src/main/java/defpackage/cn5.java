package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cn5 extends rn5 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // defpackage.rn5
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) cs5.h(obj, j);
        if (list instanceof xm5) {
            objUnmodifiableList = ((xm5) list).zzd();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof dp5) && (list instanceof fm5)) {
                hj5 hj5Var = (hj5) ((fm5) list);
                boolean z = hj5Var.R;
                if (z && z) {
                    hj5Var.R = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        cs5.l(obj, j, objUnmodifiableList);
    }

    @Override // defpackage.rn5
    public final void b(Object obj, long j, Object obj2) {
        List list;
        List list2;
        List listZzg;
        List list3 = (List) cs5.h(obj2, j);
        int size = list3.size();
        List list4 = (List) cs5.h(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof xm5) {
                listZzg = new um5(size);
            } else {
                listZzg = ((list4 instanceof dp5) && (list4 instanceof fm5)) ? ((fm5) list4).zzg(size) : new ArrayList(size);
            }
            cs5.l(obj, j, listZzg);
            list2 = listZzg;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                cs5.l(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof mr5) {
                um5 um5Var = new um5(list4.size() + size);
                um5Var.addAll(um5Var.S.size(), (mr5) list4);
                cs5.l(obj, j, um5Var);
                list = um5Var;
            } else {
                boolean z = list4 instanceof dp5;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof fm5;
                    list2 = list4;
                    if (z2) {
                        fm5 fm5Var = (fm5) list4;
                        list2 = list4;
                        if (!((hj5) fm5Var).R) {
                            fm5 fm5VarZzg = fm5Var.zzg(list4.size() + size);
                            cs5.l(obj, j, fm5VarZzg);
                            list2 = fm5VarZzg;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        cs5.l(obj, j, list3);
    }
}
