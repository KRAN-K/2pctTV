package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zc0 implements gs {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ zc0(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // defpackage.gs
    public final void a(ss ssVar, float f, boolean z) {
        int i = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i) {
            case 0:
                fd0 fd0Var = (fd0) callback;
                if (z) {
                    fd0Var.setValue(f);
                }
                break;
            case 1:
                mi3 mi3Var = PlayerActivity.b9;
                ((TextView) callback).setText(((int) f) + "%");
                break;
            default:
                PlayerActivity playerActivity = (PlayerActivity) callback;
                mi3 mi3Var2 = PlayerActivity.b9;
                j93 j93Var = j93.a;
                j93.b0(playerActivity, (int) f);
                playerActivity.D0();
                break;
        }
    }
}
