package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class r23 implements gm3 {
    public final /* synthetic */ PlayerActivity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    public r23(PlayerActivity playerActivity, String str, boolean z) {
        this.a = playerActivity;
        this.b = str;
        this.c = z;
    }

    @Override // defpackage.gm3
    public final void a(fm3 fm3Var) {
        String provider;
        ah5 ah5Var = (ah5) fm3Var;
        xv1.f(ah5Var, "result");
        Status status = ah5Var.getStatus();
        xv1.e(status, "getStatus(...)");
        int i = status.R;
        PlayerActivity playerActivity = this.a;
        if (i > 0) {
            Log.e("PlayerActivity", "Cast load failed: code=" + i + " msg=" + status.S);
            playerActivity.runOnUiThread(new mz0(playerActivity, status, 20));
            return;
        }
        playerActivity.j2 = this.b;
        StreamSource streamSource = playerActivity.D0;
        if (streamSource != null && (provider = streamSource.getProvider()) != null && !PlayerActivity.s2(provider)) {
            playerActivity.F1 = provider;
        }
        PlayerActivity.i9 = new g13(playerActivity.c3, playerActivity.S1, playerActivity.D0, playerActivity.L2, playerActivity.M2, this.b, playerActivity.P1, playerActivity.Q1, playerActivity.F7, playerActivity.G7, playerActivity.H7, ic0.w0(playerActivity.C0), playerActivity.D1);
        playerActivity.runOnUiThread(new f13(playerActivity, this.c, 1));
    }
}
