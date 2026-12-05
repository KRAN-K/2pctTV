package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xb5 extends zb5 {
    public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(Object obj, long j, int i) {
        List listZzd;
        List list = (List) gd5.c.m(obj, j);
        if (list.isEmpty()) {
            if (list instanceof wb5) {
                listZzd = new vb5(i);
            } else {
                listZzd = ((list instanceof mc5) && (list instanceof qb5)) ? ((qb5) list).zzd(i) : new ArrayList(i);
            }
            gd5.i(obj, j, listZzd);
            return listZzd;
        }
        if (c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i);
            arrayList.addAll(list);
            gd5.i(obj, j, arrayList);
            return arrayList;
        }
        if (list instanceof cd5) {
            vb5 vb5Var = new vb5(list.size() + i);
            vb5Var.addAll(vb5Var.S.size(), (cd5) list);
            gd5.i(obj, j, vb5Var);
            return vb5Var;
        }
        if ((list instanceof mc5) && (list instanceof qb5)) {
            qb5 qb5Var = (qb5) list;
            if (!((ra5) qb5Var).R) {
                qb5 qb5VarZzd = qb5Var.zzd(list.size() + i);
                gd5.i(obj, j, qb5VarZzd);
                return qb5VarZzd;
            }
        }
        return list;
    }

    @Override // defpackage.zb5
    public final List a(Object obj, long j) {
        return d(obj, j, 10);
    }

    @Override // defpackage.zb5
    public final void b(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) gd5.c.m(obj, j);
        if (list instanceof wb5) {
            objUnmodifiableList = ((wb5) list).zze();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof mc5) && (list instanceof qb5)) {
                ra5 ra5Var = (ra5) ((qb5) list);
                if (ra5Var.R) {
                    ra5Var.R = false;
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        gd5.i(obj, j, objUnmodifiableList);
    }

    @Override // defpackage.zb5
    public final void c(Object obj, Object obj2, long j) {
        List list = (List) gd5.c.m(obj2, j);
        List listD = d(obj, j, list.size());
        int size = listD.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listD.addAll(list);
        }
        if (size > 0) {
            list = listD;
        }
        gd5.i(obj, j, list);
    }
}
