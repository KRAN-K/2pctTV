package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s52 {
    public final l83 a;
    public final List b;
    public final String c;

    public s52(Class cls, Class cls2, Class cls3, List list, l65 l65Var) {
        this.a = l65Var;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.b = list;
        this.c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final al3 a(int i, int i2, wm0 wm0Var, lv2 lv2Var, jf4 jf4Var) {
        l83 l83Var = this.a;
        Object objC = l83Var.c();
        j26.c(objC, "Argument must not be null");
        List list = (List) objC;
        try {
            List list2 = this.b;
            int size = list2.size();
            al3 al3VarA = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    al3VarA = ((xn0) list2.get(i3)).a(i, i2, wm0Var, lv2Var, jf4Var);
                } catch (sh1 e) {
                    list.add(e);
                }
                if (al3VarA != null) {
                    break;
                }
            }
            if (al3VarA == null) {
                throw new sh1(this.c, new ArrayList(list));
            }
            l83Var.a(list);
            return al3VarA;
        } catch (Throwable th) {
            l83Var.a(list);
            throw th;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.b.toArray()) + '}';
    }
}
