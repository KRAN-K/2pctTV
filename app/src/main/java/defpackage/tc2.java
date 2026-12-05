package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tc2 {
    public static final tc2 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public final String a;
    public final oc2 b;
    public final nc2 c;
    public final bd2 d;
    public final jc2 e;
    public final pc2 f;

    static {
        hc2 hc2Var = new hc2();
        qt1 qt1Var = st1.S;
        dj3 dj3Var = dj3.V;
        List list = Collections.EMPTY_LIST;
        dj3 dj3Var2 = dj3.V;
        mc2 mc2Var = new mc2();
        g = new tc2("", new jc2(hc2Var), null, new nc2(mc2Var), bd2.J, pc2.d);
        h = Integer.toString(0, 36);
        i = Integer.toString(1, 36);
        j = Integer.toString(2, 36);
        k = Integer.toString(3, 36);
        l = Integer.toString(4, 36);
        m = Integer.toString(5, 36);
    }

    public tc2(String str, jc2 jc2Var, oc2 oc2Var, nc2 nc2Var, bd2 bd2Var, pc2 pc2Var) {
        this.a = str;
        this.b = oc2Var;
        this.c = nc2Var;
        this.d = bd2Var;
        this.e = jc2Var;
        this.f = pc2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r1v58 */
    public static tc2 b(Bundle bundle) {
        jc2 jc2Var;
        pc2 pc2Var;
        Map mapA;
        lc2 lc2Var;
        fc2 fc2Var;
        dj3 dj3VarF;
        dj3 dj3VarB;
        oc2 oc2Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        nc2 nc2VarB = bundle2 == null ? nc2.f : nc2.b(bundle2);
        Bundle bundle3 = bundle.getBundle(j);
        bd2 bd2VarB = bundle3 == null ? bd2.J : bd2.b(bundle3);
        Bundle bundle4 = bundle.getBundle(k);
        boolean z = false;
        if (bundle4 == null) {
            jc2Var = jc2.p;
        } else {
            hc2 hc2Var = new hc2();
            String str = ic2.i;
            ic2 ic2Var = ic2.h;
            long j2 = ic2Var.a;
            long j3 = ic2Var.d;
            long j4 = ic2Var.b;
            long jQ = lw4.Q(bundle4.getLong(str, j2));
            boolean z2 = true;
            r26.c(jQ >= 0);
            hc2Var.a = jQ;
            long jQ2 = lw4.Q(bundle4.getLong(ic2.j, ic2Var.c));
            r26.c(jQ2 == Long.MIN_VALUE || jQ2 >= 0);
            hc2Var.b = jQ2;
            hc2Var.c = bundle4.getBoolean(ic2.k, ic2Var.e);
            hc2Var.d = bundle4.getBoolean(ic2.l, ic2Var.f);
            hc2Var.e = bundle4.getBoolean(ic2.m, ic2Var.g);
            long j5 = bundle4.getLong(ic2.n, j4);
            if (j5 != j4) {
                r26.c(j5 >= 0);
                hc2Var.a = j5;
            }
            long j6 = bundle4.getLong(ic2.o, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z2 = false;
                }
                r26.c(z2);
                hc2Var.b = j6;
            }
            jc2Var = new jc2(hc2Var);
        }
        jc2 jc2Var2 = jc2Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            pc2Var = pc2.d;
        } else {
            ah2 ah2Var = new ah2();
            ah2Var.R = (Uri) bundle5.getParcelable(pc2.e);
            ah2Var.S = bundle5.getString(pc2.f);
            ah2Var.T = bundle5.getBundle(pc2.g);
            pc2Var = new pc2(ah2Var);
        }
        pc2 pc2Var2 = pc2Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            oc2Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(oc2.k);
            if (bundle7 == null) {
                lc2Var = null;
            } else {
                String string2 = bundle7.getString(lc2.i);
                string2.getClass();
                UUID uuidFromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(lc2.j);
                String str2 = lc2.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str2);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    mapA = ij3.X;
                } else {
                    HashMap map = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str3 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str3);
                            if (string3 != null) {
                                map.put(str3, string3);
                            }
                        }
                    }
                    mapA = ut1.a(map);
                }
                boolean z3 = bundle7.getBoolean(lc2.l, false);
                boolean z4 = bundle7.getBoolean(lc2.m, false);
                boolean z5 = bundle7.getBoolean(lc2.n, false);
                String str4 = lc2.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str4);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                st1 st1VarM = st1.m(arrayList);
                byte[] byteArray = bundle7.getByteArray(lc2.p);
                kc2 kc2Var = new kc2();
                kc2Var.d = uuidFromString;
                kc2Var.e = uri;
                kc2Var.f = ut1.a(mapA);
                kc2Var.a = z3;
                kc2Var.c = z5;
                kc2Var.b = z4;
                kc2Var.g = st1.m(st1VarM);
                kc2Var.h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : 0;
                lc2Var = new lc2(kc2Var);
            }
            Bundle bundle10 = bundle6.getBundle(oc2.l);
            if (bundle10 == null) {
                fc2Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(fc2.b);
                uri2.getClass();
                qd1 qd1Var = new qd1(10, z);
                qd1Var.S = uri2;
                fc2Var = new fc2(qd1Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(oc2.m);
            if (parcelableArrayList == null) {
                qt1 qt1Var = st1.S;
                dj3VarF = dj3.V;
            } else {
                pt1 pt1VarL = st1.l();
                int i2 = 0;
                while (i2 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i2);
                    bundle11.getClass();
                    pt1VarL.a(new x04(bundle11.getInt(x04.U, 0), bundle11.getInt(x04.V, 0), bundle11.getInt(x04.W, 0)));
                    i2++;
                    parcelableArrayList = parcelableArrayList;
                }
                dj3VarF = pt1VarL.f();
            }
            dj3 dj3Var = dj3VarF;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(oc2.o);
            if (parcelableArrayList2 == null) {
                qt1 qt1Var2 = st1.S;
                dj3VarB = dj3.V;
            } else {
                dj3VarB = xx.b(new y61(15), parcelableArrayList2);
            }
            dj3 dj3Var2 = dj3VarB;
            long j7 = bundle6.getLong(oc2.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(oc2.i);
            uri3.getClass();
            oc2Var = new oc2(uri3, bundle6.getString(oc2.j), lc2Var, fc2Var, dj3Var, bundle6.getString(oc2.n), dj3Var2, j7);
        }
        return new tc2(string, jc2Var2, oc2Var, nc2VarB, bd2VarB, pc2Var2);
    }

    public static tc2 c(Uri uri) {
        oc2 oc2Var;
        hc2 hc2Var = new hc2();
        kc2 kc2Var = new kc2();
        List list = Collections.EMPTY_LIST;
        dj3 dj3Var = dj3.V;
        mc2 mc2Var = new mc2();
        pc2 pc2Var = pc2.d;
        r26.g(((Uri) kc2Var.e) == null || ((UUID) kc2Var.d) != null);
        lc2 lc2Var = null;
        if (uri != null) {
            if (((UUID) kc2Var.d) != null) {
                lc2Var = new lc2(kc2Var);
            }
            oc2Var = new oc2(uri, null, lc2Var, null, list, null, dj3Var, -9223372036854775807L);
        } else {
            oc2Var = null;
        }
        return new tc2("", new jc2(hc2Var), oc2Var, new nc2(mc2Var), bd2.J, pc2Var);
    }

    public final gc2 a() {
        gc2 gc2Var = new gc2();
        gc2Var.f = new hc2();
        gc2Var.g = new kc2();
        gc2Var.h = Collections.EMPTY_LIST;
        gc2Var.i = dj3.V;
        gc2Var.l = new mc2();
        gc2Var.m = pc2.d;
        gc2Var.a = -9223372036854775807L;
        hc2 hc2Var = new hc2();
        jc2 jc2Var = this.e;
        hc2Var.a = jc2Var.b;
        hc2Var.b = jc2Var.d;
        hc2Var.c = jc2Var.e;
        hc2Var.d = jc2Var.f;
        hc2Var.e = jc2Var.g;
        gc2Var.f = hc2Var;
        gc2Var.b = this.a;
        gc2Var.k = this.d;
        gc2Var.l = this.c.a();
        gc2Var.m = this.f;
        oc2 oc2Var = this.b;
        if (oc2Var != null) {
            gc2Var.d = oc2Var.f;
            gc2Var.c = oc2Var.b;
            gc2Var.e = oc2Var.a;
            gc2Var.h = oc2Var.e;
            gc2Var.i = oc2Var.g;
            lc2 lc2Var = oc2Var.c;
            gc2Var.g = lc2Var != null ? lc2Var.a() : new kc2();
            gc2Var.j = oc2Var.d;
            gc2Var.a = oc2Var.h;
        }
        return gc2Var;
    }

    public final Bundle d(boolean z) {
        oc2 oc2Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        nc2 nc2Var = nc2.f;
        nc2 nc2Var2 = this.c;
        if (!nc2Var2.equals(nc2Var)) {
            bundle.putBundle(i, nc2Var2.c());
        }
        bd2 bd2Var = bd2.J;
        bd2 bd2Var2 = this.d;
        if (!bd2Var2.equals(bd2Var)) {
            bundle.putBundle(j, bd2Var2.c());
        }
        ic2 ic2Var = ic2.h;
        jc2 jc2Var = this.e;
        if (!jc2Var.equals(ic2Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = jc2Var.a;
            if (j2 != ic2Var.a) {
                bundle2.putLong(ic2.i, j2);
            }
            long j3 = jc2Var.c;
            if (j3 != ic2Var.c) {
                bundle2.putLong(ic2.j, j3);
            }
            long j4 = jc2Var.b;
            if (j4 != ic2Var.b) {
                bundle2.putLong(ic2.n, j4);
            }
            long j5 = jc2Var.d;
            if (j5 != ic2Var.d) {
                bundle2.putLong(ic2.o, j5);
            }
            boolean z2 = jc2Var.e;
            if (z2 != ic2Var.e) {
                bundle2.putBoolean(ic2.k, z2);
            }
            boolean z3 = jc2Var.f;
            if (z3 != ic2Var.f) {
                bundle2.putBoolean(ic2.l, z3);
            }
            boolean z4 = jc2Var.g;
            if (z4 != ic2Var.g) {
                bundle2.putBoolean(ic2.m, z4);
            }
            bundle.putBundle(k, bundle2);
        }
        pc2 pc2Var = pc2.d;
        pc2 pc2Var2 = this.f;
        if (!pc2Var2.equals(pc2Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = pc2Var2.a;
            if (uri != null) {
                bundle3.putParcelable(pc2.e, uri);
            }
            String str2 = pc2Var2.b;
            if (str2 != null) {
                bundle3.putString(pc2.f, str2);
            }
            Bundle bundle4 = pc2Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(pc2.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (oc2Var = this.b) != null) {
            st1 st1Var = oc2Var.g;
            List list = oc2Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(oc2.i, oc2Var.a);
            String str3 = oc2Var.b;
            if (str3 != null) {
                bundle5.putString(oc2.j, str3);
            }
            lc2 lc2Var = oc2Var.c;
            if (lc2Var != null) {
                String str4 = oc2.k;
                st1 st1Var2 = lc2Var.g;
                ut1 ut1Var = lc2Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(lc2.i, lc2Var.a.toString());
                Uri uri2 = lc2Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(lc2.j, uri2);
                }
                if (!ut1Var.isEmpty()) {
                    String str5 = lc2.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : ut1Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z5 = lc2Var.d;
                if (z5) {
                    bundle6.putBoolean(lc2.l, z5);
                }
                boolean z6 = lc2Var.e;
                if (z6) {
                    bundle6.putBoolean(lc2.m, z6);
                }
                boolean z7 = lc2Var.f;
                if (z7) {
                    bundle6.putBoolean(lc2.n, z7);
                }
                if (!st1Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(lc2.o, new ArrayList<>(st1Var2));
                }
                byte[] bArr = lc2Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(lc2.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            fc2 fc2Var = oc2Var.d;
            if (fc2Var != null) {
                String str6 = oc2.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(fc2.b, fc2Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(oc2.m, xx.e(list, new y61(13)));
            }
            String str7 = oc2Var.f;
            if (str7 != null) {
                bundle5.putString(oc2.n, str7);
            }
            if (!st1Var.isEmpty()) {
                bundle5.putParcelableArrayList(oc2.o, xx.e(st1Var, new y61(14)));
            }
            long j6 = oc2Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(oc2.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc2)) {
            return false;
        }
        tc2 tc2Var = (tc2) obj;
        return lw4.a(this.a, tc2Var.a) && this.e.equals(tc2Var.e) && lw4.a(this.b, tc2Var.b) && lw4.a(this.c, tc2Var.c) && lw4.a(this.d, tc2Var.d) && lw4.a(this.f, tc2Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        oc2 oc2Var = this.b;
        return this.f.hashCode() + ((this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((iHashCode + (oc2Var != null ? oc2Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
