package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q42 {
    public static final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    public static Set a(Context context, String str) {
        xv1.f(context, "ctx");
        xv1.f(str, "list");
        int iE = j93.a.e(context);
        Integer numValueOf = Integer.valueOf(iE);
        if (iE <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Set<String> stringSet = context.getSharedPreferences("clipbox_list_sync", 0).getStringSet("base_" + str + "_" + iIntValue, null);
            if (stringSet != null) {
                return ic0.B0(stringSet);
            }
        }
        return null;
    }

    public static String b(int i, String str) {
        xv1.f(str, "type");
        if (c24.J(str)) {
            str = "movie";
        }
        return i + "_" + ((Object) str);
    }

    public static String c(mo2 mo2Var) {
        return b(mo2Var.a, mo2Var.b);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    public static o42 d(List list, ao aoVar, Set set) {
        long j;
        boolean z;
        xv1.f(list, "local");
        xv1.f(aoVar, "server");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = aoVar.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mo2 mo2Var = (mo2) obj;
            linkedHashMap.put(c(mo2Var), mo2Var);
        }
        HashMap map = new HashMap();
        Iterator it = aoVar.b.iterator();
        while (true) {
            j = 0;
            if (!it.hasNext()) {
                break;
            }
            bo boVar = (bo) it.next();
            String strB = b(boVar.a, boVar.b);
            Long l = (Long) map.get(strB);
            if (l == null) {
                l = 0L;
            }
            map.put(strB, Long.valueOf(Math.max(l.longValue(), boVar.c)));
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            mo2 mo2Var2 = (mo2) it2.next();
            String strC = c(mo2Var2);
            long j2 = mo2Var2.h;
            if (hashSet.add(strC)) {
                mo2 mo2Var3 = (mo2) linkedHashMap.get(strC);
                if (mo2Var3 != null) {
                    String str = mo2Var2.d;
                    if (str == null) {
                        str = mo2Var3.d;
                    }
                    String str2 = mo2Var2.c;
                    if (c24.J(str2)) {
                        str2 = mo2Var3.c;
                    }
                    String str3 = mo2Var2.f;
                    if (c24.J(str3)) {
                        str3 = mo2Var3.f;
                    }
                    long j3 = j;
                    double d = mo2Var2.g;
                    if (d <= 0.0d) {
                        d = mo2Var3.g;
                    }
                    List listV = jc0.v(Long.valueOf(j2), Long.valueOf(mo2Var3.h));
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : listV) {
                        if (((Number) obj2).longValue() > j3) {
                            arrayList3.add(obj2);
                        }
                    }
                    Long l2 = (Long) ic0.f0(arrayList3);
                    arrayList2.add(mo2.a(mo2Var2, str2, str, str3, d, l2 != null ? l2.longValue() : j3, 19));
                    j = j3;
                } else if (set == null || !set.contains(strC)) {
                    Long l3 = (Long) map.get(strC);
                    if (l3 == null || j2 > l3.longValue()) {
                        arrayList2.add(mo2Var2);
                    }
                }
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str4 = (String) entry.getKey();
            mo2 mo2Var4 = (mo2) entry.getValue();
            if (!hashSet.contains(str4) && (set == null || !set.contains(str4))) {
                arrayList2.add(mo2Var4);
                hashSet.add(str4);
            }
        }
        ArrayList arrayList4 = new ArrayList(kc0.B(arrayList2, 10));
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            arrayList4.add(c((mo2) obj3));
        }
        HashSet hashSetU0 = ic0.u0(arrayList4);
        int iC = q82.c(kc0.B(list, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC);
        for (Object obj4 : list) {
            linkedHashMap2.put(c((mo2) obj4), obj4);
        }
        if (arrayList2.size() != list.size()) {
            z = true;
        } else {
            if (!arrayList2.isEmpty()) {
                int size3 = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size3) {
                        Object obj5 = arrayList2.get(i3);
                        i3++;
                        mo2 mo2Var5 = (mo2) obj5;
                        if (!xv1.a(linkedHashMap2.get(c(mo2Var5)), mo2Var5)) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        return new o42(ic0.o0(new p42(0), arrayList2), z, !hashSetU0.equals(linkedHashMap.keySet()));
    }

    public static List e(List list, Set set) {
        xv1.f(list, "local");
        if (set == null || set.isEmpty()) {
            return j21.R;
        }
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(c((mo2) it.next()));
        }
        HashSet hashSetU0 = ic0.u0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : set) {
            if (!hashSetU0.contains((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            String str = (String) obj2;
            Integer numK = j24.k(c24.j0(str, '_'));
            bo boVar = numK != null ? new bo(numK.intValue(), 0L, c24.e0(str, '_', str)) : null;
            if (boVar != null) {
                arrayList3.add(boVar);
            }
        }
        return arrayList3;
    }

    public static void f(Context context, String str, Set set) {
        xv1.f(context, "ctx");
        xv1.f(str, "list");
        int iE = j93.a.e(context);
        Integer numValueOf = Integer.valueOf(iE);
        if (iE <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            context.getSharedPreferences("clipbox_list_sync", 0).edit().putStringSet("base_" + str + "_" + iIntValue, new HashSet(set)).apply();
        }
    }
}
