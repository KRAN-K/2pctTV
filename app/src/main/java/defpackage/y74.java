package defpackage;

import android.media.MediaRouter;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y74 extends gf2 {
    public final MediaRouter.RouteInfo a;

    public y74(MediaRouter.RouteInfo routeInfo) {
        this.a = routeInfo;
    }

    @Override // defpackage.gf2
    public final void f(int i) {
        this.a.requestSetVolume(i);
    }

    @Override // defpackage.gf2
    public final void i(int i) {
        this.a.requestUpdateVolume(i);
    }
}
