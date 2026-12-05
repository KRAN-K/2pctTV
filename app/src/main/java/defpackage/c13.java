package defpackage;

import android.view.View;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c13 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ k9 T;

    public /* synthetic */ c13(PlayerActivity playerActivity, k9 k9Var, int i) {
        this.R = i;
        this.S = playerActivity;
        this.T = k9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.S;
                k9 k9Var = this.T;
                mi3 mi3Var = PlayerActivity.b9;
                playerActivity.J6 = true;
                try {
                    k9Var.dismiss();
                } catch (Throwable th) {
                    o56.a(th);
                }
                try {
                    rm1 rm1Var = rm1.h;
                    ed6.d();
                } catch (Throwable th2) {
                    o56.a(th2);
                }
                playerActivity.w1(true);
                break;
            default:
                PlayerActivity playerActivity2 = this.S;
                k9 k9Var2 = this.T;
                mi3 mi3Var2 = PlayerActivity.b9;
                xv1.f(playerActivity2, "this$0");
                xv1.f(k9Var2, "$dlg");
                playerActivity2.Q8 = false;
                k9Var2.dismiss();
                break;
        }
    }
}
