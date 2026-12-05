package defpackage;

import android.widget.ImageView;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ ImageView S;

    public /* synthetic */ q(ImageView imageView, int i) {
        this.R = i;
        this.S = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        ImageView imageView = this.S;
        switch (i) {
            case 0:
                imageView.setVisibility(8);
                break;
            case 1:
                imageView.setVisibility(8);
                break;
            case 2:
                int i2 = MyListActivity.G0;
                xv1.f(imageView, "$scrollIndicator");
                imageView.setVisibility(8);
                break;
            default:
                int i3 = SettingsActivity.z0;
                xv1.f(imageView, "$indicator");
                imageView.setVisibility(8);
                break;
        }
    }
}
