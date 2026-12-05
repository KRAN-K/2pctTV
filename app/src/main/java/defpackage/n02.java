package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n02 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ mz S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n02(mz mzVar, int i) {
        super(1);
        this.R = i;
        this.S = mzVar;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                this.S.cancel();
                break;
            case 1:
                this.S.cancel();
                break;
            default:
                this.S.cancel();
                break;
        }
        return pu4.a;
    }
}
