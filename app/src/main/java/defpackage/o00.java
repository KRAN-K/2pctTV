package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o00 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ x00 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ it3 U;
    public final /* synthetic */ xv4 V;
    public final /* synthetic */ nm W;
    public final /* synthetic */ List X;

    public /* synthetic */ o00(x00 x00Var, String str, it3 it3Var, xv4 xv4Var, nm nmVar, List list, int i) {
        this.R = i;
        this.S = x00Var;
        this.T = str;
        this.U = it3Var;
        this.V = xv4Var;
        this.W = nmVar;
        this.X = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                x00 x00Var = this.S;
                String str = this.T;
                it3 it3Var = this.U;
                xv4 xv4Var = this.V;
                nm nmVar = this.W;
                List list = this.X;
                x00Var.t("Use case " + str + " RESET");
                x00Var.R.e(str, it3Var, xv4Var, nmVar, list);
                x00Var.p();
                x00Var.D();
                x00Var.K();
                if (x00Var.y0 == 9) {
                    x00Var.B();
                }
                break;
            case 1:
                x00 x00Var2 = this.S;
                String str2 = this.T;
                it3 it3Var2 = this.U;
                xv4 xv4Var2 = this.V;
                nm nmVar2 = this.W;
                List list2 = this.X;
                x00Var2.t("Use case " + str2 + " UPDATED");
                x00Var2.R.e(str2, it3Var2, xv4Var2, nmVar2, list2);
                x00Var2.K();
                break;
            default:
                x00 x00Var3 = this.S;
                String str3 = this.T;
                it3 it3Var3 = this.U;
                xv4 xv4Var3 = this.V;
                nm nmVar3 = this.W;
                List list3 = this.X;
                x00Var3.t("Use case " + str3 + " ACTIVE");
                LinkedHashMap linkedHashMap = x00Var3.R.R;
                vv4 vv4Var = (vv4) linkedHashMap.get(str3);
                if (vv4Var == null) {
                    vv4Var = new vv4(it3Var3, xv4Var3, nmVar3, list3);
                    linkedHashMap.put(str3, vv4Var);
                }
                vv4Var.f = true;
                x00Var3.R.e(str3, it3Var3, xv4Var3, nmVar3, list3);
                x00Var3.K();
                break;
        }
    }
}
