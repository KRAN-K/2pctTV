package defpackage;

import android.os.SystemClock;
import java.io.IOException;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s23 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ String T;

    public /* synthetic */ s23(int i, String str, PlayerActivity playerActivity) {
        this.R = i;
        this.S = playerActivity;
        this.T = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.S;
                c5 c5Var = playerActivity.q0;
                if (c5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                c5Var.g.setVisibility(8);
                playerActivity.W3(this.T);
                return;
            default:
                PlayerActivity playerActivity2 = this.S;
                xv1.f(playerActivity2, "this$0");
                String str = this.T;
                xv1.f(str, "$key");
                if (playerActivity2.O0 && playerActivity2.D0 == null && xv1.a(playerActivity2.L0, str)) {
                    playerActivity2.V0 = SystemClock.elapsedRealtime();
                    playerActivity2.n3();
                    return;
                }
                return;
        }
    }
}
