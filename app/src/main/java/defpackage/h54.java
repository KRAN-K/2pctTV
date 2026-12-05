package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h54 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ zs0 S;

    public /* synthetic */ h54(zs0 zs0Var, int i) {
        this.R = i;
        this.S = zs0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                this.S.a();
                break;
            default:
                this.S.b();
                break;
        }
    }
}
