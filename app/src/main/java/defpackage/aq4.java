package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class aq4 extends u02 implements df1 {
    public final /* synthetic */ boolean R;
    public final /* synthetic */ ArrayList S;
    public final /* synthetic */ ye0 T;
    public final /* synthetic */ List U;
    public final /* synthetic */ ls4 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aq4(boolean z, ArrayList arrayList, ye0 ye0Var, List list, ls4 ls4Var) {
        super(1);
        this.R = z;
        this.S = arrayList;
        this.T = ye0Var;
        this.U = list;
        this.V = ls4Var;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        boolean z = this.R;
        ls4 ls4Var = this.V;
        ye0 ye0Var = this.T;
        if (z && iIntValue == jc0.u(this.S)) {
            a7 a7Var = new a7(ls4Var, 22);
            HashMap map = eq4.a;
            String string = ye0Var.getString(R.string.parental_new_pin);
            xv1.e(string, "getString(...)");
            eq4.a(ye0Var, string, null, null, new bq4(ye0Var, null, a7Var, 0));
        } else {
            int iIntValue2 = ((Number) this.U.get(iIntValue)).intValue();
            if (iIntValue2 < 0) {
                List list = ix2.a;
                ix2.e(ye0Var);
                oi1.a(ye0Var, ls4Var);
            } else {
                List list2 = ix2.a;
                if (ix2.f(ye0Var)) {
                    ix2.l(ye0Var, iIntValue2);
                    oi1.a(ye0Var, ls4Var);
                } else {
                    String string2 = ye0Var.getString(R.string.parental_needs_pin);
                    ou0 ou0Var = new ou0(ye0Var, iIntValue2, ls4Var, 1);
                    HashMap map2 = eq4.a;
                    String string3 = ye0Var.getString(R.string.parental_new_pin);
                    xv1.e(string3, "getString(...)");
                    eq4.a(ye0Var, string3, string2, null, new bq4(ye0Var, null, ou0Var, 0));
                }
            }
        }
        return pu4.a;
    }
}
