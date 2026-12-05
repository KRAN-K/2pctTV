package defpackage;

import android.widget.Button;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ad0 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ Button S;

    public /* synthetic */ ad0(Button button, int i) {
        this.R = i;
        this.S = button;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.R;
        Button button = this.S;
        switch (i) {
            case 0:
                xv1.f(button, "$this_apply");
                button.requestFocus();
                break;
            default:
                mi3 mi3Var = PlayerActivity.b9;
                xv1.f(button, "$button");
                button.requestFocus();
                break;
        }
    }
}
