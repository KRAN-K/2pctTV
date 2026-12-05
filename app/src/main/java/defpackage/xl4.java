package defpackage;

import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xl4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ TvAccountActivity S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xl4(TvAccountActivity tvAccountActivity, String str, int i) {
        super(1);
        this.R = i;
        this.S = tvAccountActivity;
        this.T = str;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        switch (i) {
            case 0:
                List list = (List) obj;
                xv1.f(list, "values");
                String str = (String) ic0.V(list);
                String string = str != null ? c24.p0(str).toString() : null;
                String strM0 = c24.m0(32, string != null ? string : "");
                String str2 = this.T;
                TvAccountActivity tvAccountActivity = this.S;
                wl4 wl4Var = new wl4(str2, strM0, tvAccountActivity, null, 0);
                int i2 = TvAccountActivity.T0;
                tvAccountActivity.I(wl4Var);
                break;
            case 1:
                List list2 = (List) obj;
                xv1.f(list2, "values");
                String str3 = (String) list2.get(0);
                String str4 = (String) list2.get(1);
                String str5 = (String) list2.get(2);
                boolean zJ = c24.J(str3);
                TvAccountActivity tvAccountActivity2 = this.S;
                if (zJ || c24.J(str4)) {
                    TvAccountActivity.z(tvAccountActivity2, R.string.msg_username_password_required);
                } else if (!xv1.a(str4, str5)) {
                    TvAccountActivity.z(tvAccountActivity2, R.string.msg_passwords_no_match);
                } else {
                    String str6 = this.T;
                    TvAccountActivity tvAccountActivity3 = this.S;
                    vl4 vl4Var = new vl4(str6, str3, str4, tvAccountActivity3, null);
                    int i3 = TvAccountActivity.T0;
                    tvAccountActivity3.I(vl4Var);
                }
                break;
            case 2:
                List list3 = (List) obj;
                xv1.f(list3, "values");
                String str7 = (String) ic0.V(list3);
                String string2 = str7 != null ? c24.p0(str7).toString() : null;
                String str8 = string2 == null ? "" : string2;
                boolean zJ2 = c24.J(str8);
                TvAccountActivity tvAccountActivity4 = this.S;
                if (!zJ2) {
                    wl4 wl4Var2 = new wl4(this.T, str8, tvAccountActivity4, null, 1);
                    int i4 = TvAccountActivity.T0;
                    tvAccountActivity4.I(wl4Var2);
                } else {
                    TvAccountActivity.z(tvAccountActivity4, R.string.msg_username_empty);
                }
                break;
            case 3:
                List list4 = (List) obj;
                xv1.f(list4, "values");
                String str9 = (String) ic0.V(list4);
                String str10 = str9 == null ? "" : str9;
                boolean zJ3 = c24.J(str10);
                TvAccountActivity tvAccountActivity5 = this.S;
                if (!zJ3) {
                    wl4 wl4Var3 = new wl4(this.T, str10, tvAccountActivity5, null, 2);
                    int i5 = TvAccountActivity.T0;
                    tvAccountActivity5.I(wl4Var3);
                } else {
                    TvAccountActivity.z(tvAccountActivity5, R.string.msg_username_password_required);
                }
                break;
            default:
                List list5 = (List) obj;
                xv1.f(list5, "values");
                String str11 = (String) list5.get(0);
                boolean zJ4 = c24.J(str11);
                TvAccountActivity tvAccountActivity6 = this.S;
                if (!zJ4) {
                    wl4 wl4Var4 = new wl4(this.T, str11, tvAccountActivity6, null, 3);
                    int i6 = TvAccountActivity.T0;
                    tvAccountActivity6.I(wl4Var4);
                } else {
                    TvAccountActivity.z(tvAccountActivity6, R.string.account_current_password_hint);
                }
                break;
        }
        return pu4Var;
    }
}
