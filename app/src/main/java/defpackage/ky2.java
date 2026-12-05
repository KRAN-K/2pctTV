package defpackage;

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvSearchActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ky2 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ky2(int i, lo4 lo4Var, List list, int i2) {
        super(1);
        this.R = i2;
        this.S = i;
        this.T = lo4Var;
        this.U = list;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Type inference failed for: r2v1, types: [bf1, u02] */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Object obj2 = this.U;
        int i2 = this.S;
        Context context = this.T;
        switch (i) {
            case 0:
                String str = (String) obj;
                xv1.f(str, "name");
                CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
                cw4.h(context, i2, str);
                ((u02) obj2).invoke();
                break;
            case 1:
                List list = (List) obj;
                xv1.f(list, "partial");
                PlayerActivity playerActivity = (PlayerActivity) context;
                if (!playerActivity.isFinishing() && !playerActivity.isDestroyed() && i2 == playerActivity.r1) {
                    playerActivity.z3((String) obj2, list);
                }
                break;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                List list2 = (List) obj2;
                lo4 lo4Var = (lo4) context;
                if (iIntValue != i2) {
                    lo4Var.K0 = (String) ((qw2) list2.get(iIntValue)).S;
                    String string = (String) ((qw2) list2.get(iIntValue)).R;
                    lo4Var.b1 = string;
                    TextView textView = lo4Var.P0;
                    if (textView != null) {
                        if (string == null) {
                            string = lo4Var.getString(R.string.browse_genre);
                        } else {
                            if (lo4Var.K0 == null) {
                                string = null;
                            }
                            if (string == null) {
                                string = lo4Var.getString(R.string.browse_genre);
                            }
                        }
                        textView.setText(string);
                    }
                    lo4Var.C(lo4Var.B(), false);
                }
                break;
            default:
                int iIntValue2 = ((Number) obj).intValue();
                TvSearchActivity tvSearchActivity = (TvSearchActivity) context;
                if (iIntValue2 != i2) {
                    tvSearchActivity.y1 = (cx) ((qw2) ((ArrayList) obj2).get(iIntValue2)).S;
                    tvSearchActivity.P0();
                    tvSearchActivity.w0();
                }
                break;
        }
        return pu4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky2(int i, String str, PlayerActivity playerActivity) {
        super(1);
        this.R = 1;
        this.T = playerActivity;
        this.S = i;
        this.U = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ky2(Context context, int i, bf1 bf1Var) {
        super(1);
        this.R = 0;
        this.T = context;
        this.S = i;
        this.U = (u02) bf1Var;
    }
}
