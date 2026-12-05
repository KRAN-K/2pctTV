package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vg0 implements DialogInterface.OnShowListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ vg0(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        int i = this.a;
        KeyEvent.Callback callback = this.b;
        switch (i) {
            case 0:
                Button button = (Button) callback;
                if (button != null) {
                    button.requestFocus();
                }
                break;
            case 1:
                k9 k9Var = (k9) callback;
                xv1.f(k9Var, "$dialog");
                Button buttonG = k9Var.g(-2);
                if (buttonG != null) {
                    buttonG.setFocusableInTouchMode(true);
                    buttonG.requestFocus();
                }
                break;
            default:
                mi3 mi3Var = PlayerActivity.b9;
                View viewFindViewById = ((View) callback).findViewById(R.id.syncCancel);
                if (viewFindViewById != null) {
                    xn4.b(viewFindViewById, -1.0f, false, 8);
                    viewFindViewById.post(new w5(8, viewFindViewById));
                }
                break;
        }
    }
}
