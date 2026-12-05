package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class mv2 implements gg0 {
    public static final ts S;
    public static final mv2 T;
    public final TreeMap R;

    static {
        ts tsVar = new ts(13);
        S = tsVar;
        T = new mv2(new TreeMap(tsVar));
    }

    public mv2(TreeMap treeMap) {
        this.R = treeMap;
    }

    public static mv2 d(gg0 gg0Var) {
        if (mv2.class.equals(gg0Var.getClass())) {
            return (mv2) gg0Var;
        }
        TreeMap treeMap = new TreeMap(S);
        for (pl plVar : gg0Var.c()) {
            Set<fg0> setF = gg0Var.f(plVar);
            ArrayMap arrayMap = new ArrayMap();
            for (fg0 fg0Var : setF) {
                arrayMap.put(fg0Var, gg0Var.g(plVar, fg0Var));
            }
            treeMap.put(plVar, arrayMap);
        }
        return new mv2(treeMap);
    }

    @Override // defpackage.gg0
    public final void a(p00 p00Var) {
        for (Map.Entry entry : this.R.tailMap(new pl("camera2.captureRequest.option.", Void.class, null)).entrySet()) {
            if (!((pl) entry.getKey()).a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            pl plVar = (pl) entry.getKey();
            hn3 hn3Var = (hn3) p00Var.S;
            gg0 gg0Var = (gg0) p00Var.T;
            ((co2) hn3Var.S).l(plVar, gg0Var.i(plVar), gg0Var.e(plVar));
        }
    }

    @Override // defpackage.gg0
    public final Object b(pl plVar, Object obj) {
        try {
            return e(plVar);
        } catch (IllegalArgumentException unused) {
            return obj;
        }
    }

    @Override // defpackage.gg0
    public final Set c() {
        return Collections.unmodifiableSet(this.R.keySet());
    }

    @Override // defpackage.gg0
    public final Object e(pl plVar) {
        Map map = (Map) this.R.get(plVar);
        if (map != null) {
            return map.get((fg0) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + plVar);
    }

    @Override // defpackage.gg0
    public final Set f(pl plVar) {
        Map map = (Map) this.R.get(plVar);
        return map == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.gg0
    public final Object g(pl plVar, fg0 fg0Var) {
        Map map = (Map) this.R.get(plVar);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + plVar);
        }
        if (map.containsKey(fg0Var)) {
            return map.get(fg0Var);
        }
        throw new IllegalArgumentException("Option does not exist: " + plVar + " with priority=" + fg0Var);
    }

    @Override // defpackage.gg0
    public final boolean h(pl plVar) {
        return this.R.containsKey(plVar);
    }

    @Override // defpackage.gg0
    public final fg0 i(pl plVar) {
        Map map = (Map) this.R.get(plVar);
        if (map != null) {
            return (fg0) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + plVar);
    }
}
