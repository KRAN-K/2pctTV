package defpackage;

import android.media.MediaRouter2$RouteCallback;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ud2 extends MediaRouter2$RouteCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ wd2 b;

    public /* synthetic */ ud2(wd2 wd2Var, int i) {
        this.a = i;
        this.b = wd2Var;
    }

    public void onRoutesAdded(List list) {
        switch (this.a) {
            case 0:
                this.b.j();
                break;
            default:
                super.onRoutesAdded(list);
                break;
        }
    }

    public void onRoutesChanged(List list) {
        switch (this.a) {
            case 0:
                this.b.j();
                break;
            default:
                super.onRoutesChanged(list);
                break;
        }
    }

    public void onRoutesRemoved(List list) {
        switch (this.a) {
            case 0:
                this.b.j();
                break;
            default:
                super.onRoutesRemoved(list);
                break;
        }
    }

    public void onRoutesUpdated(List list) {
        switch (this.a) {
            case 1:
                this.b.j();
                break;
            default:
                super.onRoutesUpdated(list);
                break;
        }
    }
}
