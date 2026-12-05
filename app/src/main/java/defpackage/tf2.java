package defpackage;

import android.content.ComponentName;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tf2 {
    public final sf2 a;
    public final String b;
    public final String c;
    public String d;
    public String e;
    public Uri f;
    public boolean g;
    public int h;
    public boolean i;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public Bundle r;
    public IntentSender s;
    public oe2 t;
    public tg v;
    public final ArrayList j = new ArrayList();
    public int q = -1;
    public ArrayList u = new ArrayList();

    public tf2(sf2 sf2Var, String str, String str2) {
        this.a = sf2Var;
        this.b = str;
        this.c = str2;
    }

    public static ff2 a() {
        vf2.b();
        gf2 gf2Var = vf2.c().u;
        if (gf2Var instanceof ff2) {
            return (ff2) gf2Var;
        }
        return null;
    }

    public final qd1 b(tf2 tf2Var) {
        if (tf2Var == null) {
            throw new NullPointerException("route must not be null");
        }
        String str = tf2Var.c;
        tg tgVar = this.v;
        if (tgVar == null || !tgVar.containsKey(str)) {
            return null;
        }
        return new qd1((ef2) this.v.getOrDefault(str, null), 13);
    }

    public final hf2 c() {
        sf2 sf2Var = this.a;
        sf2Var.getClass();
        vf2.b();
        return sf2Var.a;
    }

    public final boolean d() {
        vf2.b();
        tf2 tf2Var = vf2.c().r;
        if (tf2Var != null) {
            return tf2Var == this || this.m == 3 || (TextUtils.equals(((ComponentName) c().S.S).getPackageName(), "android") && m("android.media.intent.category.LIVE_AUDIO") && !m("android.media.intent.category.LIVE_VIDEO"));
        }
        throw new IllegalStateException("There is no default route.  The media router has not yet been fully initialized.");
    }

    public final boolean e() {
        return Collections.unmodifiableList(this.u).size() >= 1;
    }

    public final boolean f() {
        return this.t != null && this.g;
    }

    public final boolean g() {
        vf2.b();
        return vf2.c().e() == this;
    }

    public final boolean h(jf2 jf2Var) {
        if (jf2Var == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        vf2.b();
        ArrayList arrayList = this.j;
        if (arrayList != null) {
            jf2Var.a();
            if (!jf2Var.b.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    IntentFilter intentFilter = (IntentFilter) obj;
                    if (intentFilter != null) {
                        Iterator it = jf2Var.b.iterator();
                        while (it.hasNext()) {
                            if (intentFilter.hasCategory((String) it.next())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int i(oe2 oe2Var) {
        int i;
        int i2;
        tf2 tf2Var;
        int iCountActions;
        int i3 = 0;
        if (this.t != oe2Var) {
            this.t = oe2Var;
            if (oe2Var != null) {
                Bundle bundle = oe2Var.a;
                if (Objects.equals(this.d, bundle.getString("name"))) {
                    i = 0;
                } else {
                    this.d = bundle.getString("name");
                    i = 1;
                }
                if (!Objects.equals(this.e, bundle.getString("status"))) {
                    this.e = bundle.getString("status");
                    i = 1;
                }
                Uri uri = this.f;
                String string = bundle.getString("iconUri");
                if (!Objects.equals(uri, string == null ? null : Uri.parse(string))) {
                    String string2 = bundle.getString("iconUri");
                    this.f = string2 == null ? null : Uri.parse(string2);
                    i = 1;
                }
                if (this.g != bundle.getBoolean("enabled", true)) {
                    this.g = bundle.getBoolean("enabled", true);
                    i = 1;
                }
                if (this.h != bundle.getInt("connectionState", 0)) {
                    this.h = bundle.getInt("connectionState", 0);
                    i = 1;
                }
                ArrayList arrayListB = oe2Var.b();
                ArrayList arrayList = this.j;
                if (arrayList != arrayListB) {
                    if (arrayList != null) {
                        ListIterator listIterator = arrayList.listIterator();
                        ListIterator listIterator2 = arrayListB.listIterator();
                        while (true) {
                            if (listIterator.hasNext() && listIterator2.hasNext()) {
                                IntentFilter intentFilter = (IntentFilter) listIterator.next();
                                IntentFilter intentFilter2 = (IntentFilter) listIterator2.next();
                                if (intentFilter != intentFilter2) {
                                    if (intentFilter != null && intentFilter2 != null && (iCountActions = intentFilter.countActions()) == intentFilter2.countActions()) {
                                        int i4 = 0;
                                        while (true) {
                                            if (i4 >= iCountActions) {
                                                int iCountCategories = intentFilter.countCategories();
                                                if (iCountCategories == intentFilter2.countCategories()) {
                                                    int i5 = 0;
                                                    while (true) {
                                                        if (i5 >= iCountCategories) {
                                                            continue;
                                                        } else if (intentFilter.getCategory(i5).equals(intentFilter2.getCategory(i5))) {
                                                            i5++;
                                                        }
                                                    }
                                                }
                                            } else if (intentFilter.getAction(i4).equals(intentFilter2.getAction(i4))) {
                                                i4++;
                                            }
                                        }
                                    }
                                }
                            } else if (listIterator.hasNext() || listIterator2.hasNext()) {
                            }
                            arrayList.clear();
                            arrayList.addAll(oe2Var.b());
                            i = 1;
                        }
                    } else {
                        arrayList.clear();
                        arrayList.addAll(oe2Var.b());
                        i = 1;
                    }
                }
                if (this.k != bundle.getInt("playbackType", 1)) {
                    this.k = bundle.getInt("playbackType", 1);
                    i = 1;
                }
                if (this.l != bundle.getInt("playbackStream", -1)) {
                    this.l = bundle.getInt("playbackStream", -1);
                    i = 1;
                }
                if (this.m != bundle.getInt("deviceType")) {
                    this.m = bundle.getInt("deviceType");
                    i = 1;
                }
                int i6 = 3;
                if (this.n != bundle.getInt("volumeHandling", 0)) {
                    this.n = bundle.getInt("volumeHandling", 0);
                    i = 3;
                }
                if (this.o != bundle.getInt("volume")) {
                    this.o = bundle.getInt("volume");
                    i = 3;
                }
                if (this.p != bundle.getInt("volumeMax")) {
                    this.p = bundle.getInt("volumeMax");
                } else {
                    i6 = i;
                }
                if (this.q != bundle.getInt("presentationDisplayId", -1)) {
                    this.q = bundle.getInt("presentationDisplayId", -1);
                    i6 |= 5;
                }
                if (!Objects.equals(this.r, bundle.getBundle("extras"))) {
                    this.r = bundle.getBundle("extras");
                    i6 |= 1;
                }
                if (!Objects.equals(this.s, (IntentSender) bundle.getParcelable("settingsIntent"))) {
                    this.s = (IntentSender) bundle.getParcelable("settingsIntent");
                    i6 |= 1;
                }
                if (this.i != bundle.getBoolean("canDisconnect", false)) {
                    this.i = bundle.getBoolean("canDisconnect", false);
                    i6 |= 5;
                }
                ArrayList arrayListC = oe2Var.c();
                ArrayList arrayList2 = new ArrayList();
                boolean z = arrayListC.size() != this.u.size();
                if (!arrayListC.isEmpty()) {
                    qf2 qf2VarC = vf2.c();
                    int size = arrayListC.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayListC.get(i7);
                        i7++;
                        qf2VarC.getClass();
                        String str = (String) qf2VarC.i.get(new rw2(((ComponentName) this.a.d.S).flattenToShortString(), (String) obj));
                        ArrayList arrayList3 = qf2VarC.h;
                        int size2 = arrayList3.size();
                        int i8 = i3;
                        while (true) {
                            if (i8 >= size2) {
                                i2 = i3;
                                tf2Var = null;
                                break;
                            }
                            Object obj2 = arrayList3.get(i8);
                            i8++;
                            tf2Var = (tf2) obj2;
                            i2 = i3;
                            if (tf2Var.c.equals(str)) {
                                break;
                            }
                            i3 = i2;
                        }
                        if (tf2Var != null) {
                            arrayList2.add(tf2Var);
                            if (!z && !this.u.contains(tf2Var)) {
                                z = true;
                            }
                        }
                        i3 = i2;
                    }
                }
                if (!z) {
                    return i6;
                }
                this.u = arrayList2;
                return i6 | 1;
            }
        }
        return 0;
    }

    public final void j(int i) {
        gf2 gf2Var;
        gf2 gf2Var2;
        vf2.b();
        qf2 qf2VarC = vf2.c();
        int iMin = Math.min(this.p, Math.max(0, i));
        HashMap map = qf2VarC.x;
        if (this == qf2VarC.t && (gf2Var2 = qf2VarC.u) != null) {
            gf2Var2.f(iMin);
        } else {
            if (map.isEmpty() || (gf2Var = (gf2) map.get(this.c)) == null) {
                return;
            }
            gf2Var.f(iMin);
        }
    }

    public final void k(int i) {
        gf2 gf2Var;
        gf2 gf2Var2;
        vf2.b();
        if (i != 0) {
            qf2 qf2VarC = vf2.c();
            HashMap map = qf2VarC.x;
            if (this == qf2VarC.t && (gf2Var2 = qf2VarC.u) != null) {
                gf2Var2.i(i);
            } else {
                if (map.isEmpty() || (gf2Var = (gf2) map.get(this.c)) == null) {
                    return;
                }
                gf2Var.i(i);
            }
        }
    }

    public final void l() {
        vf2.b();
        vf2.c().j(this, 3);
    }

    public final boolean m(String str) {
        vf2.b();
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((IntentFilter) arrayList.get(i)).hasCategory(str)) {
                return true;
            }
        }
        return false;
    }

    public final void n(Collection collection) {
        this.u.clear();
        if (this.v == null) {
            this.v = new tg();
        }
        this.v.clear();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ef2 ef2Var = (ef2) it.next();
            tf2 tf2VarA = this.a.a(ef2Var.a.d());
            if (tf2VarA != null) {
                this.v.put(tf2VarA.c, ef2Var);
                int i = ef2Var.b;
                if (i == 2 || i == 3) {
                    this.u.add(tf2VarA);
                }
            }
        }
        vf2.c().n.b(259, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaRouter.RouteInfo{ uniqueId=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(this.d);
        sb.append(", description=");
        sb.append(this.e);
        sb.append(", iconUri=");
        sb.append(this.f);
        sb.append(", enabled=");
        sb.append(this.g);
        sb.append(", connectionState=");
        sb.append(this.h);
        sb.append(", canDisconnect=");
        sb.append(this.i);
        sb.append(", playbackType=");
        sb.append(this.k);
        sb.append(", playbackStream=");
        sb.append(this.l);
        sb.append(", deviceType=");
        sb.append(this.m);
        sb.append(", volumeHandling=");
        sb.append(this.n);
        sb.append(", volume=");
        sb.append(this.o);
        sb.append(", volumeMax=");
        sb.append(this.p);
        sb.append(", presentationDisplayId=");
        sb.append(this.q);
        sb.append(", extras=");
        sb.append(this.r);
        sb.append(", settingsIntent=");
        sb.append(this.s);
        sb.append(", providerPackageName=");
        sb.append(((ComponentName) this.a.d.S).getPackageName());
        if (e()) {
            sb.append(", members=[");
            int size = this.u.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                if (this.u.get(i) != this) {
                    sb.append(((tf2) this.u.get(i)).c);
                }
            }
            sb.append(']');
        }
        sb.append(" }");
        return sb.toString();
    }
}
