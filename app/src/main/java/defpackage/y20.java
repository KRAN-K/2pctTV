package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y20 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ z20 S;
    public final /* synthetic */ String T;

    public /* synthetic */ y20(z20 z20Var, String str, int i) {
        this.R = i;
        this.S = z20Var;
        this.T = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                this.S.b.onCameraAvailable(this.T);
                break;
            default:
                this.S.b.onCameraUnavailable(this.T);
                break;
        }
    }
}
