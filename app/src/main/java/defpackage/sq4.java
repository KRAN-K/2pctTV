package defpackage;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvDevicesActivity;
import org.clipbox.player.tv.TvPremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sq4 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvPremiumActivity S;

    public /* synthetic */ sq4(TvPremiumActivity tvPremiumActivity, int i) {
        this.R = i;
        this.S = tvPremiumActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        int i = this.R;
        TvPremiumActivity tvPremiumActivity = this.S;
        switch (i) {
            case 0:
                int i2 = TvPremiumActivity.g1;
                TvPremiumActivity tvPremiumActivity2 = this.S;
                String string = tvPremiumActivity2.getString(R.string.about_terms_title);
                xv1.e(string, "getString(...)");
                df6.r(tvPremiumActivity2, string, tvPremiumActivity2.getString(R.string.terms_full), null, null, null, null, null, null, null, null, 4088);
                return;
            case 1:
                int i3 = TvPremiumActivity.g1;
                if (tvPremiumActivity.L0 || tvPremiumActivity.M0) {
                    tvPremiumActivity.L0 = false;
                    tvPremiumActivity.M0 = false;
                    tvPremiumActivity.B();
                }
                mi3 mi3Var = xx2.a;
                if (xx2.d(tvPremiumActivity, "tv_crypto")) {
                    tvPremiumActivity.D();
                    return;
                }
                return;
            case 2:
                int i4 = TvPremiumActivity.g1;
                if (!tvPremiumActivity.M0) {
                    tvPremiumActivity.L0 = false;
                    tvPremiumActivity.M0 = true;
                    tvPremiumActivity.B();
                }
                mi3 mi3Var2 = xx2.a;
                if (xx2.d(tvPremiumActivity, "tv_cashapp")) {
                    tvPremiumActivity.D();
                    return;
                }
                return;
            case 3:
                int i5 = TvPremiumActivity.g1;
                if (tvPremiumActivity.L0) {
                    return;
                }
                tvPremiumActivity.L0 = true;
                tvPremiumActivity.M0 = false;
                go goVar = tvPremiumActivity.J0;
                if (goVar == null || goVar.n || !goVar.o || !goVar.m) {
                    mi3 mi3Var3 = xx2.a;
                    if (xx2.d(tvPremiumActivity, "tv_voucher")) {
                        TextView textView = tvPremiumActivity.F0;
                        if (textView == null) {
                            xv1.q("methodVoucher");
                            throw null;
                        }
                        textView.post(new tq4(tvPremiumActivity, 1));
                    }
                }
                go goVar2 = tvPremiumActivity.J0;
                if (goVar2 != null && !goVar2.l && !xv1.a(tvPremiumActivity.W0, "founders")) {
                    tvPremiumActivity.W0 = "founders";
                    tvPremiumActivity.X0 = null;
                    tvPremiumActivity.K0 = null;
                    tvPremiumActivity.S0.j(pu4.a);
                }
                tvPremiumActivity.B();
                return;
            case 4:
                int i6 = TvPremiumActivity.g1;
                xv1.f(tvPremiumActivity, "this$0");
                tvPremiumActivity.D();
                return;
            case 5:
                int i7 = TvPremiumActivity.g1;
                xv1.f(tvPremiumActivity, "this$0");
                tvPremiumActivity.startActivity(new Intent(tvPremiumActivity, (Class<?>) TvAccountActivity.class));
                return;
            default:
                int i8 = TvPremiumActivity.g1;
                xv1.f(tvPremiumActivity, "this$0");
                tvPremiumActivity.startActivity(new Intent(tvPremiumActivity, (Class<?>) TvDevicesActivity.class));
                return;
        }
    }
}
