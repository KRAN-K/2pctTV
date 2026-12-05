package defpackage;

import android.view.View;
import org.clipbox.player.ui.SearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class db0 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ db0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                gb0 gb0Var = (gb0) obj;
                gb0Var.s(gb0Var.t());
                break;
            case 1:
                jz0 jz0Var = (jz0) obj;
                jz0Var.l = z;
                jz0Var.p();
                if (!z) {
                    jz0Var.s(false);
                    jz0Var.m = false;
                }
                break;
            case 2:
                wh3 wh3Var = (wh3) obj;
                xv1.f(wh3Var, "$linkIdx");
                if (z) {
                    wh3Var.R = 0;
                }
                break;
            default:
                SearchActivity searchActivity = (SearchActivity) obj;
                int i2 = SearchActivity.S0;
                xv1.f(searchActivity, "this$0");
                if (z) {
                    searchActivity.E();
                }
                break;
        }
    }
}
