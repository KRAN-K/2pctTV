package defpackage;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.datepicker.c;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q92 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ c S;
    public final /* synthetic */ u92 T;

    public /* synthetic */ q92(u92 u92Var, c cVar, int i) {
        this.R = i;
        this.T = u92Var;
        this.S = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.R) {
            case 0:
                u92 u92Var = this.T;
                int iD1 = ((LinearLayoutManager) u92Var.S0.getLayoutManager()).d1() - 1;
                if (iD1 >= 0) {
                    Calendar calendarA = ew4.a(this.S.a.R.R);
                    calendarA.add(2, iD1);
                    u92Var.J(new om2(calendarA));
                }
                break;
            default:
                u92 u92Var2 = this.T;
                int iC1 = ((LinearLayoutManager) u92Var2.S0.getLayoutManager()).c1() + 1;
                if (iC1 < u92Var2.S0.getAdapter().getItemCount()) {
                    Calendar calendarA2 = ew4.a(this.S.a.R.R);
                    calendarA2.add(2, iC1);
                    u92Var2.J(new om2(calendarA2));
                }
                break;
        }
    }
}
