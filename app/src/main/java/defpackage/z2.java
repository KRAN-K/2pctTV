package defpackage;

import android.app.Dialog;
import android.view.View;
import org.clipbox.player.ui.AccountActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z2 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Dialog S;

    public /* synthetic */ z2(Dialog dialog, int i) {
        this.R = i;
        this.S = dialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.R;
        Dialog dialog = this.S;
        switch (i) {
            case 0:
                int i2 = AccountActivity.x0;
                xv1.f(dialog, "$d");
                dialog.dismiss();
                break;
            case 1:
                int i3 = AccountActivity.x0;
                xv1.f(dialog, "$dialog");
                dialog.dismiss();
                break;
            case 2:
                int i4 = AccountActivity.x0;
                xv1.f(dialog, "$dialog");
                dialog.dismiss();
                break;
            case 3:
                int i5 = AccountActivity.x0;
                xv1.f(dialog, "$d");
                dialog.dismiss();
                break;
            case 4:
                int i6 = AccountActivity.x0;
                xv1.f(dialog, "$d");
                dialog.dismiss();
                break;
            default:
                xv1.f(dialog, "$dialog");
                dialog.dismiss();
                break;
        }
    }
}
