package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class c44 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ rw1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c44(rw1 rw1Var, int i) {
        super(1);
        this.R = i;
        this.S = rw1Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                String strK = this.S.k(((Number) obj).intValue(), "");
                xv1.e(strK, "optString(...)");
                return strK;
            default:
                String strK2 = this.S.k(((Number) obj).intValue(), "");
                xv1.e(strK2, "optString(...)");
                return strK2;
        }
    }
}
