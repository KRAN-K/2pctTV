package defpackage;

import android.view.View;
import org.clipbox.player.ui.PremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o93 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ bf1 S;

    public /* synthetic */ o93(bf1 bf1Var, int i) {
        this.R = i;
        this.S = bf1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.R;
        bf1 bf1Var = this.S;
        switch (i) {
            case 0:
                int i2 = PremiumActivity.G0;
                bf1Var.invoke();
                break;
            default:
                bf1Var.invoke();
                break;
        }
    }
}
