package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ag2 extends MediaRouter.Callback {
    public final b84 a;

    public ag2(b84 b84Var) {
        this.a = b84Var;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        b84 b84Var = this.a;
        if (b84Var.i(routeInfo)) {
            b84Var.u();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int iJ;
        b84 b84Var = this.a;
        b84Var.getClass();
        if (b84.o(routeInfo) != null || (iJ = b84Var.j(routeInfo)) < 0) {
            return;
        }
        z74 z74Var = (z74) b84Var.h0.get(iJ);
        String str = z74Var.b;
        CharSequence name = z74Var.a.getName(b84Var.R);
        ne2 ne2Var = new ne2(str, name != null ? name.toString() : "");
        b84Var.q(z74Var, ne2Var);
        z74Var.c = ne2Var.b();
        b84Var.u();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        Display presentationDisplay;
        b84 b84Var = this.a;
        int iJ = b84Var.j(routeInfo);
        if (iJ >= 0) {
            z74 z74Var = (z74) b84Var.h0.get(iJ);
            try {
                presentationDisplay = routeInfo.getPresentationDisplay();
            } catch (NoSuchMethodError unused) {
                presentationDisplay = null;
            }
            int displayId = presentationDisplay != null ? presentationDisplay.getDisplayId() : -1;
            if (displayId != z74Var.c.a.getInt("presentationDisplayId", -1)) {
                oe2 oe2Var = z74Var.c;
                new ArrayList();
                new ArrayList();
                new HashSet();
                if (oe2Var == null) {
                    throw new IllegalArgumentException("descriptor must not be null");
                }
                Bundle bundle = new Bundle(oe2Var.a);
                ArrayList arrayListC = oe2Var.c();
                ArrayList arrayListB = oe2Var.b();
                HashSet hashSetA = oe2Var.a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(arrayListB));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(arrayListC));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(hashSetA));
                z74Var.c = new oe2(bundle);
                b84Var.u();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int iJ;
        b84 b84Var = this.a;
        b84Var.getClass();
        if (b84.o(routeInfo) != null || (iJ = b84Var.j(routeInfo)) < 0) {
            return;
        }
        b84Var.h0.remove(iJ);
        b84Var.u();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        tf2 tf2VarA;
        b84 b84Var = this.a;
        if (routeInfo != b84Var.a0.getSelectedRoute(8388611)) {
            return;
        }
        a84 a84VarO = b84.o(routeInfo);
        if (a84VarO != null) {
            a84VarO.a.l();
            return;
        }
        int iJ = b84Var.j(routeInfo);
        if (iJ >= 0) {
            z74 z74Var = (z74) b84Var.h0.get(iJ);
            qf2 qf2Var = b84Var.Z;
            String str = z74Var.b;
            qf2Var.n.removeMessages(262);
            sf2 sf2VarD = qf2Var.d(qf2Var.c);
            if (sf2VarD == null || (tf2VarA = sf2VarD.a(str)) == null) {
                return;
            }
            tf2VarA.l();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        this.a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int iJ;
        b84 b84Var = this.a;
        b84Var.getClass();
        if (b84.o(routeInfo) != null || (iJ = b84Var.j(routeInfo)) < 0) {
            return;
        }
        z74 z74Var = (z74) b84Var.h0.get(iJ);
        int volume = routeInfo.getVolume();
        if (volume != z74Var.c.a.getInt("volume")) {
            oe2 oe2Var = z74Var.c;
            new ArrayList();
            new ArrayList();
            new HashSet();
            if (oe2Var == null) {
                throw new IllegalArgumentException("descriptor must not be null");
            }
            Bundle bundle = new Bundle(oe2Var.a);
            ArrayList arrayListC = oe2Var.c();
            ArrayList arrayListB = oe2Var.b();
            HashSet hashSetA = oe2Var.a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(arrayListB));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(arrayListC));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(hashSetA));
            z74Var.c = new oe2(bundle);
            b84Var.u();
        }
    }
}
