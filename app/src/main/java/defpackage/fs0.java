package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fs0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ r54 S;

    public /* synthetic */ fs0(r54 r54Var, int i) {
        this.R = i;
        this.S = r54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                this.S.c();
                break;
            default:
                this.S.f.cancel(true);
                break;
        }
    }
}
