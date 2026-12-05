package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class or4 extends u02 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ye0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ or4(ye0 ye0Var, int i) {
        super(2);
        this.R = i;
        this.S = ye0Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        ye0 ye0Var = this.S;
        switch (i) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                float fFloatValue = ((Number) obj2).floatValue();
                j93 j93Var = j93.a;
                if (Math.abs(j93.r0(ye0Var) - fFloatValue) >= 0.01f) {
                    qw2 qw2Var = pr4.a;
                    pr4.a = new qw2(1, Integer.valueOf(iIntValue));
                    j93.d0(ye0Var, fFloatValue);
                    ye0Var.recreate();
                }
                break;
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                boolean z = ((Number) obj2).floatValue() > 0.5f;
                j93 j93Var2 = j93.a;
                if (z != j93.q0(ye0Var)) {
                    qw2 qw2Var2 = pr4.a;
                    pr4.a = new qw2(2, Integer.valueOf(iIntValue2));
                    j93.c0(ye0Var, z);
                    ye0Var.recreate();
                }
                break;
            default:
                int iIntValue3 = ((Number) obj).intValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                j93 j93Var3 = j93.a;
                if (Math.abs(j93.s0(ye0Var) - fFloatValue2) >= 0.01f) {
                    qw2 qw2Var3 = pr4.a;
                    pr4.a = new qw2(0, Integer.valueOf(iIntValue3));
                    j93.e0(ye0Var, fFloatValue2);
                    ye0Var.recreate();
                }
                break;
        }
        return pu4Var;
    }
}
