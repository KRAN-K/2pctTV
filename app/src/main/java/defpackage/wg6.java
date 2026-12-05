package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wg6 extends xg6 {
    @Override // defpackage.xg6
    public final void a(Object obj, long j) {
        ke6 ke6Var = (ke6) ((gg6) ej6.h(obj, j));
        if (ke6Var.R) {
            ke6Var.R = false;
        }
    }

    @Override // defpackage.xg6
    public final void b(Object obj, long j, Object obj2) {
        gg6 gg6VarZzg = (gg6) ej6.h(obj, j);
        gg6 gg6Var = (gg6) ej6.h(obj2, j);
        int size = gg6VarZzg.size();
        int size2 = gg6Var.size();
        if (size > 0 && size2 > 0) {
            if (!((ke6) gg6VarZzg).R) {
                gg6VarZzg = gg6VarZzg.zzg(size2 + size);
            }
            gg6VarZzg.addAll(gg6Var);
        }
        if (size > 0) {
            gg6Var = gg6VarZzg;
        }
        ej6.l(obj, j, gg6Var);
    }
}
