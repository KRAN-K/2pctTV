package defpackage;

import android.view.View;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PremiumActivity;
import org.clipbox.player.ui.ProfilesActivity;
import org.clipbox.player.ui.ScanQrActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yv implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ u02 S;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yv(bf1 bf1Var, int i) {
        this.R = i;
        this.S = (u02) bf1Var;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [bf1, u02] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.R;
        ?? r1 = this.S;
        switch (i) {
            case 0:
                int i2 = BrowseActivity.p1;
                r1.invoke();
                break;
            case 1:
                r1.invoke();
                break;
            case 2:
                r1.invoke();
                break;
            case 3:
                view.performHapticFeedback(3);
                r1.invoke();
                break;
            case 4:
                mi3 mi3Var = PlayerActivity.b9;
                r1.invoke();
                break;
            case 5:
                int i3 = PremiumActivity.G0;
                r1.invoke();
                break;
            case 6:
                int i4 = PremiumActivity.G0;
                r1.invoke();
                break;
            case 7:
                int i5 = PremiumActivity.G0;
                r1.invoke();
                break;
            case 8:
                r1.invoke();
                break;
            case 9:
                int i6 = ProfilesActivity.w0;
                r1.invoke();
                break;
            default:
                int i7 = ScanQrActivity.E0;
                r1.invoke();
                break;
        }
    }
}
