package defpackage;

import android.content.DialogInterface;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g03 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    public /* synthetic */ g03(int i, PlayerActivity playerActivity) {
        this.R = i;
        this.S = playerActivity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.S;
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.finish();
                break;
            case 1:
                PlayerActivity playerActivity2 = this.S;
                mi3 mi3Var2 = PlayerActivity.b9;
                playerActivity2.C2 = false;
                g71 g71Var = playerActivity2.t0;
                if (g71Var != null) {
                    g71Var.pause();
                }
                playerActivity2.A5 = true;
                playerActivity2.finish();
                break;
            case 2:
                PlayerActivity playerActivity3 = this.S;
                mi3 mi3Var3 = PlayerActivity.b9;
                playerActivity3.C2 = false;
                g71 g71Var2 = playerActivity3.t0;
                if (g71Var2 != null) {
                    g71Var2.pause();
                }
                playerActivity3.A5 = true;
                playerActivity3.finish();
                break;
            default:
                PlayerActivity playerActivity4 = this.S;
                mi3 mi3Var4 = PlayerActivity.b9;
                tz3 tz3Var = playerActivity4.c7;
                if (tz3Var != null) {
                    tz3Var.d(null);
                }
                PlayerActivity.c9 = 0;
                playerActivity4.finish();
                break;
        }
    }
}
