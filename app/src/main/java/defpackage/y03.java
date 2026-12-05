package defpackage;

import android.app.Dialog;
import android.view.View;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y03 implements View.OnClickListener {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ yh3 S;
    public final /* synthetic */ u02 T;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y03(bf1 bf1Var, yh3 yh3Var) {
        this.T = (u02) bf1Var;
        this.S = yh3Var;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [bf1, u02] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.R;
        ?? r0 = this.T;
        yh3 yh3Var = this.S;
        switch (i) {
            case 0:
                mi3 mi3Var = PlayerActivity.b9;
                r0.invoke();
                k9 k9Var = (k9) yh3Var.R;
                if (k9Var != null) {
                    k9Var.dismiss();
                }
                break;
            default:
                int i2 = PremiumActivity.G0;
                Dialog dialog = (Dialog) yh3Var.R;
                if (dialog != null) {
                    dialog.dismiss();
                }
                r0.invoke();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y03(yh3 yh3Var, bf1 bf1Var) {
        this.S = yh3Var;
        this.T = (u02) bf1Var;
    }
}
