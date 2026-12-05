package defpackage;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wd2 extends hf2 {
    public static final /* synthetic */ int i0 = 0;
    public final MediaRouter2 Z;
    public final b11 a0;
    public final ArrayMap b0;
    public final MediaRouter2$RouteCallback c0;
    public final vd2 d0;
    public final rd2 e0;
    public final kp0 f0;
    public ArrayList g0;
    public final ArrayMap h0;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public wd2(Context context, b11 b11Var) {
        super(context, null);
        this.b0 = new ArrayMap();
        this.d0 = new vd2(this);
        this.e0 = new rd2(this);
        this.g0 = new ArrayList();
        this.h0 = new ArrayMap();
        this.Z = MediaRouter2.getInstance(context);
        this.a0 = b11Var;
        this.f0 = new kp0(new Handler(Looper.getMainLooper()), 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.c0 = new ud2(this, 1);
        } else {
            this.c0 = new ud2(this, 0);
        }
    }

    @Override // defpackage.hf2
    public final ff2 c(String str) {
        Iterator it = this.b0.entrySet().iterator();
        while (it.hasNext()) {
            sd2 sd2Var = (sd2) ((Map.Entry) it.next()).getValue();
            if (TextUtils.equals(str, sd2Var.f)) {
                return sd2Var;
            }
        }
        return null;
    }

    @Override // defpackage.hf2
    public final gf2 d(String str) {
        return new td2((String) this.h0.get(str), null);
    }

    @Override // defpackage.hf2
    public final gf2 e(String str, String str2) {
        String str3 = (String) this.h0.get(str);
        for (sd2 sd2Var : this.b0.values()) {
            oe2 oe2Var = sd2Var.o;
            if (TextUtils.equals(str2, oe2Var != null ? oe2Var.d() : sd2Var.g.getId())) {
                return new td2(str3, sd2Var);
            }
        }
        return new td2(str3, null);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    @Override // defpackage.hf2
    public final void f(qe2 qe2Var) {
        boolean z;
        ArrayList<String> arrayList;
        jf2 jf2Var;
        RouteDiscoveryPreference routeDiscoveryPreferenceBuild;
        int i = vf2.c == null ? 0 : vf2.c().A;
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.c0;
        rd2 rd2Var = this.e0;
        vd2 vd2Var = this.d0;
        if (i <= 0) {
            this.Z.unregisterRouteCallback(mediaRouter2$RouteCallback);
            this.Z.unregisterTransferCallback(vd2Var);
            this.Z.unregisterControllerCallback(rd2Var);
            return;
        }
        qf2 qf2VarC = vf2.c();
        if (qf2VarC == null) {
            z = false;
        } else {
            bg2 bg2Var = qf2VarC.q;
            if (bg2Var == null ? false : bg2Var.c) {
                z = true;
            } else {
                z = false;
            }
        }
        if (qe2Var == null) {
            qe2Var = new qe2(jf2.c, false);
        }
        qe2Var.a();
        ArrayList arrayListC = qe2Var.b.c();
        if (!z) {
            arrayListC.remove("android.media.intent.category.LIVE_AUDIO");
        } else if (!arrayListC.contains("android.media.intent.category.LIVE_AUDIO")) {
            arrayListC.add("android.media.intent.category.LIVE_AUDIO");
        }
        if (arrayListC.isEmpty()) {
            arrayList = null;
        } else {
            int size = arrayListC.size();
            int i2 = 0;
            arrayList = null;
            while (i2 < size) {
                Object obj = arrayListC.get(i2);
                i2++;
                String str = (String) obj;
                if (str == null) {
                    throw new IllegalArgumentException("category must not be null");
                }
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        if (arrayList == null) {
            jf2Var = jf2.c;
        } else {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("controlCategories", arrayList);
            jf2Var = new jf2(bundle, arrayList);
        }
        boolean zB = qe2Var.b();
        if (jf2Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("selector", jf2Var.a);
        bundle2.putBoolean("activeScan", zB);
        MediaRouter2 mediaRouter2 = this.Z;
        jf2Var.a();
        if (jf2Var.b.contains(null)) {
            qd2.n();
            routeDiscoveryPreferenceBuild = qd2.f(new ArrayList()).build();
        } else {
            boolean z2 = bundle2.getBoolean("activeScan");
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayListC2 = jf2Var.c();
            int size2 = arrayListC2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayListC2.get(i3);
                i3++;
                String str2 = (String) obj2;
                str2.getClass();
                switch (str2) {
                    case "android.media.intent.category.REMOTE_PLAYBACK":
                        str2 = "android.media.route.feature.REMOTE_PLAYBACK";
                        break;
                    case "android.media.intent.category.LIVE_AUDIO":
                        str2 = "android.media.route.feature.LIVE_AUDIO";
                        break;
                    case "android.media.intent.category.LIVE_VIDEO":
                        str2 = "android.media.route.feature.LIVE_VIDEO";
                        break;
                }
                arrayList2.add(str2);
            }
            routeDiscoveryPreferenceBuild = qd2.g(arrayList2, z2).build();
        }
        kp0 kp0Var = this.f0;
        mediaRouter2.registerRouteCallback(kp0Var, mediaRouter2$RouteCallback, routeDiscoveryPreferenceBuild);
        this.Z.registerTransferCallback(kp0Var, vd2Var);
        this.Z.registerControllerCallback(kp0Var, rd2Var);
    }

    public final MediaRoute2Info i(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            MediaRoute2Info mediaRoute2InfoH = s2.h(obj);
            if (TextUtils.equals(mediaRoute2InfoH.getId(), str)) {
                return mediaRoute2InfoH;
            }
        }
        return null;
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        Iterator it = this.Z.getRoutes().iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoH = s2.h(it.next());
            if (mediaRoute2InfoH != null && !arraySet.contains(mediaRoute2InfoH) && !mediaRoute2InfoH.isSystemRoute()) {
                arraySet.add(mediaRoute2InfoH);
                arrayList.add(mediaRoute2InfoH);
            }
        }
        if (arrayList.equals(this.g0)) {
            return;
        }
        this.g0 = arrayList;
        ArrayMap arrayMap = this.h0;
        arrayMap.clear();
        ArrayList arrayList2 = this.g0;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            MediaRoute2Info mediaRoute2InfoH2 = s2.h(obj);
            Bundle extras = mediaRoute2InfoH2.getExtras();
            if (extras == null || extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") == null) {
                mediaRoute2InfoH2.toString();
            } else {
                arrayMap.put(mediaRoute2InfoH2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.g0;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info mediaRoute2InfoH3 = s2.h(obj2);
            oe2 oe2VarD = jk5.d(mediaRoute2InfoH3);
            if (mediaRoute2InfoH3 != null) {
                arrayList3.add(oe2VarD);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                oe2 oe2Var = (oe2) obj3;
                if (oe2Var == null) {
                    throw new IllegalArgumentException("route must not be null");
                }
                if (arrayList5.contains(oe2Var)) {
                    throw new IllegalArgumentException("route descriptor already added");
                }
                arrayList5.add(oe2Var);
            }
        }
        g(new if2(arrayList5, true));
    }

    public final void k(MediaRouter2.RoutingController routingController) {
        ne2 ne2Var;
        sd2 sd2Var = (sd2) this.b0.get(routingController);
        if (sd2Var == null) {
            Objects.toString(routingController);
            return;
        }
        List selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            routingController.toString();
            return;
        }
        ArrayList arrayListB = jk5.b(selectedRoutes);
        int i = 0;
        oe2 oe2VarD = jk5.d(s2.h(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.R.getString(R.string.mr_dialog_default_group_name);
        oe2 oe2Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    oe2Var = new oe2(bundle);
                }
            } catch (Exception unused) {
            }
        }
        if (oe2Var == null) {
            ne2Var = new ne2(routingController.getId(), string);
            Bundle bundle2 = ne2Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            ne2Var = new ne2(oe2Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = ne2Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        ne2Var.c.clear();
        ne2Var.a(oe2VarD.b());
        ArrayList arrayList = ne2Var.b;
        arrayList.clear();
        if (!arrayListB.isEmpty()) {
            int size = arrayListB.size();
            while (i < size) {
                Object obj = arrayListB.get(i);
                i++;
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("groupMemberId must not be empty");
                }
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        oe2 oe2VarB = ne2Var.b();
        ArrayList arrayListB2 = jk5.b(routingController.getSelectableRoutes());
        ArrayList arrayListB3 = jk5.b(routingController.getDeselectableRoutes());
        if2 if2Var = this.X;
        if (if2Var == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<oe2> list = if2Var.c;
        if (!list.isEmpty()) {
            for (oe2 oe2Var2 : list) {
                String strD = oe2Var2.d();
                arrayList2.add(new ef2(oe2Var2, arrayListB.contains(strD) ? 3 : 1, arrayListB3.contains(strD), arrayListB2.contains(strD), true));
            }
        }
        sd2Var.o = oe2VarB;
        sd2Var.l(oe2VarB, arrayList2);
    }
}
