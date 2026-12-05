package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xe2 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ df2 S;

    public /* synthetic */ xe2(df2 df2Var, int i) {
        this.R = i;
        this.S = df2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.R) {
            case 0:
                this.S.dismiss();
                break;
            default:
                df2 df2Var = this.S;
                if (df2Var.Z.g()) {
                    df2Var.W.getClass();
                    vf2.k(2);
                }
                df2Var.dismiss();
                break;
        }
    }
}
