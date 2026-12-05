package defpackage;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t5 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ th3 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ ComponentCallbacks U;

    public /* synthetic */ t5(th3 th3Var, zc zcVar, b6 b6Var) {
        this.S = th3Var;
        this.T = zcVar;
        this.U = b6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.R;
        th3 th3Var = this.S;
        ComponentCallbacks componentCallbacks = this.U;
        Object obj = this.T;
        switch (i) {
            case 0:
                zc zcVar = (zc) obj;
                b6 b6Var = (b6) componentCallbacks;
                xv1.f(th3Var, "$dismissed");
                xv1.f(zcVar, "$activity");
                xv1.f(b6Var, "$callbacks");
                th3Var.R = true;
                zcVar.unregisterComponentCallbacks(b6Var);
                break;
            default:
                mi3 mi3Var = PlayerActivity.b9;
                ((tz3) obj).d(null);
                ((PlayerActivity) componentCallbacks).w1(!th3Var.R);
                break;
        }
    }

    public /* synthetic */ t5(tz3 tz3Var, PlayerActivity playerActivity, th3 th3Var) {
        this.T = tz3Var;
        this.U = playerActivity;
        this.S = th3Var;
    }
}
