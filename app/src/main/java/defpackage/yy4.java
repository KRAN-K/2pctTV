package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yy4 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ h93 S;

    public /* synthetic */ yy4(int i, long j, h93 h93Var) {
        this.R = 0;
        this.S = h93Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        h93 h93Var = this.S;
        switch (i) {
            case 0:
                d71 d71Var = (d71) h93Var.T;
                int i2 = lw4.a;
                ap0 ap0Var = d71Var.R.j0;
                ap0Var.q(ap0Var.h((aj2) ap0Var.U.e), 1021, new i2(27));
                break;
            case 1:
                d71 d71Var2 = (d71) h93Var.T;
                int i3 = lw4.a;
                ap0 ap0Var2 = d71Var2.R.j0;
                ap0Var2.q(ap0Var2.p(), 1015, new wo0(4));
                break;
            default:
                d71 d71Var3 = (d71) h93Var.T;
                int i4 = lw4.a;
                ap0 ap0Var3 = d71Var3.R.j0;
                ap0Var3.q(ap0Var3.p(), 1019, new i2(23));
                break;
        }
    }

    public /* synthetic */ yy4(h93 h93Var, Object obj, int i) {
        this.R = i;
        this.S = h93Var;
    }
}
