package defpackage;

import android.app.Activity;
import android.content.Intent;
import org.clipbox.player.ui.AccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qb3 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ fv S;
    public final /* synthetic */ Activity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qb3(fv fvVar, Activity activity, int i) {
        super(0);
        this.R = i;
        this.S = fvVar;
        this.T = activity;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Activity activity = this.T;
        fv fvVar = this.S;
        switch (i) {
            case 0:
                fvVar.dismiss();
                f74 f74Var = pa.a;
                pa.f(activity, new Intent(activity, (Class<?>) AccountActivity.class));
                break;
            default:
                fvVar.dismiss();
                v01.o(activity, null, new a7(activity, 10), 6);
                break;
        }
        return pu4Var;
    }
}
