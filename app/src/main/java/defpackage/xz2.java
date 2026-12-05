package defpackage;

import android.content.DialogInterface;
import android.net.Uri;
import java.util.ArrayList;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xz2 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ ArrayList S;
    public final /* synthetic */ PlayerActivity T;

    public /* synthetic */ xz2(ArrayList arrayList, PlayerActivity playerActivity, int i) {
        this.R = i;
        this.S = arrayList;
        this.T = playerActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.R) {
            case 0:
                PlayerActivity.P4(this.S, this.T, i);
                dialogInterface.dismiss();
                break;
            case 1:
                ArrayList arrayList = this.S;
                PlayerActivity playerActivity = this.T;
                mi3 mi3Var = PlayerActivity.b9;
                dialogInterface.dismiss();
                int iIntValue = ((Number) arrayList.get(i)).intValue();
                rm1 rm1Var = rm1.h;
                int i2 = rm1.v;
                playerActivity.H6 = iIntValue;
                rm1.v = iIntValue;
                int i3 = playerActivity.H6;
                if (i3 <= 0) {
                    i3 = playerActivity.g2 != null ? 1080 : 0;
                }
                rm1.u = i3;
                String string = playerActivity.getString(R.string.cast_quality_set_fmt, iIntValue == 0 ? playerActivity.getString(R.string.quality_auto) : playerActivity.i2(iIntValue));
                xv1.e(string, "getString(...)");
                df6.p(playerActivity, string, false);
                if (iIntValue != i2) {
                    playerActivity.O3();
                }
                break;
            default:
                PlayerActivity playerActivity2 = this.T;
                Uri uri = (Uri) ((qw2) this.S.get(i)).S;
                mi3 mi3Var2 = PlayerActivity.b9;
                l46.c(pi5.a(playerActivity2), jw0.b, new j3(playerActivity2, uri, (qj0) null, 16), 2);
                break;
        }
    }

    public /* synthetic */ xz2(PlayerActivity playerActivity, ArrayList arrayList) {
        this.R = 2;
        this.T = playerActivity;
        this.S = arrayList;
    }
}
