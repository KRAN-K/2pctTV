package defpackage;

import android.net.Uri;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oc2 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final Uri a;
    public final String b;
    public final lc2 c;
    public final fc2 d;
    public final List e;
    public final String f;
    public final st1 g;
    public final long h;

    static {
        int i2 = lw4.a;
        i = Integer.toString(0, 36);
        j = Integer.toString(1, 36);
        k = Integer.toString(2, 36);
        l = Integer.toString(3, 36);
        m = Integer.toString(4, 36);
        n = Integer.toString(5, 36);
        o = Integer.toString(6, 36);
        p = Integer.toString(7, 36);
    }

    public oc2(Uri uri, String str, lc2 lc2Var, fc2 fc2Var, List list, String str2, st1 st1Var, long j2) {
        this.a = uri;
        this.b = nl2.n(str);
        this.c = lc2Var;
        this.d = fc2Var;
        this.e = list;
        this.f = str2;
        this.g = st1Var;
        pt1 pt1VarL = st1.l();
        for (int i2 = 0; i2 < st1Var.size(); i2++) {
            sc2 sc2Var = (sc2) st1Var.get(i2);
            rc2 rc2Var = new rc2();
            rc2Var.a = sc2Var.a;
            rc2Var.b = sc2Var.b;
            rc2Var.c = sc2Var.c;
            rc2Var.d = sc2Var.d;
            rc2Var.e = sc2Var.e;
            rc2Var.f = sc2Var.f;
            rc2Var.g = sc2Var.g;
            pt1VarL.a(new qc2(rc2Var));
        }
        pt1VarL.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oc2)) {
            return false;
        }
        oc2 oc2Var = (oc2) obj;
        return this.a.equals(oc2Var.a) && lw4.a(this.b, oc2Var.b) && lw4.a(this.c, oc2Var.c) && lw4.a(this.d, oc2Var.d) && this.e.equals(oc2Var.e) && lw4.a(this.f, oc2Var.f) && this.g.equals(oc2Var.g) && Long.valueOf(this.h).equals(Long.valueOf(oc2Var.h));
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        lc2 lc2Var = this.c;
        int iHashCode3 = (iHashCode2 + (lc2Var == null ? 0 : lc2Var.hashCode())) * 31;
        fc2 fc2Var = this.d;
        int iHashCode4 = (this.e.hashCode() + ((iHashCode3 + (fc2Var == null ? 0 : fc2Var.hashCode())) * 31)) * 31;
        String str2 = this.f;
        return (int) ((((long) ((this.g.hashCode() + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31)) * 31) + this.h);
    }
}
