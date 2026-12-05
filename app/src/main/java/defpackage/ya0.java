package defpackage;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ya0 {
    public final String a;
    public final ArrayList b;
    public final HashSet c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;

    public ya0(String str) {
        xv1.f(str, "serialName");
        this.a = str;
        this.b = new ArrayList();
        this.c = new HashSet();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    public static void a(ya0 ya0Var, String str, es3 es3Var) {
        ya0Var.getClass();
        xv1.f(es3Var, "descriptor");
        if (!ya0Var.c.add(str)) {
            StringBuilder sbS = t00.s("Element with name '", str, "' is already registered in ");
            sbS.append(ya0Var.a);
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        ya0Var.b.add(str);
        ya0Var.d.add(es3Var);
        ya0Var.e.add(j21.R);
        ya0Var.f.add(false);
    }
}
