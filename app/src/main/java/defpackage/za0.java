package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class za0 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public za0(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            q22 q22Var = (q22) entry.getValue();
            List arrayList = (List) this.a.get(q22Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(q22Var, arrayList);
            }
            arrayList.add((ab0) entry.getKey());
        }
    }

    public static void a(List list, d32 d32Var, q22 q22Var, c32 c32Var) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ab0 ab0Var = (ab0) list.get(size);
                Method method = ab0Var.b;
                try {
                    int i = ab0Var.a;
                    if (i == 0) {
                        method.invoke(c32Var, null);
                    } else if (i == 1) {
                        method.invoke(c32Var, d32Var);
                    } else if (i == 2) {
                        method.invoke(c32Var, d32Var, q22Var);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException("Failed to call observer method", e2.getCause());
                }
            }
        }
    }
}
