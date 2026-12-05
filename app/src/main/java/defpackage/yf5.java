package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yf5 extends kf2 {
    public static final a72 f = new a72("MRDiscoveryCallback", null);
    public final sp5 e;
    public final Map c = Collections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = Collections.synchronizedSet(new LinkedHashSet());
    public final vf5 a = new vf5(this);

    public yf5(Context context) {
        this.e = new sp5(context, 19);
    }

    @Override // defpackage.kf2
    public final void d(tf2 tf2Var) {
        f.a("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(tf2Var, true);
    }

    @Override // defpackage.kf2
    public final void e(tf2 tf2Var) {
        f.a("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(tf2Var, true);
    }

    @Override // defpackage.kf2
    public final void f(tf2 tf2Var) {
        f.a("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(tf2Var, false);
    }

    public final void m() {
        a72 a72Var = f;
        a72Var.a(t00.o("Starting RouteDiscovery with ", this.d.size(), " IDs"), new Object[0]);
        a72Var.a("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new ui3(Looper.getMainLooper(), 4).post(new kf5(this, 1));
        }
    }

    public final void n() {
        sp5 sp5Var = this.e;
        if (((vf2) sp5Var.R) == null) {
            sp5Var.R = vf2.d((Context) sp5Var.S);
        }
        vf2 vf2Var = (vf2) sp5Var.R;
        if (vf2Var != null) {
            vf2Var.i(this);
        }
        synchronized (this.d) {
            try {
                for (String str : this.d) {
                    String strB = h66.b(str);
                    if (strB == null) {
                        throw new IllegalArgumentException("category must not be null");
                    }
                    ArrayList<String> arrayList = new ArrayList<>();
                    if (!arrayList.contains(strB)) {
                        arrayList.add(strB);
                    }
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("controlCategories", arrayList);
                    jf2 jf2Var = new jf2(bundle, arrayList);
                    if (((sf5) this.c.get(str)) == null) {
                        this.c.put(str, new sf5(jf2Var));
                    }
                    f.a("Adding mediaRouter callback for control category " + h66.b(str), new Object[0]);
                    sp5 sp5Var2 = this.e;
                    if (((vf2) sp5Var2.R) == null) {
                        sp5Var2.R = vf2.d((Context) sp5Var2.S);
                    }
                    ((vf2) sp5Var2.R).a(jf2Var, this, 4);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        f.a("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
    }

    public final void o(tf2 tf2Var, boolean z) {
        boolean z2;
        Set setJ;
        boolean zRemove;
        a72 a72Var = f;
        a72Var.a("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), tf2Var);
        synchronized (this.c) {
            try {
                a72Var.a("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
                z2 = false;
                for (Map.Entry entry : this.c.entrySet()) {
                    String str = (String) entry.getKey();
                    sf5 sf5Var = (sf5) entry.getValue();
                    if (tf2Var.h(sf5Var.b)) {
                        if (z) {
                            a72 a72Var2 = f;
                            a72Var2.a("Adding/updating route for appId " + str, new Object[0]);
                            zRemove = sf5Var.a.add(tf2Var);
                            if (!zRemove) {
                                a72Var2.d("Route " + String.valueOf(tf2Var) + " already exists for appId " + str, new Object[0]);
                            }
                        } else {
                            a72 a72Var3 = f;
                            a72Var3.a("Removing route for appId " + str, new Object[0]);
                            zRemove = sf5Var.a.remove(tf2Var);
                            if (!zRemove) {
                                a72Var3.d("Route " + String.valueOf(tf2Var) + " already removed from appId " + str, new Object[0]);
                            }
                        }
                        z2 = zRemove;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            f.a("Invoking callback.onRouteUpdated.", new Object[0]);
            synchronized (this.b) {
                try {
                    HashMap map = new HashMap();
                    synchronized (this.c) {
                        try {
                            for (String str2 : this.c.keySet()) {
                                sf5 sf5Var2 = (sf5) this.c.get(pi5.b(str2));
                                if (sf5Var2 == null) {
                                    int i = kr5.V;
                                    setJ = ns5.c0;
                                } else {
                                    LinkedHashSet linkedHashSet = sf5Var2.a;
                                    int i2 = kr5.V;
                                    Object[] array = linkedHashSet.toArray();
                                    setJ = kr5.j(array.length, array);
                                }
                                if (!setJ.isEmpty()) {
                                    map.put(str2, setJ);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    ci5.a(map.entrySet());
                    Iterator it = this.b.iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }
}
