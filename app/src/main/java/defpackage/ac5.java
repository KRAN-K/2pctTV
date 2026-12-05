package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ac5 implements hc5 {
    public final hc5[] a;

    public ac5(hc5... hc5VarArr) {
        this.a = hc5VarArr;
    }

    @Override // defpackage.hc5
    public final pc5 zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            hc5 hc5Var = this.a[i];
            if (hc5Var.zzc(cls)) {
                return hc5Var.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // defpackage.hc5
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
