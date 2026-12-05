package defpackage;

import android.content.Intent;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.DevicesActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r93 extends u02 implements bf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ PremiumActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r93(PremiumActivity premiumActivity, int i) {
        super(0);
        this.R = i;
        this.S = premiumActivity;
    }

    @Override // defpackage.bf1
    public final Object invoke() throws Exception {
        int i = this.R;
        int i2 = 6;
        pu4 pu4Var = pu4.a;
        PremiumActivity premiumActivity = this.S;
        switch (i) {
            case 0:
                q5 q5Var = premiumActivity.t0;
                Intent intentPutExtra = new Intent(premiumActivity, (Class<?>) ScanQrActivity.class).putExtra("mode", "voucher");
                xv1.e(intentPutExtra, "putExtra(...)");
                q5Var.a(intentPutExtra);
                return pu4Var;
            case 1:
                go goVar = premiumActivity.s0;
                if (goVar == null || goVar.m) {
                    PremiumActivity.O(premiumActivity, null, null, 3);
                } else {
                    premiumActivity.L(null);
                }
                return pu4Var;
            case 2:
                PremiumActivity.O(premiumActivity, null, null, 3);
                return pu4Var;
            case 3:
                return Boolean.valueOf(c96.c(premiumActivity));
            case 4:
                if (!PremiumActivity.x(premiumActivity, "https://azte.co/")) {
                    PremiumActivity.B(premiumActivity, "https://azte.co/");
                }
                return pu4Var;
            case 5:
                if (PremiumActivity.R(premiumActivity.s0)) {
                    PremiumActivity.C(premiumActivity, null);
                } else {
                    PremiumActivity.W(premiumActivity, false, null, 6);
                }
                return pu4Var;
            case 6:
                PremiumActivity.w(premiumActivity);
                return pu4Var;
            case 7:
                if (PremiumActivity.R(premiumActivity.s0)) {
                    String strD = j93.a.d(premiumActivity);
                    if (strD != null && !premiumActivity.D0) {
                        premiumActivity.D0 = true;
                        l46.c(pi5.a(premiumActivity), null, new j3(premiumActivity, strD, (qj0) null), 3);
                    }
                } else {
                    mi3 mi3Var = xx2.a;
                    if (xx2.d(premiumActivity, "voucher")) {
                        PremiumActivity.W(premiumActivity, false, new r93(premiumActivity, i2), 2);
                    } else {
                        PremiumActivity.w(premiumActivity);
                    }
                }
                return pu4Var;
            case 8:
                f74 f74Var = pa.a;
                pa.f(premiumActivity, new Intent(premiumActivity, (Class<?>) AccountActivity.class));
                return pu4Var;
            case 9:
                f74 f74Var2 = pa.a;
                pa.f(premiumActivity, new Intent(premiumActivity, (Class<?>) DevicesActivity.class));
                return pu4Var;
            case 10:
                PremiumActivity.W(premiumActivity, true, null, 6);
                return pu4Var;
            case 11:
                PremiumActivity.y(premiumActivity);
                return pu4Var;
            case 12:
                mi3 mi3Var2 = xx2.a;
                if (xx2.d(premiumActivity, "crypto")) {
                    PremiumActivity.W(premiumActivity, true, new r93(premiumActivity, 11), 2);
                } else {
                    PremiumActivity.y(premiumActivity);
                }
                return pu4Var;
            case 13:
                PremiumActivity.W(premiumActivity, true, null, 4);
                return pu4Var;
            case 14:
                PremiumActivity.y(premiumActivity);
                return pu4Var;
            case 15:
                mi3 mi3Var3 = xx2.a;
                if (xx2.d(premiumActivity, "cashapp")) {
                    r93 r93Var = new r93(premiumActivity, 14);
                    int i3 = PremiumActivity.G0;
                    premiumActivity.V(true, true, r93Var);
                } else {
                    PremiumActivity.y(premiumActivity);
                }
                return pu4Var;
            case 16:
                PremiumActivity.x(premiumActivity, "https://azte.co/buy");
                return pu4Var;
            default:
                if (!PremiumActivity.x(premiumActivity, "https://azte.co/")) {
                    PremiumActivity.B(premiumActivity, "https://azte.co/");
                }
                return pu4Var;
        }
    }
}
