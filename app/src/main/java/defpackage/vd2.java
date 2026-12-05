package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vd2 extends MediaRouter2$TransferCallback {
    public final /* synthetic */ wd2 a;

    public vd2(wd2 wd2Var) {
        this.a = wd2Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        wd2 wd2Var = this.a;
        gf2 gf2Var = (gf2) wd2Var.b0.remove(routingController);
        if (gf2Var == null) {
            Objects.toString(routingController);
            return;
        }
        qf2 qf2Var = (qf2) wd2Var.a0.S;
        if (gf2Var != qf2Var.u) {
            qf2 qf2Var2 = vf2.c;
            return;
        }
        tf2 tf2VarC = qf2Var.c();
        if (qf2Var.e() != tf2VarC) {
            qf2Var.k(tf2VarC, 2);
        }
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        tf2 tf2Var;
        this.a.b0.remove(routingController);
        if (routingController2 == this.a.Z.getSystemController()) {
            qf2 qf2Var = (qf2) this.a.a0.S;
            tf2 tf2VarC = qf2Var.c();
            if (qf2Var.e() != tf2VarC) {
                qf2Var.k(tf2VarC, 3);
                return;
            }
            return;
        }
        List selectedRoutes = routingController2.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            return;
        }
        int i = 0;
        String id = s2.h(selectedRoutes.get(0)).getId();
        this.a.b0.put(routingController2, new sd2(this.a, routingController2, id));
        qf2 qf2Var2 = (qf2) this.a.a0.S;
        ArrayList arrayList = qf2Var2.h;
        int size = arrayList.size();
        while (true) {
            if (i >= size) {
                tf2Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            tf2Var = (tf2) obj;
            if (tf2Var.c() == qf2Var2.f && TextUtils.equals(id, tf2Var.b)) {
                break;
            }
        }
        if (tf2Var != null) {
            qf2Var2.k(tf2Var, 3);
        }
        this.a.k(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Objects.toString(mediaRoute2Info);
    }
}
