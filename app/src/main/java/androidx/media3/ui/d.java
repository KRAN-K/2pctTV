package androidx.media3.ui;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerControlViewLayoutManager S;

    public /* synthetic */ d(PlayerControlViewLayoutManager playerControlViewLayoutManager, int i) {
        this.R = i;
        this.S = playerControlViewLayoutManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                this.S.updateLayoutForSizeChange();
                break;
            case 1:
                this.S.onLayoutWidthChanged();
                break;
            case 2:
                this.S.showAllBars();
                break;
            case 3:
                this.S.hideAllBars();
                break;
            case 4:
                this.S.hideProgressBar();
                break;
            case 5:
                this.S.hideMainBar();
                break;
            default:
                this.S.hideController();
                break;
        }
    }
}
