package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ug6 extends xg6 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // defpackage.xg6
    public final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) ej6.h(obj, j);
        if (list instanceof sg6) {
            objUnmodifiableList = ((sg6) list).zzd();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof vh6) && (list instanceof gg6)) {
                ke6 ke6Var = (ke6) ((gg6) list);
                boolean z = ke6Var.R;
                if (z && z) {
                    ke6Var.R = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        ej6.l(obj, j, objUnmodifiableList);
    }

    @Override // defpackage.xg6
    public final void b(Object obj, long j, Object obj2) {
        List list;
        List list2;
        List listZzg;
        List list3 = (List) ej6.h(obj2, j);
        int size = list3.size();
        List list4 = (List) ej6.h(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof sg6) {
                listZzg = new qg6(size);
            } else {
                listZzg = ((list4 instanceof vh6) && (list4 instanceof gg6)) ? ((gg6) list4).zzg(size) : new ArrayList(size);
            }
            ej6.l(obj, j, listZzg);
            list2 = listZzg;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                ej6.l(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof wi6) {
                qg6 qg6Var = new qg6(list4.size() + size);
                qg6Var.addAll(qg6Var.S.size(), (wi6) list4);
                ej6.l(obj, j, qg6Var);
                list = qg6Var;
            } else {
                boolean z = list4 instanceof vh6;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof gg6;
                    list2 = list4;
                    if (z2) {
                        gg6 gg6Var = (gg6) list4;
                        list2 = list4;
                        if (!((ke6) gg6Var).R) {
                            gg6 gg6VarZzg = gg6Var.zzg(list4.size() + size);
                            ej6.l(obj, j, gg6VarZzg);
                            list2 = gg6VarZzg;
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
        ej6.l(obj, j, list3);
    }
}
