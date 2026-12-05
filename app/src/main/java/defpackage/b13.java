package defpackage;

import android.content.DialogInterface;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b13 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    public /* synthetic */ b13(int i, PlayerActivity playerActivity) {
        this.R = i;
        this.S = playerActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.R;
        PlayerActivity playerActivity = this.S;
        switch (i) {
            case 0:
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.C2 = false;
                break;
            case 1:
                mi3 mi3Var2 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                playerActivity.C2 = false;
                break;
            case 2:
                mi3 mi3Var3 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                if (!playerActivity.isFinishing() && !playerActivity.isDestroyed()) {
                    playerActivity.V4();
                    break;
                }
                break;
            default:
                mi3 mi3Var4 = PlayerActivity.b9;
                xv1.f(playerActivity, "this$0");
                if (!playerActivity.isFinishing() && !playerActivity.isDestroyed()) {
                    playerActivity.V4();
                    break;
                }
                break;
        }
    }
}
