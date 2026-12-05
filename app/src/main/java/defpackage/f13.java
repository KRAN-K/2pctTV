package defpackage;

import androidx.media3.ui.SubtitleView;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f13 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ boolean T;

    public /* synthetic */ f13(PlayerActivity playerActivity, boolean z, int i) {
        this.R = i;
        this.S = playerActivity;
        this.T = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                PlayerActivity playerActivity = this.S;
                if (playerActivity.isFinishing() || playerActivity.isDestroyed()) {
                    return;
                }
                if (this.T) {
                    playerActivity.Z5 = false;
                    playerActivity.R3(false);
                    playerActivity.f5();
                    return;
                }
                playerActivity.Z5 = true;
                playerActivity.R3(true);
                try {
                    b34 b34Var = playerActivity.K7;
                    if (b34Var != null) {
                        b34Var.b();
                    }
                    break;
                } catch (Throwable th) {
                    o56.a(th);
                }
                c5 c5Var = playerActivity.q0;
                if (c5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                SubtitleView subtitleView = c5Var.b0.getSubtitleView();
                if (subtitleView != null) {
                    subtitleView.setCues(null);
                }
                g71 g71Var = playerActivity.t0;
                if (g71Var != null) {
                    qs0 qs0Var = (qs0) g71Var.G0();
                    qs0Var.getClass();
                    ps0 ps0Var = new ps0(qs0Var);
                    ps0Var.m(3, true);
                    g71Var.O(new qs0(ps0Var));
                }
                playerActivity.Q5();
                return;
            default:
                PlayerActivity playerActivity2 = this.S;
                g71 g71Var2 = playerActivity2.t0;
                if (g71Var2 != null) {
                    g71Var2.pause();
                }
                if (this.T) {
                    playerActivity2.u0();
                }
                PlayerActivity.Q(playerActivity2);
                PlayerActivity.M(playerActivity2);
                if (playerActivity2.y7) {
                    return;
                }
                playerActivity2.y7 = true;
                String string = playerActivity2.getString(R.string.cast_started_fmt, "TV");
                xv1.e(string, "getString(...)");
                df6.p(playerActivity2, string, false);
                return;
        }
    }
}
