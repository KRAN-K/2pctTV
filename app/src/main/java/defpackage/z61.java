package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z61 implements b52, ri0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;

    public /* synthetic */ z61(int i, boolean z) {
        this.R = i;
        this.S = z;
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        switch (this.R) {
            case 2:
                ((l73) obj).Z(this.S);
                break;
            case 3:
                ((l73) obj).r0(this.S);
                break;
            default:
                ((l73) obj).v(this.S);
                break;
        }
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        switch (this.R) {
            case 0:
                ((qz2) obj).onShuffleModeEnabledChanged(this.S);
                break;
            default:
                ((qz2) obj).onSkipSilenceEnabledChanged(this.S);
                break;
        }
    }
}
