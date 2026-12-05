package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ho4 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ lo4 T;
    public final /* synthetic */ ArrayList U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ho4(int i, lo4 lo4Var, ArrayList arrayList, int i2) {
        super(1);
        this.R = i2;
        this.S = i;
        this.T = lo4Var;
        this.U = arrayList;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        String string;
        switch (this.R) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue != this.S) {
                    String str = (String) ((qw2) this.U.get(iIntValue)).S;
                    lo4 lo4Var = this.T;
                    lo4Var.J0 = str;
                    TextView textView = lo4Var.R0;
                    if (textView != null) {
                        if (str == null || (string = ex.b(lo4Var, str)) == null) {
                            string = lo4Var.getString(R.string.browse_country);
                        }
                        textView.setText(string);
                    }
                    lo4Var.C(true, false);
                }
                break;
            default:
                int iIntValue2 = ((Number) obj).intValue();
                if (iIntValue2 != this.S) {
                    cx cxVar = (cx) ((qw2) this.U.get(iIntValue2)).S;
                    lo4 lo4Var2 = this.T;
                    lo4Var2.I0 = cxVar;
                    lo4Var2.v0();
                    lo4Var2.C(lo4Var2.B(), false);
                }
                break;
        }
        return pu4.a;
    }
}
