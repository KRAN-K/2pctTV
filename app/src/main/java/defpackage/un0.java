package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class un0 {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public qh1 c;
    public Object d;
    public int e;
    public int f;
    public Class g;
    public fj0 h;
    public lv2 i;
    public Map j;
    public Class k;
    public boolean l;
    public boolean m;
    public h02 n;
    public sa3 o;
    public uv0 p;
    public boolean q;
    public boolean r;

    public final ArrayList a() {
        boolean z = this.m;
        ArrayList arrayList = this.b;
        if (!z) {
            this.m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i = 0; i < size; i++) {
                gm2 gm2Var = (gm2) arrayListB.get(i);
                h02 h02Var = gm2Var.a;
                List list = gm2Var.b;
                if (!arrayList.contains(h02Var)) {
                    arrayList.add(gm2Var.a);
                }
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (!arrayList.contains(list.get(i2))) {
                        arrayList.add(list.get(i2));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z = this.l;
        ArrayList arrayList = this.a;
        if (!z) {
            this.l = true;
            arrayList.clear();
            List listF = this.c.b.f(this.d);
            int size = listF.size();
            for (int i = 0; i < size; i++) {
                gm2 gm2VarB = ((hm2) listF.get(i)).b(this.d, this.e, this.f, this.i);
                if (gm2VarB != null) {
                    arrayList.add(gm2VarB);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final s52 c(Class cls) {
        s52 s52Var;
        Class cls2;
        Class cls3;
        Class cls4;
        s52 s52Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        kl3 kl3Var;
        Class cls5 = cls;
        m41 m41Var = this.c.b;
        Class cls6 = this.g;
        Class cls7 = this.k;
        t52 t52Var = (t52) m41Var.i;
        nn2 nn2Var = (nn2) t52Var.b.getAndSet(null);
        if (nn2Var == null) {
            nn2Var = new nn2();
        }
        nn2Var.a = cls5;
        nn2Var.b = cls6;
        nn2Var.c = cls7;
        synchronized (t52Var.a) {
            s52Var = (s52) t52Var.a.getOrDefault(nn2Var, null);
        }
        t52Var.b.set(nn2Var);
        ((t52) m41Var.i).getClass();
        if (t52.c.equals(s52Var)) {
            return null;
        }
        if (s52Var != null) {
            return s52Var;
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayListO = ((v06) m41Var.c).o(cls5, cls6);
        int size = arrayListO.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            Class<?> cls8 = (Class) arrayListO.get(i);
            ArrayList arrayListH = ((m31) m41Var.f).h(cls8, cls7);
            int size2 = arrayListH.size();
            int i3 = 0;
            while (i3 < size2) {
                int i4 = i3 + 1;
                Class cls9 = (Class) arrayListH.get(i3);
                v06 v06Var = (v06) m41Var.c;
                synchronized (v06Var) {
                    arrayList = new ArrayList();
                    ArrayList arrayList4 = (ArrayList) v06Var.S;
                    int size3 = arrayList4.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj = arrayList4.get(i5);
                        int i6 = i5 + 1;
                        String str = (String) obj;
                        ArrayList arrayList5 = arrayListH;
                        List list = (List) ((HashMap) v06Var.T).get(str);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                el3 el3Var = (el3) it.next();
                                Iterator it2 = it;
                                if (el3Var.a.isAssignableFrom(cls5) && cls8.isAssignableFrom(el3Var.b)) {
                                    arrayList.add(el3Var.c);
                                }
                                it = it2;
                            }
                        }
                        arrayListH = arrayList5;
                        i5 = i6;
                    }
                    arrayList2 = arrayListH;
                }
                m31 m31Var = (m31) m41Var.f;
                synchronized (m31Var) {
                    if (cls9.isAssignableFrom(cls8)) {
                        kl3Var = df6.h0;
                    } else {
                        ArrayList arrayList6 = m31Var.R;
                        int size4 = arrayList6.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size4) {
                                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                            }
                            Object obj2 = arrayList6.get(i7);
                            i7++;
                            oj4 oj4Var = (oj4) obj2;
                            ArrayList arrayList7 = arrayList6;
                            if (oj4Var.a.isAssignableFrom(cls8) && cls9.isAssignableFrom(oj4Var.b)) {
                                kl3Var = oj4Var.c;
                                break;
                            }
                            cls5 = cls;
                            arrayList6 = arrayList7;
                        }
                    }
                }
                arrayList3.add(new xn0(cls5, cls8, cls9, arrayList, kl3Var, (l65) m41Var.j));
                cls5 = cls;
                size2 = size2;
                i3 = i4;
                arrayListH = arrayList2;
            }
            cls5 = cls;
            i = i2;
        }
        if (arrayList3.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            s52Var2 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            s52Var2 = new s52(cls2, cls3, cls4, arrayList3, (l65) m41Var.j);
        }
        t52 t52Var2 = (t52) m41Var.i;
        synchronized (t52Var2.a) {
            t52Var2.a.put(new nn2(cls2, cls3, cls4), s52Var2 != null ? s52Var2 : t52.c);
        }
        return s52Var2;
    }

    public final j31 d(Object obj) {
        j31 j31Var;
        m31 m31Var = (m31) this.c.b.b;
        Class<?> cls = obj.getClass();
        synchronized (m31Var) {
            ArrayList arrayList = m31Var.R;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    j31Var = null;
                    break;
                }
                Object obj2 = arrayList.get(i);
                i++;
                l31 l31Var = (l31) obj2;
                if (l31Var.a.isAssignableFrom(cls)) {
                    j31Var = l31Var.b;
                    break;
                }
            }
        }
        if (j31Var != null) {
            return j31Var;
        }
        throw new bj3("Failed to find source encoder for data class: " + obj.getClass());
    }

    public final rj4 e(Class cls) {
        rj4 rj4Var = (rj4) this.j.get(cls);
        if (rj4Var == null) {
            for (Map.Entry entry : this.j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    rj4Var = (rj4) entry.getValue();
                    break;
                }
            }
        }
        if (rj4Var != null) {
            return rj4Var;
        }
        if (!this.j.isEmpty() || !this.q) {
            return su4.b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
