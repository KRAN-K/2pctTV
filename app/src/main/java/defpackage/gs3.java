package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gs3 implements es3, iz {
    public final String a;
    public final p66 b;
    public final int c;
    public final HashSet d;
    public final String[] e;
    public final es3[] f;
    public final List[] g;
    public final boolean[] h;
    public final Map i;
    public final es3[] j;
    public final f74 k;

    public gs3(String str, p66 p66Var, int i, List list, ya0 ya0Var) {
        xv1.f(str, "serialName");
        this.a = str;
        this.b = p66Var;
        this.c = i;
        ArrayList arrayList = ya0Var.b;
        this.d = ic0.u0(arrayList);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.e = strArr;
        this.f = mj5.b(ya0Var.d);
        this.g = (List[]) ya0Var.e.toArray(new List[0]);
        this.h = ic0.r0(ya0Var.f);
        xv1.f(strArr, "<this>");
        eu1 eu1Var = new eu1(new a7(strArr, 1));
        ArrayList arrayList2 = new ArrayList(kc0.B(eu1Var, 10));
        Iterator it = eu1Var.iterator();
        while (true) {
            ez0 ez0Var = (ez0) it;
            if (!ez0Var.S.hasNext()) {
                this.i = q82.k(arrayList2);
                this.j = mj5.b(list);
                this.k = di5.e(new a7(this, 17));
                return;
            }
            du1 du1Var = (du1) ez0Var.next();
            arrayList2.add(new qw2(du1Var.b, Integer.valueOf(du1Var.a)));
        }
    }

    @Override // defpackage.es3
    public final String a() {
        return this.a;
    }

    @Override // defpackage.iz
    public final Set b() {
        return this.d;
    }

    @Override // defpackage.es3
    public final boolean c() {
        return false;
    }

    @Override // defpackage.es3
    public final int d(String str) {
        xv1.f(str, "name");
        Integer num = (Integer) this.i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.es3
    public final int e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gs3) {
            es3 es3Var = (es3) obj;
            if (xv1.a(this.a, es3Var.a()) && Arrays.equals(this.j, ((gs3) obj).j)) {
                int iE = es3Var.e();
                int i = this.c;
                if (i == iE) {
                    for (int i2 = 0; i2 < i; i2++) {
                        es3[] es3VarArr = this.f;
                        if (xv1.a(es3VarArr[i2].a(), es3Var.h(i2).a()) && xv1.a(es3VarArr[i2].getKind(), es3Var.h(i2).getKind())) {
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
        return this.g[i];
    }

    @Override // defpackage.es3
    public final List getAnnotations() {
        return j21.R;
    }

    @Override // defpackage.es3
    public final p66 getKind() {
        return this.b;
    }

    @Override // defpackage.es3
    public final es3 h(int i) {
        return this.f[i];
    }

    public final int hashCode() {
        return ((Number) this.k.getValue()).intValue();
    }

    @Override // defpackage.es3
    public final boolean i(int i) {
        return this.h[i];
    }

    @Override // defpackage.es3
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return ic0.a0(q46.h(0, this.c), ", ", this.a + '(', ")", new y(this, 16), 24);
    }
}
