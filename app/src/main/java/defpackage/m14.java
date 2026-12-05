package defpackage;

import android.os.Build;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class m14 {
    public static final pl a = new pl("camera2.streamSpec.streamUseCase", Long.TYPE, null);
    public static final HashMap b;
    public static final HashMap c;

    static {
        HashMap map = new HashMap();
        b = map;
        HashMap map2 = new HashMap();
        c = map2;
        if (Build.VERSION.SDK_INT >= 33) {
            HashSet hashSet = new HashSet();
            zv4 zv4Var = zv4.S;
            hashSet.add(zv4Var);
            zv4 zv4Var2 = zv4.W;
            hashSet.add(zv4Var2);
            map.put(4L, hashSet);
            HashSet hashSet2 = new HashSet();
            hashSet2.add(zv4Var);
            hashSet2.add(zv4Var2);
            hashSet2.add(zv4.T);
            map.put(1L, hashSet2);
            HashSet hashSet3 = new HashSet();
            zv4 zv4Var3 = zv4.R;
            hashSet3.add(zv4Var3);
            map.put(2L, hashSet3);
            HashSet hashSet4 = new HashSet();
            zv4 zv4Var4 = zv4.U;
            hashSet4.add(zv4Var4);
            map.put(3L, hashSet4);
            HashSet hashSet5 = new HashSet();
            hashSet5.add(zv4Var);
            hashSet5.add(zv4Var3);
            hashSet5.add(zv4Var4);
            map2.put(4L, hashSet5);
            HashSet hashSet6 = new HashSet();
            hashSet6.add(zv4Var);
            hashSet6.add(zv4Var4);
            map2.put(3L, hashSet6);
        }
    }

    public static h10 a(gg0 gg0Var, long j) {
        pl plVar = a;
        if (gg0Var.h(plVar) && ((Long) gg0Var.e(plVar)).longValue() == j) {
            return null;
        }
        co2 co2VarK = co2.k(gg0Var);
        co2VarK.m(plVar, Long.valueOf(j));
        return new h10(co2VarK, 15);
    }

    public static boolean b(zv4 zv4Var, long j, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (zv4Var != zv4.V) {
            Long lValueOf = Long.valueOf(j);
            HashMap map = b;
            return map.containsKey(lValueOf) && ((Set) map.get(Long.valueOf(j))).contains(zv4Var);
        }
        Long lValueOf2 = Long.valueOf(j);
        HashMap map2 = c;
        if (!map2.containsKey(lValueOf2)) {
            return false;
        }
        Set set = (Set) map2.get(Long.valueOf(j));
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((zv4) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean c(gg0 gg0Var, zv4 zv4Var) {
        if (((Boolean) gg0Var.b(xv4.L, Boolean.FALSE)).booleanValue()) {
            return false;
        }
        pl plVar = ls1.S;
        if (gg0Var.h(plVar)) {
            return zv4Var.ordinal() == 0 && ((Integer) gg0Var.e(plVar)).intValue() == 2;
        }
        return false;
    }
}
