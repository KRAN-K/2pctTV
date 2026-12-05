package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.clipbox.player.ui.CategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class b70 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ CategoryActivity S;
    public final /* synthetic */ ArrayList T;
    public final /* synthetic */ TextView U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b70(CategoryActivity categoryActivity, ArrayList arrayList, TextView textView, int i) {
        super(1);
        this.R = i;
        this.S = categoryActivity;
        this.T = arrayList;
        this.U = textView;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                ArrayList arrayList = this.T;
                String str = (String) ((qw2) arrayList.get(iIntValue)).S;
                CategoryActivity categoryActivity = this.S;
                categoryActivity.J0 = str;
                categoryActivity.K0 = (String) ((qw2) arrayList.get(iIntValue)).R;
                CategoryActivity.Q(this.U, categoryActivity);
                categoryActivity.J();
                break;
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                ArrayList arrayList2 = this.T;
                cx cxVar = (cx) ((qw2) arrayList2.get(iIntValue2)).S;
                CategoryActivity categoryActivity2 = this.S;
                categoryActivity2.H0 = cxVar;
                CategoryActivity.R(this.U, arrayList2, categoryActivity2);
                categoryActivity2.x();
                break;
            default:
                String str2 = (String) ((qw2) this.T.get(((Number) obj).intValue())).S;
                CategoryActivity categoryActivity3 = this.S;
                categoryActivity3.I0 = str2;
                CategoryActivity.P(this.U, categoryActivity3);
                categoryActivity3.J();
                break;
        }
        return pu4.a;
    }
}
