package defpackage;

import com.google.mlkit.common.model.RemoteModelManager;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gf0 extends l16 {
    public final g51 d;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final AtomicReference e = new AtomicReference();

    public gf0(Executor executor, ArrayList arrayList, List list) {
        g51 g51Var = new g51(executor);
        this.d = g51Var;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(me0.b(g51Var, g51.class, w24.class, ge3.class));
        int i = 0;
        arrayList2.add(me0.b(this, gf0.class, new Class[0]));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            me0 me0Var = (me0) it.next();
            if (me0Var != null) {
                arrayList2.add(me0Var);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            arrayList3.add(obj);
        }
        ArrayList arrayList4 = new ArrayList();
        synchronized (this) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                try {
                    df0 df0Var = (df0) ((gd3) it2.next()).get();
                    if (df0Var != null) {
                        arrayList2.addAll(df0Var.getComponents());
                        it2.remove();
                    }
                } catch (dw1 unused) {
                    it2.remove();
                }
            }
            if (this.a.isEmpty()) {
                j86.a(arrayList2);
            } else {
                ArrayList arrayList5 = new ArrayList(this.a.keySet());
                arrayList5.addAll(arrayList2);
                j86.a(arrayList5);
            }
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                final me0 me0Var2 = (me0) obj2;
                this.a.put(me0Var2, new y12(new gd3(this, me0Var2) { // from class: ef0
                    public final gf0 a;
                    public final me0 b;

                    {
                        this.a = this;
                        this.b = me0Var2;
                    }

                    @Override // defpackage.gd3
                    public final Object get() {
                        me0 me0Var3 = this.b;
                        return me0Var3.e.create(new am3(me0Var3, this.a));
                    }
                }));
            }
            arrayList4.addAll(i(arrayList2));
            arrayList4.addAll(j());
            h();
        }
        int size3 = arrayList4.size();
        while (i < size3) {
            Object obj3 = arrayList4.get(i);
            i++;
            ((Runnable) obj3).run();
        }
        Boolean bool = (Boolean) this.e.get();
        if (bool != null) {
            f(this.a, bool.booleanValue());
        }
    }

    @Override // defpackage.ze0
    public final synchronized gd3 b(Class cls) {
        m26.a(cls, "Null interface requested.");
        return (gd3) this.b.get(cls);
    }

    @Override // defpackage.ze0
    public final synchronized gd3 c() {
        d22 d22Var = (d22) this.c.get(RemoteModelManager.RemoteModelManagerRegistration.class);
        if (d22Var != null) {
            return d22Var;
        }
        return ff0.b;
    }

    public final void f(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            me0 me0Var = (me0) entry.getKey();
            gd3 gd3Var = (gd3) entry.getValue();
            int i = me0Var.c;
            if (i == 1 || (i == 2 && z)) {
                gd3Var.get();
            }
        }
        g51 g51Var = this.d;
        synchronized (g51Var) {
            try {
                arrayDeque = g51Var.a;
                if (arrayDeque != null) {
                    g51Var.a = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw cd2.k(it);
            }
        }
    }

    public final void g() {
        HashMap map;
        AtomicReference atomicReference = this.e;
        Boolean bool = Boolean.TRUE;
        while (!atomicReference.compareAndSet(null, bool)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            map = new HashMap(this.a);
        }
        f(map, true);
    }

    public final void h() {
        for (me0 me0Var : this.a.keySet()) {
            for (nt0 nt0Var : me0Var.b) {
                if (nt0Var.b == 2 && !this.c.containsKey(nt0Var.a)) {
                    HashMap map = this.c;
                    Class cls = nt0Var.a;
                    Set set = Collections.EMPTY_SET;
                    d22 d22Var = new d22();
                    d22Var.b = null;
                    d22Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    d22Var.a.addAll(set);
                    map.put(cls, d22Var);
                } else if (this.b.containsKey(nt0Var.a)) {
                    continue;
                } else {
                    int i = nt0Var.b;
                    if (i == 1) {
                        throw new pt0("Unsatisfied dependency for component " + me0Var + ": " + nt0Var.a);
                    }
                    if (i != 2) {
                        HashMap map2 = this.b;
                        Class cls2 = nt0Var.a;
                        v01 v01Var = v01.e0;
                        ff0 ff0Var = ff0.c;
                        jv2 jv2Var = new jv2();
                        jv2Var.a = v01Var;
                        jv2Var.b = ff0Var;
                        map2.put(cls2, jv2Var);
                    }
                }
            }
        }
    }

    public final ArrayList i(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            me0 me0Var = (me0) obj;
            if (me0Var.d == 0) {
                gd3 gd3Var = (gd3) this.a.get(me0Var);
                for (Class cls : me0Var.a) {
                    HashMap map = this.b;
                    if (map.containsKey(cls)) {
                        arrayList2.add(new kg1((jv2) ((gd3) map.get(cls)), gd3Var, 4));
                    } else {
                        map.put(cls, gd3Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList j() {
        HashMap map = this.c;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            me0 me0Var = (me0) entry.getKey();
            if (me0Var.d != 0) {
                gd3 gd3Var = (gd3) entry.getValue();
                for (Class cls : me0Var.a) {
                    if (!map2.containsKey(cls)) {
                        map2.put(cls, new HashSet());
                    }
                    ((Set) map2.get(cls)).add(gd3Var);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                d22 d22Var = (d22) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new lg1(d22Var, (gd3) it.next(), 4));
                }
            } else {
                Class cls2 = (Class) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                d22 d22Var2 = new d22();
                d22Var2.b = null;
                d22Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                d22Var2.a.addAll(set);
                map.put(cls2, d22Var2);
            }
        }
        return arrayList;
    }
}
