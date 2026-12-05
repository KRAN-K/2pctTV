package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f54 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ k54 S;

    public /* synthetic */ f54(k54 k54Var, int i) {
        this.R = i;
        this.S = k54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                a66.d().execute(new f54(this.S, 1));
                break;
            default:
                k54 k54Var = this.S;
                if (!k54Var.n) {
                    k54Var.d();
                }
                break;
        }
    }
}
