package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hv0 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ bf1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hv0(bf1 bf1Var, int i) {
        super(0);
        this.R = i;
        this.S = bf1Var;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        switch (this.R) {
            case 0:
                bf1 bf1Var = this.S;
                if (bf1Var != null) {
                    bf1Var.invoke();
                }
                return pu4.a;
            case 1:
                return Boolean.valueOf(!((Boolean) this.S.invoke()).booleanValue());
            case 2:
                return Boolean.valueOf(!((Boolean) this.S.invoke()).booleanValue());
            case 3:
                bf1 bf1Var2 = this.S;
                if (bf1Var2 != null) {
                    bf1Var2.invoke();
                }
                return pu4.a;
            case 4:
                this.S.invoke();
                return Boolean.TRUE;
            default:
                this.S.invoke();
                return Boolean.FALSE;
        }
    }
}
