package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w61 implements b52, ri0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ float S;

    public /* synthetic */ w61(float f, int i) {
        this.R = i;
        this.S = f;
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        switch (this.R) {
            case 1:
                ((l73) obj).d(this.S);
                break;
            default:
                ((l73) obj).U(this.S);
                break;
        }
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        ((qz2) obj).onVolumeChanged(this.S);
    }
}
