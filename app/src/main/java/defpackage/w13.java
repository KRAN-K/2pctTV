package defpackage;

import android.content.DialogInterface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w13 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ f40 S;

    public /* synthetic */ w13(f40 f40Var, int i) {
        this.R = i;
        this.S = f40Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.R) {
            case 0:
                dialogInterface.dismiss();
                f40 f40Var = this.S;
                if (f40Var.a()) {
                    f40Var.resumeWith(Boolean.TRUE);
                }
                break;
            default:
                dialogInterface.dismiss();
                f40 f40Var2 = this.S;
                if (f40Var2.a()) {
                    f40Var2.resumeWith(Boolean.FALSE);
                }
                break;
        }
    }
}
