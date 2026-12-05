package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.util.ArrayList;
import java.util.Locale;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class b84 extends c84 implements zf2, xf2 {
    public static final ArrayList j0;
    public static final ArrayList k0;
    public final qf2 Z;
    public final MediaRouter a0;
    public final MediaRouter.Callback b0;
    public final yf2 c0;
    public final MediaRouter.RouteCategory d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public final ArrayList h0;
    public final ArrayList i0;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        j0 = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        k0 = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public b84(Context context, qf2 qf2Var) {
        super(context, new b11(new ComponentName("android", c84.class.getName()), 15));
        this.h0 = new ArrayList();
        this.i0 = new ArrayList();
        this.Z = qf2Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.a0 = mediaRouter;
        this.b0 = new ag2(this);
        this.c0 = new yf2(this);
        this.d0 = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(R.string.mr_user_route_category_name), false);
        x();
    }

    public static a84 o(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof a84) {
            return (a84) tag;
        }
        return null;
    }

    @Override // defpackage.xf2
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        a84 a84VarO = o(routeInfo);
        if (a84VarO != null) {
            a84VarO.a.j(i);
        }
    }

    @Override // defpackage.xf2
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        a84 a84VarO = o(routeInfo);
        if (a84VarO != null) {
            a84VarO.a.k(i);
        }
    }

    @Override // defpackage.hf2
    public final gf2 d(String str) {
        int iK = k(str);
        if (iK >= 0) {
            return new y74(((z74) this.h0.get(iK)).a);
        }
        return null;
    }

    @Override // defpackage.hf2
    public final void f(qe2 qe2Var) {
        boolean zB;
        int i = 0;
        if (qe2Var != null) {
            qe2Var.a();
            ArrayList arrayListC = qe2Var.b.c();
            int size = arrayListC.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) arrayListC.get(i);
                if (str.equals("android.media.intent.category.LIVE_AUDIO")) {
                    i2 |= 1;
                } else {
                    i2 = str.equals("android.media.intent.category.LIVE_VIDEO") ? i2 | 2 : i2 | AccessibilityEventCompat.TYPE_VIEW_CONTEXT_CLICKED;
                }
                i++;
            }
            zB = qe2Var.b();
            i = i2;
        } else {
            zB = false;
        }
        if (this.e0 == i && this.f0 == zB) {
            return;
        }
        this.e0 = i;
        this.f0 = zB;
        x();
    }

    public final boolean i(MediaRouter.RouteInfo routeInfo) {
        String str;
        String strM;
        if (o(routeInfo) != null || j(routeInfo) >= 0) {
            return false;
        }
        Object objN = n();
        Context context = this.R;
        if (objN == routeInfo) {
            str = "DEFAULT_ROUTE";
        } else {
            Locale locale = Locale.US;
            CharSequence name = routeInfo.getName(context);
            str = String.format(locale, "ROUTE_%08x", Integer.valueOf((name != null ? name.toString() : "").hashCode()));
        }
        if (k(str) >= 0) {
            int i = 2;
            while (true) {
                Locale locale2 = Locale.US;
                strM = cd2.m(i, str, "_");
                if (k(strM) < 0) {
                    break;
                }
                i++;
            }
            str = strM;
        }
        z74 z74Var = new z74(routeInfo, str);
        CharSequence name2 = routeInfo.getName(context);
        ne2 ne2Var = new ne2(str, name2 != null ? name2.toString() : "");
        q(z74Var, ne2Var);
        z74Var.c = ne2Var.b();
        this.h0.add(z74Var);
        return true;
    }

    public final int j(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((z74) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int k(String str) {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((z74) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int l(tf2 tf2Var) {
        ArrayList arrayList = this.i0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((a84) arrayList.get(i)).a == tf2Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo m() {
        return this.a0.getDefaultRoute();
    }

    public /* bridge */ Object n() {
        return m();
    }

    public boolean p(z74 z74Var) {
        return z74Var.a.isConnecting();
    }

    public void q(z74 z74Var, ne2 ne2Var) {
        Display presentationDisplay;
        MediaRouter.RouteInfo routeInfo = z74Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            ne2Var.a(j0);
        }
        if ((supportedTypes & 2) != 0) {
            ne2Var.a(k0);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = ne2Var.a;
        Bundle bundle2 = ne2Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        Bundle bundle3 = ne2Var.a;
        MediaRouter.RouteInfo routeInfo2 = z74Var.a;
        if (!routeInfo2.isEnabled()) {
            bundle3.putBoolean("enabled", false);
        }
        if (p(z74Var)) {
            bundle3.putInt("connectionState", 1);
        }
        try {
            presentationDisplay = routeInfo2.getPresentationDisplay();
        } catch (NoSuchMethodError unused) {
            presentationDisplay = null;
        }
        if (presentationDisplay != null) {
            bundle3.putInt("presentationDisplayId", presentationDisplay.getDisplayId());
        }
        CharSequence description = z74Var.a.getDescription();
        if (description != null) {
            ne2Var.a.putString("status", description.toString());
        }
    }

    public final void r(tf2 tf2Var) {
        hf2 hf2VarC = tf2Var.c();
        MediaRouter mediaRouter = this.a0;
        if (hf2VarC == this) {
            int iJ = j(mediaRouter.getSelectedRoute(8388611));
            if (iJ < 0 || !((z74) this.h0.get(iJ)).b.equals(tf2Var.b)) {
                return;
            }
            tf2Var.l();
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfoCreateUserRoute = mediaRouter.createUserRoute(this.d0);
        a84 a84Var = new a84(tf2Var, userRouteInfoCreateUserRoute);
        userRouteInfoCreateUserRoute.setTag(a84Var);
        userRouteInfoCreateUserRoute.setVolumeCallback(this.c0);
        y(a84Var);
        this.i0.add(a84Var);
        mediaRouter.addUserRoute(userRouteInfoCreateUserRoute);
    }

    public final void s(tf2 tf2Var) {
        int iL;
        if (tf2Var.c() == this || (iL = l(tf2Var)) < 0) {
            return;
        }
        MediaRouter.UserRouteInfo userRouteInfo = ((a84) this.i0.remove(iL)).b;
        userRouteInfo.setTag(null);
        userRouteInfo.setVolumeCallback(null);
        try {
            this.a0.removeUserRoute(userRouteInfo);
        } catch (IllegalArgumentException unused) {
        }
    }

    public final void t(tf2 tf2Var) {
        if (tf2Var.g()) {
            if (tf2Var.c() != this) {
                int iL = l(tf2Var);
                if (iL >= 0) {
                    v(((a84) this.i0.get(iL)).b);
                    return;
                }
                return;
            }
            int iK = k(tf2Var.b);
            if (iK >= 0) {
                v(((z74) this.h0.get(iK)).a);
            }
        }
    }

    public final void u() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.h0;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            oe2 oe2Var = ((z74) arrayList2.get(i)).c;
            if (oe2Var == null) {
                throw new IllegalArgumentException("route must not be null");
            }
            if (arrayList.contains(oe2Var)) {
                throw new IllegalArgumentException("route descriptor already added");
            }
            arrayList.add(oe2Var);
        }
        g(new if2(arrayList, false));
    }

    public void v(MediaRouter.RouteInfo routeInfo) {
        this.a0.selectRoute(8388611, routeInfo);
    }

    public void w() {
        boolean z = this.g0;
        MediaRouter.Callback callback = this.b0;
        MediaRouter mediaRouter = this.a0;
        if (z) {
            mediaRouter.removeCallback(callback);
        }
        this.g0 = true;
        mediaRouter.addCallback(this.e0, callback, (this.f0 ? 1 : 0) | 2);
    }

    public final void x() {
        w();
        MediaRouter mediaRouter = this.a0;
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        boolean zI = false;
        for (int i = 0; i < routeCount; i++) {
            arrayList.add(mediaRouter.getRouteAt(i));
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zI |= i((MediaRouter.RouteInfo) obj);
        }
        if (zI) {
            u();
        }
    }

    public void y(a84 a84Var) {
        MediaRouter.UserRouteInfo userRouteInfo = a84Var.b;
        tf2 tf2Var = a84Var.a;
        userRouteInfo.setName(tf2Var.d);
        MediaRouter.UserRouteInfo userRouteInfo2 = a84Var.b;
        userRouteInfo2.setPlaybackType(tf2Var.k);
        userRouteInfo2.setPlaybackStream(tf2Var.l);
        userRouteInfo2.setVolume(tf2Var.o);
        userRouteInfo2.setVolumeMax(tf2Var.p);
        userRouteInfo2.setVolumeHandling((!tf2Var.e() || vf2.h()) ? tf2Var.n : 0);
        a84Var.b.setDescription(a84Var.a.e);
    }
}
