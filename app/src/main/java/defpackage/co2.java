package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class co2 extends mv2 implements zn2 {
    public static co2 j() {
        return new co2(new TreeMap(mv2.S));
    }

    public static co2 k(gg0 gg0Var) {
        TreeMap treeMap = new TreeMap(mv2.S);
        for (pl plVar : gg0Var.c()) {
            Set<fg0> setF = gg0Var.f(plVar);
            ArrayMap arrayMap = new ArrayMap();
            for (fg0 fg0Var : setF) {
                arrayMap.put(fg0Var, gg0Var.g(plVar, fg0Var));
            }
            treeMap.put(plVar, arrayMap);
        }
        return new co2(treeMap);
    }

    public final void l(pl plVar, fg0 fg0Var, Object obj) {
        fg0 fg0Var2;
        TreeMap treeMap = this.R;
        Map map = (Map) treeMap.get(plVar);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(plVar, arrayMap);
            arrayMap.put(fg0Var, obj);
            return;
        }
        fg0 fg0Var3 = (fg0) Collections.min(map.keySet());
        if (Objects.equals(map.get(fg0Var3), obj) || fg0Var3 != (fg0Var2 = fg0.S) || fg0Var != fg0Var2) {
            map.put(fg0Var, obj);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + plVar.a + ", existing value (" + fg0Var3 + ")=" + map.get(fg0Var3) + ", conflicting (" + fg0Var + ")=" + obj);
    }

    public final void m(pl plVar, Object obj) {
        l(plVar, fg0.T, obj);
    }
}
