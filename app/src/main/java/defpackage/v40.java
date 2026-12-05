package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v40 implements xz {
    public final /* synthetic */ y40 R;

    @Override // defpackage.xz
    public Object D(wz wzVar) {
        String str;
        y40 y40Var = this.R;
        synchronized (y40Var.a) {
            n26.f("Release completer expected to be null", y40Var.k == null);
            y40Var.k = wzVar;
            str = "Release[session=" + y40Var + "]";
        }
        return str;
    }

    public void a() {
        y40 y40Var = this.R;
        synchronized (y40Var.a) {
            try {
                if (y40Var.i == 5) {
                    y40Var.j(y40Var.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
