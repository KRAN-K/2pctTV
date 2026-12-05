package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xn5 implements mo5 {
    public final mo5[] a;

    public xn5(mo5... mo5VarArr) {
        this.a = mo5VarArr;
    }

    @Override // defpackage.mo5
    public final jp5 zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            mo5 mo5Var = this.a[i];
            if (mo5Var.zzc(cls)) {
                return mo5Var.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // defpackage.mo5
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
