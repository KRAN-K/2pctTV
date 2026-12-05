package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class au2 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ hu2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ au2(hu2 hu2Var, int i) {
        super(0);
        this.R = i;
        this.S = hu2Var;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                this.S.d();
                break;
            case 1:
                this.S.c();
                break;
            default:
                this.S.d();
                break;
        }
        return pu4.a;
    }
}
