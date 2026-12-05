package defpackage;

import android.content.DialogInterface;
import android.os.SystemClock;
import android.view.WindowManager;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uz2 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;

    public /* synthetic */ uz2(int i, PlayerActivity playerActivity) {
        this.R = i;
        this.S = playerActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.S;
                mi3 mi3Var = PlayerActivity.b9;
                WindowManager.LayoutParams attributes = playerActivity.getWindow().getAttributes();
                attributes.screenBrightness = -1.0f;
                playerActivity.getWindow().setAttributes(attributes);
                playerActivity.q3 = playerActivity.F3();
                try {
                    j93 j93Var = j93.a;
                    j93.v(playerActivity).edit().remove(playerActivity.Q0()).apply();
                } catch (Throwable th) {
                    o56.a(th);
                    return;
                }
                break;
            case 1:
                PlayerActivity playerActivity2 = this.S;
                mi3 mi3Var2 = PlayerActivity.b9;
                playerActivity2.w1(true);
                break;
            case 2:
                PlayerActivity playerActivity3 = this.S;
                mi3 mi3Var3 = PlayerActivity.b9;
                tz3 tz3Var = playerActivity3.c7;
                if (tz3Var != null) {
                    tz3Var.d(null);
                }
                PlayerActivity.c9 = 0;
                PlayerActivity.d9 = SystemClock.elapsedRealtime();
                playerActivity3.e2();
                break;
            case 3:
                PlayerActivity playerActivity4 = this.S;
                mi3 mi3Var4 = PlayerActivity.b9;
                tz3 tz3Var2 = playerActivity4.c7;
                if (tz3Var2 != null) {
                    tz3Var2.d(null);
                }
                PlayerActivity.c9 = 0;
                playerActivity4.finish();
                break;
            case 4:
                PlayerActivity playerActivity5 = this.S;
                mi3 mi3Var5 = PlayerActivity.b9;
                xv1.f(playerActivity5, "this$0");
                playerActivity5.I7 = 0L;
                playerActivity5.m4();
                playerActivity5.r5();
                break;
            default:
                PlayerActivity playerActivity6 = this.S;
                mi3 mi3Var6 = PlayerActivity.b9;
                xv1.f(playerActivity6, "this$0");
                playerActivity6.r5();
                break;
        }
    }
}
