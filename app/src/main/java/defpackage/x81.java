package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x81 extends u02 implements df1 {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ long S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x81(long j, tw1 tw1Var) {
        super(1);
        this.S = j;
        this.T = tw1Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        long j = this.S;
        Object obj2 = this.T;
        switch (i) {
            case 0:
                return Boolean.valueOf(j - ((tw1) obj2).u(0L, (String) obj) < 604800000);
            default:
                if (((Boolean) obj).booleanValue()) {
                    j93 j93Var = j93.a;
                    j93.v((Context) obj2).edit().putLong("last_cfg_version", j).apply();
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x81(Context context, long j) {
        super(1);
        this.T = context;
        this.S = j;
    }
}
