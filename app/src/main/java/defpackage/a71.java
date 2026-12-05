package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a71 implements c52, b52 {
    public final /* synthetic */ int R;
    public final /* synthetic */ g71 S;

    public /* synthetic */ a71(g71 g71Var, int i) {
        this.R = i;
        this.S = g71Var;
    }

    @Override // defpackage.c52
    public void e(Object obj, db1 db1Var) {
        ((qz2) obj).onEvents(this.S.X, new pz2(db1Var));
    }

    @Override // defpackage.b52
    public void invoke(Object obj) {
        qz2 qz2Var = (qz2) obj;
        switch (this.R) {
            case 2:
                qz2Var.onPlaylistMetadataChanged(this.S.F0);
                break;
            default:
                qz2Var.onAvailableCommandsChanged(this.S.D0);
                break;
        }
    }
}
