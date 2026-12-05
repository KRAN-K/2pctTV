package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yz extends f2 {
    public final /* synthetic */ zz Y;

    public yz(zz zzVar) {
        this.Y = zzVar;
    }

    @Override // defpackage.f2
    public final String g() {
        wz wzVar = (wz) this.Y.R.get();
        if (wzVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + wzVar.a + "]";
    }
}
