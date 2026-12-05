package defpackage;

import org.clipbox.player.ui.AccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ AccountActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i3(AccountActivity accountActivity, int i) {
        super(0);
        this.R = i;
        this.S = accountActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        int i2 = 1;
        pu4 pu4Var = pu4.a;
        AccountActivity accountActivity = this.S;
        switch (i) {
            case 0:
                accountActivity.w0 = false;
                pa.d(accountActivity);
                break;
            case 1:
                accountActivity.w0 = false;
                accountActivity.v0 = true;
                break;
            default:
                int i3 = AccountActivity.x0;
                String strD = j93.a.d(accountActivity);
                if (strD != null) {
                    l46.c(pi5.a(accountActivity), null, new k3(accountActivity, strD, null, i2), 3);
                }
                break;
        }
        return pu4Var;
    }
}
