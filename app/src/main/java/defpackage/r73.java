package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public class r73 implements es3, iz {
    public final String a;
    public final wg1 b;
    public final int c;
    public int d = -1;
    public final String[] e;
    public final List[] f;
    public final boolean[] g;
    public Object h;
    public final Object i;
    public final Object j;
    public final Object k;

    public r73(String str, wg1 wg1Var, int i) {
        this.a = str;
        this.b = wg1Var;
        this.c = i;
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            strArr[i2] = "[UNINITIALIZED]";
        }
        this.e = strArr;
        int i3 = this.c;
        this.f = new List[i3];
        this.g = new boolean[i3];
        this.h = k21.R;
        e22[] e22VarArr = e22.R;
        this.i = di5.d(new q73(this, 1));
        this.j = di5.d(new q73(this, 2));
        this.k = di5.d(new q73(this, 0));
    }

    @Override // defpackage.es3
    public final String a() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // defpackage.iz
    public final Set b() {
        return this.h.keySet();
    }

    @Override // defpackage.es3
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // defpackage.es3
    public final int d(String str) {
        xv1.f(str, "name");
        Integer num = (Integer) this.h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.es3
    public final int e() {
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, x12] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, x12] */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r73) {
            es3 es3Var = (es3) obj;
            if (this.a.equals(es3Var.a()) && Arrays.equals((es3[]) this.j.getValue(), (es3[]) ((r73) obj).j.getValue())) {
                int iE = es3Var.e();
                int i = this.c;
                if (i == iE) {
                    for (int i2 = 0; i2 < i; i2++) {
                        if (xv1.a(h(i2).a(), es3Var.h(i2).a()) && xv1.a(h(i2).getKind(), es3Var.h(i2).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.es3
    public final String f(int i) {
        return this.e[i];
    }

    @Override // defpackage.es3
    public final List g(int i) {
        List list = this.f[i];
        return list == null ? j21.R : list;
    }

    @Override // defpackage.es3
    public final List getAnnotations() {
        return j21.R;
    }

    @Override // defpackage.es3
    public p66 getKind() {
        return r24.b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, x12] */
    @Override // defpackage.es3
    public es3 h(int i) {
        return ((e02[]) this.i.getValue())[i].getDescriptor();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, x12] */
    public int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // defpackage.es3
    public final boolean i(int i) {
        return this.g[i];
    }

    @Override // defpackage.es3
    public boolean isInline() {
        return false;
    }

    public final void j(String str, boolean z) {
        xv1.f(str, "name");
        int i = this.d + 1;
        this.d = i;
        String[] strArr = this.e;
        strArr[i] = str;
        this.g[i] = z;
        this.f[i] = null;
        if (i == this.c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                map.put(strArr[i2], Integer.valueOf(i2));
            }
            this.h = map;
        }
    }

    public String toString() {
        return ic0.a0(q46.h(0, this.c), ", ", this.a.concat("("), ")", new y(this, 11), 24);
    }
}
