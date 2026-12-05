package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class qc6 implements h15 {
    public static Map d(rk1 rk1Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = rk1Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            Object wh3Var = linkedHashMap.get(str);
            if (wh3Var == null && !linkedHashMap.containsKey(str)) {
                wh3Var = new wh3();
            }
            wh3 wh3Var2 = (wh3) wh3Var;
            wh3Var2.R++;
            linkedHashMap.put(str, wh3Var2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            xv1.d(entry, "null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace$lambda$4, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace$lambda$4>");
            if ((entry instanceof a02) && !(entry instanceof w72)) {
                ft4.i(entry, "kotlin.collections.MutableMap.MutableEntry");
                throw null;
            }
            entry.setValue(Integer.valueOf(((wh3) entry.getValue()).R));
        }
        ft4.a(linkedHashMap);
        return linkedHashMap;
    }

    @Override // defpackage.h15
    public void a() {
    }

    @Override // defpackage.h15
    public void b() {
    }
}
