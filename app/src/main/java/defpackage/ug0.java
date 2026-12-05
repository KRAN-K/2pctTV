package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ug0 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ k9 S;

    public /* synthetic */ ug0(k9 k9Var, int i) {
        this.R = i;
        this.S = k9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.R) {
            case 0:
                k9 k9Var = this.S;
                xv1.f(k9Var, "$dialog");
                k9Var.dismiss();
                break;
            default:
                this.S.dismiss();
                break;
        }
    }
}
