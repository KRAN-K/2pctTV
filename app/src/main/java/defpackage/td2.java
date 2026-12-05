package defpackage;

import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class td2 extends gf2 {
    public final String a;
    public final sd2 b;

    public td2(String str, sd2 sd2Var) {
        this.a = str;
        this.b = sd2Var;
    }

    @Override // defpackage.gf2
    public final void f(int i) {
        sd2 sd2Var;
        String str = this.a;
        if (str == null || (sd2Var = this.b) == null) {
            return;
        }
        Messenger messenger = sd2Var.h;
        MediaRouter2.RoutingController routingController = sd2Var.g;
        if (routingController == null || routingController.isReleased() || messenger == null) {
            return;
        }
        int andIncrement = sd2Var.l.getAndIncrement();
        Message messageObtain = Message.obtain();
        messageObtain.what = 7;
        messageObtain.arg1 = andIncrement;
        Bundle bundle = new Bundle();
        bundle.putInt("volume", i);
        bundle.putString("routeId", str);
        messageObtain.setData(bundle);
        messageObtain.replyTo = sd2Var.i;
        try {
            messenger.send(messageObtain);
        } catch (DeadObjectException unused) {
        } catch (RemoteException e) {
            Log.e("MR2Provider", "Could not send control request to service.", e);
        }
    }

    @Override // defpackage.gf2
    public final void i(int i) {
        sd2 sd2Var;
        String str = this.a;
        if (str == null || (sd2Var = this.b) == null) {
            return;
        }
        Messenger messenger = sd2Var.h;
        MediaRouter2.RoutingController routingController = sd2Var.g;
        if (routingController == null || routingController.isReleased() || messenger == null) {
            return;
        }
        int andIncrement = sd2Var.l.getAndIncrement();
        Message messageObtain = Message.obtain();
        messageObtain.what = 8;
        messageObtain.arg1 = andIncrement;
        Bundle bundle = new Bundle();
        bundle.putInt("volume", i);
        bundle.putString("routeId", str);
        messageObtain.setData(bundle);
        messageObtain.replyTo = sd2Var.i;
        try {
            messenger.send(messageObtain);
        } catch (DeadObjectException unused) {
        } catch (RemoteException e) {
            Log.e("MR2Provider", "Could not send control request to service.", e);
        }
    }
}
