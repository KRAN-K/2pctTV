package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t40 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ m40 S;

    public /* synthetic */ t40(m40 m40Var, int i) {
        this.R = i;
        this.S = m40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                this.S.e();
                break;
            case 1:
                m40 m40Var = this.S;
                if (m40Var != null) {
                    m40Var.e();
                }
                break;
            default:
                this.S.e();
                break;
        }
    }
}
