package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mn5 extends rn5 {
    @Override // defpackage.rn5
    public final void a(Object obj, long j) {
        hj5 hj5Var = (hj5) ((fm5) cs5.h(obj, j));
        if (hj5Var.R) {
            hj5Var.R = false;
        }
    }

    @Override // defpackage.rn5
    public final void b(Object obj, long j, Object obj2) {
        fm5 fm5VarZzg = (fm5) cs5.h(obj, j);
        fm5 fm5Var = (fm5) cs5.h(obj2, j);
        int size = fm5VarZzg.size();
        int size2 = fm5Var.size();
        if (size > 0 && size2 > 0) {
            if (!((hj5) fm5VarZzg).R) {
                fm5VarZzg = fm5VarZzg.zzg(size2 + size);
            }
            fm5VarZzg.addAll(fm5Var);
        }
        if (size > 0) {
            fm5Var = fm5VarZzg;
        }
        cs5.l(obj, j, fm5Var);
    }
}
