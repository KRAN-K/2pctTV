package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yb5 extends zb5 {
    @Override // defpackage.zb5
    public final List a(Object obj, long j) {
        qb5 qb5Var = (qb5) gd5.c.m(obj, j);
        if (((ra5) qb5Var).R) {
            return qb5Var;
        }
        int size = qb5Var.size();
        qb5 qb5VarZzd = qb5Var.zzd(size == 0 ? 10 : size + size);
        gd5.i(obj, j, qb5VarZzd);
        return qb5VarZzd;
    }

    @Override // defpackage.zb5
    public final void b(Object obj, long j) {
        ((ra5) ((qb5) gd5.c.m(obj, j))).R = false;
    }

    @Override // defpackage.zb5
    public final void c(Object obj, Object obj2, long j) {
        fd5 fd5Var = gd5.c;
        qb5 qb5VarZzd = (qb5) fd5Var.m(obj, j);
        qb5 qb5Var = (qb5) fd5Var.m(obj2, j);
        int size = qb5VarZzd.size();
        int size2 = qb5Var.size();
        if (size > 0 && size2 > 0) {
            if (!((ra5) qb5VarZzd).R) {
                qb5VarZzd = qb5VarZzd.zzd(size2 + size);
            }
            qb5VarZzd.addAll(qb5Var);
        }
        if (size > 0) {
            qb5Var = qb5VarZzd;
        }
        gd5.i(obj, j, qb5Var);
    }
}
