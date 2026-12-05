package defpackage;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ca4 implements fa4, nf1, x71 {
    public static final ca4 S = new ca4(7);
    public static final ca4 T = new ca4(8);
    public static final ca4 U = new ca4(9);
    public static final ca4 V = new ca4(10);
    public static final ca4 W = new ca4(11);
    public final /* synthetic */ int R;

    public /* synthetic */ ca4(int i) {
        this.R = i;
    }

    @Override // defpackage.nf1
    public Object apply(Object obj) {
        dj3 dj3VarB;
        int i = 0;
        switch (this.R) {
            case 1:
                Bundle bundle = (Bundle) obj;
                Bundle bundle2 = bundle.getBundle(pb4.t);
                tc2 tc2VarB = bundle2 != null ? tc2.b(bundle2) : tc2.g;
                long j = bundle.getLong(pb4.u, -9223372036854775807L);
                long j2 = bundle.getLong(pb4.v, -9223372036854775807L);
                long j3 = bundle.getLong(pb4.w, -9223372036854775807L);
                boolean z = bundle.getBoolean(pb4.x, false);
                boolean z2 = bundle.getBoolean(pb4.y, false);
                Bundle bundle3 = bundle.getBundle(pb4.z);
                nc2 nc2VarB = bundle3 != null ? nc2.b(bundle3) : null;
                boolean z3 = bundle.getBoolean(pb4.A, false);
                long j4 = bundle.getLong(pb4.B, 0L);
                long j5 = bundle.getLong(pb4.C, -9223372036854775807L);
                int i2 = bundle.getInt(pb4.D, 0);
                int i3 = bundle.getInt(pb4.E, 0);
                long j6 = bundle.getLong(pb4.F, 0L);
                pb4 pb4Var = new pb4();
                pb4Var.b(pb4.r, tc2VarB, null, j, j2, j3, z, z2, nc2VarB, j4, j5, i2, i3, j6);
                pb4Var.k = z3;
                return pb4Var;
            case 2:
                Bundle bundle4 = (Bundle) obj;
                int i4 = bundle4.getInt(nb4.h, 0);
                long j7 = bundle4.getLong(nb4.i, -9223372036854775807L);
                long j8 = bundle4.getLong(nb4.j, 0L);
                boolean z4 = bundle4.getBoolean(nb4.k, false);
                Bundle bundle5 = bundle4.getBundle(nb4.l);
                d7 d7VarA = bundle5 != null ? d7.a(bundle5) : d7.g;
                nb4 nb4Var = new nb4();
                nb4Var.g(null, null, i4, j7, j8, d7VarA, z4);
                return nb4Var;
            case 3:
                Bundle bundle6 = (Bundle) obj;
                mc1 mc1Var = mc1.L;
                lc1 lc1Var = new lc1();
                if (bundle6 != null) {
                    ClassLoader classLoader = xx.class.getClassLoader();
                    int i5 = lw4.a;
                    bundle6.setClassLoader(classLoader);
                }
                String string = bundle6.getString(mc1.M);
                String str = mc1Var.a;
                if (string == null) {
                    string = str;
                }
                lc1Var.a = string;
                String string2 = bundle6.getString(mc1.N);
                String str2 = mc1Var.b;
                if (string2 == null) {
                    string2 = str2;
                }
                lc1Var.b = string2;
                ArrayList parcelableArrayList = bundle6.getParcelableArrayList(mc1.s0);
                lc1Var.c = st1.m(parcelableArrayList == null ? dj3.V : xx.b(new y61(4), parcelableArrayList));
                String string3 = bundle6.getString(mc1.O);
                String str3 = mc1Var.d;
                if (string3 == null) {
                    string3 = str3;
                }
                lc1Var.d = string3;
                lc1Var.e = bundle6.getInt(mc1.P, mc1Var.e);
                lc1Var.f = bundle6.getInt(mc1.Q, mc1Var.f);
                lc1Var.g = bundle6.getInt(mc1.R, mc1Var.g);
                lc1Var.h = bundle6.getInt(mc1.S, mc1Var.h);
                String string4 = bundle6.getString(mc1.T);
                String str4 = mc1Var.j;
                if (string4 == null) {
                    string4 = str4;
                }
                lc1Var.i = string4;
                zk2 zk2Var = (zk2) bundle6.getParcelable(mc1.U);
                zk2 zk2Var2 = mc1Var.k;
                if (zk2Var == null) {
                    zk2Var = zk2Var2;
                }
                lc1Var.j = zk2Var;
                String string5 = bundle6.getString(mc1.V);
                String str5 = mc1Var.l;
                if (string5 == null) {
                    string5 = str5;
                }
                lc1Var.k = nl2.n(string5);
                String string6 = bundle6.getString(mc1.W);
                String str6 = mc1Var.m;
                if (string6 == null) {
                    string6 = str6;
                }
                lc1Var.l = nl2.n(string6);
                lc1Var.m = bundle6.getInt(mc1.X, mc1Var.n);
                ArrayList arrayList = new ArrayList();
                while (true) {
                    byte[] byteArray = bundle6.getByteArray(mc1.Y + "_" + Integer.toString(i, 36));
                    if (byteArray == null) {
                        lc1Var.o = arrayList;
                        lc1Var.p = (ly0) bundle6.getParcelable(mc1.Z);
                        lc1Var.q = bundle6.getLong(mc1.a0, mc1Var.r);
                        lc1Var.r = bundle6.getInt(mc1.b0, mc1Var.s);
                        lc1Var.s = bundle6.getInt(mc1.c0, mc1Var.t);
                        lc1Var.t = bundle6.getFloat(mc1.d0, mc1Var.u);
                        lc1Var.u = bundle6.getInt(mc1.e0, mc1Var.v);
                        lc1Var.v = bundle6.getFloat(mc1.f0, mc1Var.w);
                        lc1Var.w = bundle6.getByteArray(mc1.g0);
                        lc1Var.x = bundle6.getInt(mc1.h0, mc1Var.y);
                        Bundle bundle7 = bundle6.getBundle(mc1.i0);
                        if (bundle7 != null) {
                            lc1Var.y = new rc0(bundle7.getInt(rc0.i, -1), bundle7.getInt(rc0.j, -1), bundle7.getInt(rc0.k, -1), bundle7.getInt(rc0.m, -1), bundle7.getInt(rc0.n, -1), bundle7.getByteArray(rc0.l));
                        }
                        lc1Var.z = bundle6.getInt(mc1.j0, mc1Var.A);
                        lc1Var.A = bundle6.getInt(mc1.k0, mc1Var.B);
                        lc1Var.B = bundle6.getInt(mc1.l0, mc1Var.C);
                        lc1Var.C = bundle6.getInt(mc1.m0, mc1Var.D);
                        lc1Var.D = bundle6.getInt(mc1.n0, mc1Var.E);
                        lc1Var.E = bundle6.getInt(mc1.o0, mc1Var.F);
                        lc1Var.G = bundle6.getInt(mc1.q0, mc1Var.H);
                        lc1Var.H = bundle6.getInt(mc1.r0, mc1Var.I);
                        lc1Var.I = bundle6.getInt(mc1.p0, mc1Var.J);
                        return new mc1(lc1Var);
                    }
                    arrayList.add(byteArray);
                    i++;
                }
                break;
            case 4:
                return Integer.valueOf(((aj4) obj).c);
            case 5:
                Bundle bundle8 = (Bundle) obj;
                Bundle bundle9 = bundle8.getBundle(fj4.c);
                bundle9.getClass();
                ArrayList parcelableArrayList2 = bundle9.getParcelableArrayList(aj4.f);
                if (parcelableArrayList2 == null) {
                    qt1 qt1Var = st1.S;
                    dj3VarB = dj3.V;
                } else {
                    dj3VarB = xx.b(new ca4(3), parcelableArrayList2);
                }
                aj4 aj4Var = new aj4(bundle9.getString(aj4.g, ""), (mc1[]) dj3VarB.toArray(new mc1[0]));
                int[] intArray = bundle8.getIntArray(fj4.d);
                intArray.getClass();
                return new fj4(aj4Var, ex2.a(intArray));
            default:
                lj4 lj4Var = (lj4) obj;
                lj4Var.getClass();
                Bundle bundle10 = new Bundle();
                bundle10.putBundle(lj4.f, lj4Var.b.c());
                bundle10.putIntArray(lj4.g, lj4Var.d);
                bundle10.putBooleanArray(lj4.h, lj4Var.e);
                bundle10.putBoolean(lj4.i, lj4Var.c);
                return bundle10;
        }
    }

    @Override // defpackage.x71
    public u71[] c() {
        int i = 0;
        switch (this.R) {
            case 13:
                xb4 xb4Var = new xb4(0L);
                qt1 qt1Var = st1.S;
                return new u71[]{new al4(1, 1, o34.B, xb4Var, new jf4(i, dj3.V, 4))};
            default:
                return new u71[]{new g35()};
        }
    }
}
