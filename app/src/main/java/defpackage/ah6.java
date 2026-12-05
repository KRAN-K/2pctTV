package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ah6 implements ih6 {
    public final ih6[] a;

    public ah6(ih6... ih6VarArr) {
        this.a = ih6VarArr;
    }

    @Override // defpackage.ih6
    public final ai6 zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            ih6 ih6Var = this.a[i];
            if (ih6Var.zzc(cls)) {
                return ih6Var.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // defpackage.ih6
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
