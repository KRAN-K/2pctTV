package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.util.SparseArray;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sd2 extends ff2 {
    public final String f;
    public final MediaRouter2.RoutingController g;
    public final Messenger h;
    public final Messenger i;
    public final Handler k;
    public oe2 o;
    public final /* synthetic */ wd2 p;
    public final SparseArray j = new SparseArray();
    public final AtomicInteger l = new AtomicInteger(1);
    public final dp0 m = new dp0(this, 22);
    public int n = -1;

    public sd2(wd2 wd2Var, MediaRouter2.RoutingController routingController, String str) {
        this.p = wd2Var;
        this.g = routingController;
        this.f = str;
        int i = wd2.i0;
        Bundle controlHints = routingController.getControlHints();
        Messenger messenger = controlHints == null ? null : (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
        this.h = messenger;
        this.i = messenger != null ? new Messenger(new sh(this)) : null;
        this.k = new Handler(Looper.getMainLooper());
    }

    @Override // defpackage.gf2
    public final void d() {
        this.g.release();
    }

    @Override // defpackage.gf2
    public final void f(int i) {
        MediaRouter2.RoutingController routingController = this.g;
        if (routingController == null) {
            return;
        }
        routingController.setVolume(i);
        this.n = i;
        Handler handler = this.k;
        dp0 dp0Var = this.m;
        handler.removeCallbacks(dp0Var);
        handler.postDelayed(dp0Var, 1000L);
    }

    @Override // defpackage.gf2
    public final void i(int i) {
        MediaRouter2.RoutingController routingController = this.g;
        if (routingController == null) {
            return;
        }
        int volume = this.n;
        if (volume < 0) {
            volume = routingController.getVolume();
        }
        int iMax = Math.max(0, Math.min(volume + i, this.g.getVolumeMax()));
        this.n = iMax;
        this.g.setVolume(iMax);
        Handler handler = this.k;
        dp0 dp0Var = this.m;
        handler.removeCallbacks(dp0Var);
        handler.postDelayed(dp0Var, 1000L);
    }

    @Override // defpackage.ff2
    public final void m(String str) {
        MediaRoute2Info mediaRoute2InfoI;
        if (str == null || str.isEmpty() || (mediaRoute2InfoI = this.p.i(str)) == null) {
            return;
        }
        this.g.selectRoute(mediaRoute2InfoI);
    }

    @Override // defpackage.ff2
    public final void n(String str) {
        MediaRoute2Info mediaRoute2InfoI;
        if (str == null || str.isEmpty() || (mediaRoute2InfoI = this.p.i(str)) == null) {
            return;
        }
        this.g.deselectRoute(mediaRoute2InfoI);
    }

    @Override // defpackage.ff2
    public final void o(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String str = (String) list.get(0);
        wd2 wd2Var = this.p;
        MediaRoute2Info mediaRoute2InfoI = wd2Var.i(str);
        if (mediaRoute2InfoI == null) {
            return;
        }
        wd2Var.Z.transferTo(mediaRoute2InfoI);
    }
}
