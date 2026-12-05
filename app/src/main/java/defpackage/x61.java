package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x61 implements b52, ri0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    public /* synthetic */ x61(int i, int i2, int i3) {
        this.R = i3;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        switch (this.R) {
            case 1:
                ((l73) obj).K(this.S, this.T);
                break;
            default:
                ((l73) obj).w0(this.S, this.T);
                break;
        }
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        ((qz2) obj).onSurfaceSizeChanged(this.S, this.T);
    }
}
