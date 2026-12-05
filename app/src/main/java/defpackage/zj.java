package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zj implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ Object V;

    public /* synthetic */ zj(Object obj, String str, long j, long j2, int i) {
        this.R = i;
        this.V = obj;
        this.S = str;
        this.T = j;
        this.U = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        Object obj = this.V;
        switch (i) {
            case 0:
                ck ckVar = (ck) ((t65) obj).T;
                int i2 = lw4.a;
                ap0 ap0Var = ((d71) ckVar).R.j0;
                final u9 u9VarP = ap0Var.p();
                final int i3 = 0;
                final String str = this.S;
                final long j = this.U;
                final long j2 = this.T;
                ap0Var.q(u9VarP, 1008, new b52(u9VarP, str, j, j2, i3) { // from class: uo0
                    public final /* synthetic */ int R;
                    public final /* synthetic */ u9 S;
                    public final /* synthetic */ String T;
                    public final /* synthetic */ long U;

                    {
                        this.R = i3;
                    }

                    @Override // defpackage.b52
                    public final void invoke(Object obj2) {
                        v9 v9Var = (v9) obj2;
                        switch (this.R) {
                            case 0:
                                v9Var.getClass();
                                v9Var.k(this.S, this.T, this.U);
                                break;
                            default:
                                v9Var.getClass();
                                v9Var.r(this.S, this.T, this.U);
                                break;
                        }
                    }
                });
                break;
            default:
                d71 d71Var = (d71) ((h93) obj).T;
                int i4 = lw4.a;
                ap0 ap0Var2 = d71Var.R.j0;
                final u9 u9VarP2 = ap0Var2.p();
                final int i5 = 1;
                final String str2 = this.S;
                final long j3 = this.U;
                final long j4 = this.T;
                ap0Var2.q(u9VarP2, 1016, new b52(u9VarP2, str2, j3, j4, i5) { // from class: uo0
                    public final /* synthetic */ int R;
                    public final /* synthetic */ u9 S;
                    public final /* synthetic */ String T;
                    public final /* synthetic */ long U;

                    {
                        this.R = i5;
                    }

                    @Override // defpackage.b52
                    public final void invoke(Object obj2) {
                        v9 v9Var = (v9) obj2;
                        switch (this.R) {
                            case 0:
                                v9Var.getClass();
                                v9Var.k(this.S, this.T, this.U);
                                break;
                            default:
                                v9Var.getClass();
                                v9Var.r(this.S, this.T, this.U);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
