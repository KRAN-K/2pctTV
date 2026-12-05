package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class r44 extends dv0 {
    public Dialog Z0;
    public DialogInterface.OnCancelListener a1;
    public AlertDialog b1;

    @Override // defpackage.dv0
    public final Dialog J() {
        Dialog dialog = this.Z0;
        if (dialog != null) {
            return dialog;
        }
        this.Q0 = false;
        if (this.b1 == null) {
            Context contextH = h();
            k26.h(contextH);
            this.b1 = new AlertDialog.Builder(contextH).create();
        }
        return this.b1;
    }

    @Override // defpackage.dv0, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.a1;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
