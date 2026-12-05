package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g54 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ j54 S;

    public /* synthetic */ g54(j54 j54Var, int i) {
        this.R = i;
        this.S = j54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                this.S.a();
                break;
            case 1:
                this.S.b();
                break;
            default:
                j54 j54Var = this.S;
                l54 l54Var = j54Var.r;
                if (l54Var != null) {
                    l54Var.f();
                }
                if (j54Var.q == null) {
                    wz wzVar = j54Var.p;
                    wzVar.d = true;
                    zz zzVar = wzVar.b;
                    if (zzVar != null && zzVar.S.cancel(true)) {
                        wzVar.a = null;
                        wzVar.b = null;
                        wzVar.c = null;
                        break;
                    }
                }
                break;
        }
    }
}
