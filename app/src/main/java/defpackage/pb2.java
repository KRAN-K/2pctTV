package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pb2 extends ResultReceiver {
    public WeakReference R;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        rq1 rq1Var;
        sb2 sb2Var = (sb2) this.R.get();
        if (sb2Var == null || bundle == null) {
            return;
        }
        synchronized (sb2Var.b) {
            yg2 yg2Var = sb2Var.e;
            IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
            int i2 = ng2.f;
            if (binder == null) {
                rq1Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof rq1)) {
                    pq1 pq1Var = new pq1();
                    pq1Var.e = binder;
                    rq1Var = pq1Var;
                } else {
                    rq1Var = (rq1) iInterfaceQueryLocalInterface;
                }
            }
            synchronized (yg2Var.R) {
                yg2Var.T = rq1Var;
            }
            yg2 yg2Var2 = sb2Var.e;
            ox4 ox4VarF = ex2.f(bundle);
            synchronized (yg2Var2.R) {
                yg2Var2.U = ox4VarF;
            }
            sb2Var.a();
        }
    }
}
