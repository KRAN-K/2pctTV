package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zo0 implements b52 {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ bz4 S;

    public /* synthetic */ zo0(u9 u9Var, bz4 bz4Var) {
        this.S = bz4Var;
    }

    @Override // defpackage.b52
    public final void invoke(Object obj) {
        switch (this.R) {
            case 0:
                bz4 bz4Var = this.S;
                ((v9) obj).onVideoSizeChanged(bz4Var);
                int i = bz4Var.a;
                break;
            default:
                ((qz2) obj).onVideoSizeChanged(this.S);
                break;
        }
    }

    public /* synthetic */ zo0(bz4 bz4Var) {
        this.S = bz4Var;
    }
}
