package defpackage;

import android.net.Uri;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w03 implements i5, t02 {
    public final /* synthetic */ PlayerActivity R;

    public /* synthetic */ w03(PlayerActivity playerActivity) {
        this.R = playerActivity;
    }

    @Override // defpackage.t02
    public String e(float f) {
        mi3 mi3Var = PlayerActivity.b9;
        PlayerActivity playerActivity = this.R;
        xv1.f(playerActivity, "this$0");
        if (f > 0.0f) {
            return playerActivity.getString(R.string.subtitle_position_lower);
        }
        return f < 0.0f ? playerActivity.getString(R.string.subtitle_position_higher) : playerActivity.getString(R.string.subtitle_position_default);
    }

    @Override // defpackage.i5
    public void l(Object obj) {
        Uri uri = (Uri) obj;
        mi3 mi3Var = PlayerActivity.b9;
        if (uri != null) {
            PlayerActivity playerActivity = this.R;
            l46.c(pi5.a(playerActivity), jw0.b, new j3(playerActivity, uri, (qj0) null, 16), 2);
        }
    }
}
