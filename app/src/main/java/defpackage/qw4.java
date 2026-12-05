package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.ads.interactivemedia.v3.impl.data.zzck;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qw4 {
    public static final ht a = new ht();

    public static boolean a(ii0 ii0Var) {
        int[] iArr = ii0Var.p0;
        int i = iArr[0];
        int i2 = iArr[1];
        ii0 ii0Var2 = ii0Var.T;
        ji0 ji0Var = ii0Var2 != null ? (ji0) ii0Var2 : null;
        if (ji0Var != null) {
            int i3 = ji0Var.p0[0];
        }
        if (ji0Var != null) {
            int i4 = ji0Var.p0[1];
        }
        boolean z = i == 1 || ii0Var.A() || i == 2 || (i == 3 && ii0Var.r == 0 && ii0Var.W == 0.0f && ii0Var.t(0)) || (i == 3 && ii0Var.r == 1 && ii0Var.u(0, ii0Var.q()));
        boolean z2 = i2 == 1 || ii0Var.B() || i2 == 2 || (i2 == 3 && ii0Var.s == 0 && ii0Var.W == 0.0f && ii0Var.t(1)) || (i2 == 3 && ii0Var.s == 1 && ii0Var.u(1, ii0Var.k()));
        return (ii0Var.W > 0.0f && (z || z2)) || (z && z2);
    }

    public static final void b(kk0 kk0Var) {
        dx1 dx1Var = (dx1) kk0Var.K(df6.Y);
        if (dx1Var != null && !dx1Var.a()) {
            throw dx1Var.n();
        }
    }

    public static void c(int i, ii0 ii0Var, yc3 yc3Var, boolean z) {
        oh0 oh0Var;
        oh0 oh0Var2;
        boolean z2;
        oh0 oh0Var3;
        oh0 oh0Var4;
        if (ii0Var.m) {
            return;
        }
        if (!(ii0Var instanceof ji0) && ii0Var.z() && a(ii0Var)) {
            ji0.V(ii0Var, yc3Var, new ht());
        }
        oh0 oh0VarI = ii0Var.i(2);
        oh0 oh0VarI2 = ii0Var.i(4);
        int iD = oh0VarI.d();
        int iD2 = oh0VarI2.d();
        HashSet<oh0> hashSet = oh0VarI.a;
        if (hashSet != null && oh0VarI.c) {
            for (oh0 oh0Var5 : hashSet) {
                ii0 ii0Var2 = oh0Var5.d;
                int i2 = i + 1;
                boolean zA = a(ii0Var2);
                oh0 oh0Var6 = ii0Var2.I;
                oh0 oh0Var7 = ii0Var2.K;
                if (ii0Var2.z() && zA) {
                    z2 = true;
                    ji0.V(ii0Var2, yc3Var, new ht());
                } else {
                    z2 = true;
                }
                boolean z3 = ((oh0Var5 == oh0Var6 && (oh0Var4 = oh0Var7.f) != null && oh0Var4.c) || (oh0Var5 == oh0Var7 && (oh0Var3 = oh0Var6.f) != null && oh0Var3.c)) ? z2 : false;
                int i3 = ii0Var2.p0[0];
                if (i3 != 3 || zA) {
                    if (!ii0Var2.z()) {
                        if (oh0Var5 == oh0Var6 && oh0Var7.f == null) {
                            int iE = oh0Var6.e() + iD;
                            ii0Var2.J(iE, ii0Var2.q() + iE);
                            c(i2, ii0Var2, yc3Var, z);
                        } else if (oh0Var5 == oh0Var7 && oh0Var6.f == null) {
                            int iE2 = iD - oh0Var7.e();
                            ii0Var2.J(iE2 - ii0Var2.q(), iE2);
                            c(i2, ii0Var2, yc3Var, z);
                        } else if (z3 && !ii0Var2.x()) {
                            i(i2, ii0Var2, yc3Var, z);
                        }
                    }
                } else if (i3 == 3 && ii0Var2.v >= 0 && ii0Var2.u >= 0 && (ii0Var2.g0 == 8 || (ii0Var2.r == 0 && ii0Var2.W == 0.0f))) {
                    if (!ii0Var2.x() && !ii0Var2.F && z3 && !ii0Var2.x()) {
                        j(i2, ii0Var, yc3Var, ii0Var2, z);
                    }
                }
            }
        }
        if (ii0Var instanceof fj1) {
            return;
        }
        HashSet<oh0> hashSet2 = oh0VarI2.a;
        if (hashSet2 != null && oh0VarI2.c) {
            for (oh0 oh0Var8 : hashSet2) {
                ii0 ii0Var3 = oh0Var8.d;
                int i4 = i + 1;
                boolean zA2 = a(ii0Var3);
                oh0 oh0Var9 = ii0Var3.I;
                oh0 oh0Var10 = ii0Var3.K;
                if (ii0Var3.z() && zA2) {
                    ji0.V(ii0Var3, yc3Var, new ht());
                }
                boolean z4 = (oh0Var8 == oh0Var9 && (oh0Var2 = oh0Var10.f) != null && oh0Var2.c) || (oh0Var8 == oh0Var10 && (oh0Var = oh0Var9.f) != null && oh0Var.c);
                int i5 = ii0Var3.p0[0];
                if (i5 != 3 || zA2) {
                    if (!ii0Var3.z()) {
                        if (oh0Var8 == oh0Var9 && oh0Var10.f == null) {
                            int iE3 = oh0Var9.e() + iD2;
                            ii0Var3.J(iE3, ii0Var3.q() + iE3);
                            c(i4, ii0Var3, yc3Var, z);
                        } else if (oh0Var8 == oh0Var10 && oh0Var9.f == null) {
                            int iE4 = iD2 - oh0Var10.e();
                            ii0Var3.J(iE4 - ii0Var3.q(), iE4);
                            c(i4, ii0Var3, yc3Var, z);
                        } else if (z4 && !ii0Var3.x()) {
                            i(i4, ii0Var3, yc3Var, z);
                        }
                    }
                } else if (i5 == 3 && ii0Var3.v >= 0 && ii0Var3.u >= 0) {
                    if (ii0Var3.g0 == 8 || (ii0Var3.r == 0 && ii0Var3.W == 0.0f)) {
                        if (!ii0Var3.x() && !ii0Var3.F && z4 && !ii0Var3.x()) {
                            j(i4, ii0Var, yc3Var, ii0Var3, z);
                        }
                    }
                }
            }
        }
        ii0Var.m = true;
    }

    public static ow0 d(dx1 dx1Var, ix1 ix1Var, int i) {
        boolean z = (i & 1) == 0;
        boolean z2 = (i & 2) != 0;
        if (dx1Var instanceof nx1) {
            return ((nx1) dx1Var).P(z, z2, ix1Var);
        }
        return dx1Var.v(z, z2, new n(1, ix1Var, sv1.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 10));
    }

    public static void e(boolean z) {
        if (!z) {
            throw new rw4("Must be true");
        }
    }

    public static void f(String str) {
        if (str == null || str.length() == 0) {
            throw new rw4("String must not be empty");
        }
    }

    public static void g(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new rw4(str2);
        }
    }

    public static void h(Object obj) {
        if (obj == null) {
            throw new rw4("Object must not be null");
        }
    }

    public static void i(int i, ii0 ii0Var, yc3 yc3Var, boolean z) {
        float f = ii0Var.d0;
        oh0 oh0Var = ii0Var.I;
        int iD = oh0Var.f.d();
        oh0 oh0Var2 = ii0Var.K;
        int iD2 = oh0Var2.f.d();
        int iE = oh0Var.e() + iD;
        int iE2 = iD2 - oh0Var2.e();
        if (iD == iD2) {
            f = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iQ = ii0Var.q();
        int i2 = (iD2 - iD) - iQ;
        if (iD > iD2) {
            i2 = (iD - iD2) - iQ;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + iD;
        int i4 = i3 + iQ;
        if (iD > iD2) {
            i4 = i3 - iQ;
        }
        ii0Var.J(i3, i4);
        c(i + 1, ii0Var, yc3Var, z);
    }

    public static void j(int i, ii0 ii0Var, yc3 yc3Var, ii0 ii0Var2, boolean z) {
        float f = ii0Var2.d0;
        oh0 oh0Var = ii0Var2.I;
        int iE = oh0Var.e() + oh0Var.f.d();
        oh0 oh0Var2 = ii0Var2.K;
        int iD = oh0Var2.f.d() - oh0Var2.e();
        if (iD >= iE) {
            int iQ = ii0Var2.q();
            if (ii0Var2.g0 != 8) {
                int i2 = ii0Var2.r;
                if (i2 == 2) {
                    iQ = (int) (ii0Var2.d0 * 0.5f * (ii0Var instanceof ji0 ? ii0Var.q() : ii0Var.T.q()));
                } else if (i2 == 0) {
                    iQ = iD - iE;
                }
                iQ = Math.max(ii0Var2.u, iQ);
                int i3 = ii0Var2.v;
                if (i3 > 0) {
                    iQ = Math.min(i3, iQ);
                }
            }
            int i4 = iE + ((int) ((f * ((iD - iE) - iQ)) + 0.5f));
            ii0Var2.J(i4, iQ + i4);
            c(i + 1, ii0Var2, yc3Var, z);
        }
    }

    public static void k(int i, ii0 ii0Var, yc3 yc3Var) {
        float f = ii0Var.e0;
        oh0 oh0Var = ii0Var.J;
        int iD = oh0Var.f.d();
        oh0 oh0Var2 = ii0Var.L;
        int iD2 = oh0Var2.f.d();
        int iE = oh0Var.e() + iD;
        int iE2 = iD2 - oh0Var2.e();
        if (iD == iD2) {
            f = 0.5f;
        } else {
            iD = iE;
            iD2 = iE2;
        }
        int iK = ii0Var.k();
        int i2 = (iD2 - iD) - iK;
        if (iD > iD2) {
            i2 = (iD - iD2) - iK;
        }
        int i3 = (int) (i2 > 0 ? (f * i2) + 0.5f : f * i2);
        int i4 = iD + i3;
        int i5 = i4 + iK;
        if (iD > iD2) {
            i4 = iD - i3;
            i5 = i4 - iK;
        }
        ii0Var.K(i4, i5);
        m(i + 1, ii0Var, yc3Var);
    }

    public static void l(int i, ii0 ii0Var, yc3 yc3Var, ii0 ii0Var2) {
        float f = ii0Var2.e0;
        oh0 oh0Var = ii0Var2.J;
        int iE = oh0Var.e() + oh0Var.f.d();
        oh0 oh0Var2 = ii0Var2.L;
        int iD = oh0Var2.f.d() - oh0Var2.e();
        if (iD >= iE) {
            int iK = ii0Var2.k();
            if (ii0Var2.g0 != 8) {
                int i2 = ii0Var2.s;
                if (i2 == 2) {
                    iK = (int) (f * 0.5f * (ii0Var instanceof ji0 ? ii0Var.k() : ii0Var.T.k()));
                } else if (i2 == 0) {
                    iK = iD - iE;
                }
                iK = Math.max(ii0Var2.x, iK);
                int i3 = ii0Var2.y;
                if (i3 > 0) {
                    iK = Math.min(i3, iK);
                }
            }
            int i4 = iE + ((int) ((f * ((iD - iE) - iK)) + 0.5f));
            ii0Var2.K(i4, iK + i4);
            m(i + 1, ii0Var2, yc3Var);
        }
    }

    public static void m(int i, ii0 ii0Var, yc3 yc3Var) {
        boolean z;
        oh0 oh0Var;
        oh0 oh0Var2;
        oh0 oh0Var3;
        oh0 oh0Var4;
        if (ii0Var.n) {
            return;
        }
        if (!(ii0Var instanceof ji0) && ii0Var.z() && a(ii0Var)) {
            ji0.V(ii0Var, yc3Var, new ht());
        }
        oh0 oh0VarI = ii0Var.i(3);
        oh0 oh0VarI2 = ii0Var.i(5);
        int iD = oh0VarI.d();
        int iD2 = oh0VarI2.d();
        HashSet<oh0> hashSet = oh0VarI.a;
        if (hashSet != null && oh0VarI.c) {
            for (oh0 oh0Var5 : hashSet) {
                ii0 ii0Var2 = oh0Var5.d;
                int i2 = i + 1;
                boolean zA = a(ii0Var2);
                oh0 oh0Var6 = ii0Var2.J;
                oh0 oh0Var7 = ii0Var2.L;
                if (ii0Var2.z() && zA) {
                    ji0.V(ii0Var2, yc3Var, new ht());
                }
                boolean z2 = (oh0Var5 == oh0Var6 && (oh0Var4 = oh0Var7.f) != null && oh0Var4.c) || (oh0Var5 == oh0Var7 && (oh0Var3 = oh0Var6.f) != null && oh0Var3.c);
                int i3 = ii0Var2.p0[1];
                if (i3 != 3 || zA) {
                    if (!ii0Var2.z()) {
                        if (oh0Var5 == oh0Var6 && oh0Var7.f == null) {
                            int iE = oh0Var6.e() + iD;
                            ii0Var2.K(iE, ii0Var2.k() + iE);
                            m(i2, ii0Var2, yc3Var);
                        } else if (oh0Var5 == oh0Var7 && oh0Var6.f == null) {
                            int iE2 = iD - oh0Var7.e();
                            ii0Var2.K(iE2 - ii0Var2.k(), iE2);
                            m(i2, ii0Var2, yc3Var);
                        } else if (z2 && !ii0Var2.y()) {
                            k(i2, ii0Var2, yc3Var);
                        }
                    }
                } else if (i3 == 3 && ii0Var2.y >= 0 && ii0Var2.x >= 0 && (ii0Var2.g0 == 8 || (ii0Var2.s == 0 && ii0Var2.W == 0.0f))) {
                    if (!ii0Var2.y() && !ii0Var2.F && z2 && !ii0Var2.y()) {
                        l(i2, ii0Var, yc3Var, ii0Var2);
                    }
                }
            }
        }
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (ii0Var instanceof fj1) {
            return;
        }
        HashSet<oh0> hashSet2 = oh0VarI2.a;
        if (hashSet2 != null && oh0VarI2.c) {
            for (oh0 oh0Var8 : hashSet2) {
                ii0 ii0Var3 = oh0Var8.d;
                int i4 = i + 1;
                boolean zA2 = a(ii0Var3);
                oh0 oh0Var9 = ii0Var3.J;
                oh0 oh0Var10 = ii0Var3.L;
                if (ii0Var3.z() && zA2) {
                    ji0.V(ii0Var3, yc3Var, new ht());
                }
                boolean z4 = (oh0Var8 == oh0Var9 && (oh0Var2 = oh0Var10.f) != null && oh0Var2.c) || (oh0Var8 == oh0Var10 && (oh0Var = oh0Var9.f) != null && oh0Var.c);
                int i5 = ii0Var3.p0[1];
                if (i5 != 3 || zA2) {
                    if (!ii0Var3.z()) {
                        if (oh0Var8 == oh0Var9 && oh0Var10.f == null) {
                            int iE3 = oh0Var9.e() + iD2;
                            ii0Var3.K(iE3, ii0Var3.k() + iE3);
                            m(i4, ii0Var3, yc3Var);
                        } else if (oh0Var8 == oh0Var10 && oh0Var9.f == null) {
                            int iE4 = iD2 - oh0Var10.e();
                            ii0Var3.K(iE4 - ii0Var3.k(), iE4);
                            m(i4, ii0Var3, yc3Var);
                        } else if (z4 && !ii0Var3.y()) {
                            k(i4, ii0Var3, yc3Var);
                        }
                    }
                } else if (i5 == 3 && ii0Var3.y >= 0 && ii0Var3.x >= 0 && (ii0Var3.g0 == 8 || (ii0Var3.s == 0 && ii0Var3.W == 0.0f))) {
                    if (!ii0Var3.y() && !ii0Var3.F && z4 && !ii0Var3.y()) {
                        l(i4, ii0Var, yc3Var, ii0Var3);
                    }
                }
            }
        }
        oh0 oh0VarI3 = ii0Var.i(6);
        if (oh0VarI3.a != null && oh0VarI3.c) {
            int iD3 = oh0VarI3.d();
            for (oh0 oh0Var11 : oh0VarI3.a) {
                ii0 ii0Var4 = oh0Var11.d;
                int i6 = i + 1;
                boolean zA3 = a(ii0Var4);
                oh0 oh0Var12 = ii0Var4.M;
                if (ii0Var4.z() && zA3) {
                    ji0.V(ii0Var4, yc3Var, new ht());
                }
                if (ii0Var4.p0[z3 ? 1 : 0] != 3 || zA3) {
                    if (!ii0Var4.z()) {
                        if (oh0Var11 == oh0Var12) {
                            int iE5 = oh0Var11.e() + iD3;
                            if (ii0Var4.E) {
                                int i7 = iE5 - ii0Var4.a0;
                                int i8 = ii0Var4.V + i7;
                                ii0Var4.Z = i7;
                                ii0Var4.J.l(i7);
                                ii0Var4.L.l(i8);
                                oh0Var12.l(iE5);
                                z = z3 ? 1 : 0;
                                ii0Var4.l = z;
                            } else {
                                z = z3 ? 1 : 0;
                            }
                            m(i6, ii0Var4, yc3Var);
                        }
                        z3 = z;
                    }
                }
                z = z3 ? 1 : 0;
                z3 = z;
            }
        }
        ii0Var.n = z3;
    }

    public static int n(Context context) {
        if (context.getPackageManager().hasSystemFeature("com.google.android.feature.AMATI_EXPERIENCE")) {
            return 2;
        }
        if (context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv")) {
            return 5;
        }
        if (context.getPackageManager().hasSystemFeature("com.google.android.tv.custom_launcher") && s(context, "com.google.android.tvrecommendations")) {
            return 3;
        }
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") && s(context, "com.google.android.tvlauncher")) {
            return 1;
        }
        return (context.getPackageManager().hasSystemFeature("android.software.leanback") && s(context, "com.google.android.leanbacklauncher")) ? 4 : 6;
    }

    public static ha5 o(Context context) {
        String strR;
        String strR2;
        if6 if6VarL = kg6.l();
        String packageName = context.getApplicationContext().getPackageName();
        if6VarL.c();
        kg6.m((kg6) if6VarL.S, packageName);
        String strR3 = r(context, context.getApplicationContext().getPackageName());
        if (!strR3.isEmpty()) {
            if6VarL.c();
            kg6.n((kg6) if6VarL.S, strR3);
        }
        bx5 bx5VarL = iz5.l();
        String strQ = q();
        bx5VarL.c();
        iz5.m((iz5) bx5VarL.S, strQ);
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("com.google.android.tv.operator_tier");
        bx5VarL.c();
        iz5.n((iz5) bx5VarL.S, zHasSystemFeature);
        iz5 iz5Var = (iz5) bx5VarL.a();
        rb6 rb6VarL = xd6.l();
        rb6VarL.c();
        xd6.m((xd6) rb6VarL.S);
        xd6 xd6Var = (xd6) rb6VarL.a();
        int iN = n(context);
        t56 t56VarL = q76.l();
        int iB = t00.B(iN);
        if (iB != 0) {
            strR = "";
            if (iB == 1) {
                t56VarL.e(3);
                strR = r(context, "com.google.android.apps.tv.launcherx");
                strR2 = "";
            } else if (iB != 2) {
                if (iB == 3) {
                    t56VarL.e(5);
                } else if (iB == 4) {
                    t56VarL.e(6);
                } else if (iB == 5) {
                    t56VarL.e(1);
                }
                strR2 = "";
            } else {
                t56VarL.e(4);
                strR2 = r(context, "com.google.android.tvrecommendations");
            }
        } else {
            t56VarL.e(2);
            strR = r(context, "com.google.android.tvlauncher");
            strR2 = r(context, "com.google.android.tvrecommendations");
        }
        if (!strR.isEmpty()) {
            t56VarL.c();
            q76.m((q76) t56VarL.S, strR);
        }
        if (!strR2.isEmpty()) {
            t56VarL.c();
            q76.n((q76) t56VarL.S, strR2);
        }
        ha5 ha5VarL = xa5.l();
        ha5VarL.c();
        xa5.p((xa5) ha5VarL.S, (kg6) if6VarL.a());
        ha5VarL.c();
        xa5.q((xa5) ha5VarL.S, iz5Var);
        ha5VarL.c();
        xa5.r((xa5) ha5VarL.S, xd6Var);
        ha5VarL.c();
        xa5.m((xa5) ha5VarL.S, (q76) t56VarL.a());
        return ha5VarL;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1 A[Catch: uf5 -> 0x0162, TryCatch #1 {uf5 -> 0x0162, blocks: (B:36:0x00ac, B:50:0x00d7, B:52:0x00e8, B:61:0x011e, B:62:0x0133, B:64:0x0139, B:53:0x00ed, B:60:0x0117, B:70:0x0161, B:47:0x00cc, B:48:0x00d1, B:49:0x00d4, B:54:0x00fc, B:56:0x0102), top: B:77:0x00ac, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4 A[Catch: uf5 -> 0x0162, TryCatch #1 {uf5 -> 0x0162, blocks: (B:36:0x00ac, B:50:0x00d7, B:52:0x00e8, B:61:0x011e, B:62:0x0133, B:64:0x0139, B:53:0x00ed, B:60:0x0117, B:70:0x0161, B:47:0x00cc, B:48:0x00d1, B:49:0x00d4, B:54:0x00fc, B:56:0x0102), top: B:77:0x00ac, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e8 A[Catch: uf5 -> 0x0162, TryCatch #1 {uf5 -> 0x0162, blocks: (B:36:0x00ac, B:50:0x00d7, B:52:0x00e8, B:61:0x011e, B:62:0x0133, B:64:0x0139, B:53:0x00ed, B:60:0x0117, B:70:0x0161, B:47:0x00cc, B:48:0x00d1, B:49:0x00d4, B:54:0x00fc, B:56:0x0102), top: B:77:0x00ac, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ed A[Catch: uf5 -> 0x0162, TRY_LEAVE, TryCatch #1 {uf5 -> 0x0162, blocks: (B:36:0x00ac, B:50:0x00d7, B:52:0x00e8, B:61:0x011e, B:62:0x0133, B:64:0x0139, B:53:0x00ed, B:60:0x0117, B:70:0x0161, B:47:0x00cc, B:48:0x00d1, B:49:0x00d4, B:54:0x00fc, B:56:0x0102), top: B:77:0x00ac, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0102 A[Catch: all -> 0x0114, TRY_LEAVE, TryCatch #0 {all -> 0x0114, blocks: (B:54:0x00fc, B:56:0x0102), top: B:75:0x00fc, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0139 A[Catch: uf5 -> 0x0162, LOOP:0: B:62:0x0133->B:64:0x0139, LOOP_END, TRY_LEAVE, TryCatch #1 {uf5 -> 0x0162, blocks: (B:36:0x00ac, B:50:0x00d7, B:52:0x00e8, B:61:0x011e, B:62:0x0133, B:64:0x0139, B:53:0x00ed, B:60:0x0117, B:70:0x0161, B:47:0x00cc, B:48:0x00d1, B:49:0x00d4, B:54:0x00fc, B:56:0x0102), top: B:77:0x00ac, inners: #0 }] */
    public static ci5 p(Context context) {
        String str;
        ne1 ne1Var;
        Uri uri;
        int iB;
        ci5 ci5VarI;
        Uri uri2;
        PackageManager packageManager;
        String authority;
        Cursor cursorQuery;
        HashSet hashSet = new HashSet();
        ne1 ne1Var2 = new ne1(18, (byte) 0);
        String strQ = q();
        if (strQ.isEmpty()) {
            hashSet.add(oj6.SIGNAL_COLLECTION_ERROR_BUILD_FINGERPRINT_PREFIX);
        } else {
            ne1Var2.G("atv_bfp", strQ);
        }
        int iN = n(context);
        switch (iN) {
            case 1:
                str = "watson";
                break;
            case 2:
                str = "launcher_x";
                break;
            case 3:
                str = "custom";
                break;
            case 4:
                str = "leanback";
                break;
            case 5:
                str = "fire_tv";
                break;
            case 6:
                str = zzck.UNKNOWN_CONTENT_TYPE;
                break;
            default:
                throw null;
        }
        ne1Var2.G("atv_lt", str);
        if (context.getPackageManager().hasSystemFeature("com.google.android.tv.operator_tier")) {
            ne1Var2.G("atv_ot", "1");
        }
        ne1Var2.G("atv_asv", "1.0.0");
        int iB2 = t00.B(iN);
        oj6 oj6Var = oj6.SIGNAL_COLLECTION_ERROR_NAME_NOT_FOUND;
        try {
            if (iB2 != 0) {
                if (iB2 == 1) {
                    String strR = r(context, "com.google.android.apps.tv.launcherx");
                    if (strR.isEmpty()) {
                        hashSet.add(oj6Var);
                    } else {
                        ne1Var2.G("atv_lxvc", strR);
                    }
                } else if (iB2 == 2) {
                }
                ne1Var = new ne1(18, (byte) 0);
                uri = Uri.EMPTY;
                iB = t00.B(n(context));
                if (iB == 0) {
                    uri = bl5.b;
                    uri2 = uri;
                    packageManager = context.getPackageManager();
                    authority = uri2.getAuthority();
                    yh5.e(authority);
                    if (packageManager.resolveContentProvider(authority, 0) == null) {
                        ci5VarI = ne1Var.I();
                    } else {
                        cursorQuery = context.getContentResolver().query(uri2, null, null, null, null);
                        yh5.e(cursorQuery);
                        while (cursorQuery.moveToNext()) {
                            try {
                                String string = cursorQuery.getString(0);
                                yh5.e(string);
                                String string2 = cursorQuery.getString(1);
                                yh5.e(string2);
                                ne1Var.G(string, string2);
                            } catch (Throwable th) {
                                try {
                                    cursorQuery.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                        throw th;
                                    } catch (Exception unused) {
                                        throw th;
                                    }
                                }
                            }
                        }
                        cursorQuery.close();
                        ci5VarI = ne1Var.I();
                    }
                } else {
                    if (iB != 1) {
                        uri = bl5.a;
                    } else if (iB == 2) {
                        uri = bl5.b;
                    } else if (iB != 3 || iB == 4 || iB == 5) {
                        ci5VarI = ne1Var.I();
                    }
                    uri2 = uri;
                    packageManager = context.getPackageManager();
                    authority = uri2.getAuthority();
                    yh5.e(authority);
                    if (packageManager.resolveContentProvider(authority, 0) == null) {
                        ci5VarI = ne1Var.I();
                    } else {
                        cursorQuery = context.getContentResolver().query(uri2, null, null, null, null);
                        yh5.e(cursorQuery);
                        while (cursorQuery.moveToNext()) {
                            String string3 = cursorQuery.getString(0);
                            yh5.e(string3);
                            String string4 = cursorQuery.getString(1);
                            yh5.e(string4);
                            ne1Var.G(string3, string4);
                        }
                        cursorQuery.close();
                        ci5VarI = ne1Var.I();
                    }
                }
                fh5 fh5VarB = ci5VarI.b();
                ne1Var2.J(((sh5) fh5VarB).V + ne1Var2.S);
                for (Map.Entry entry : (sh5) fh5VarB) {
                    ne1Var2.G(entry.getKey(), entry.getValue());
                }
                ci5 ci5VarI2 = ne1Var2.I();
                sp5 sp5VarQ = sp5.q(context);
                mk6 mk6VarL = da5.l();
                mk6VarL.c();
                da5.n((da5) mk6VarL.S, hashSet);
                da5 da5Var = (da5) mk6VarL.a();
                ha5 ha5VarO = o((Context) sp5VarQ.S);
                ha5VarO.c();
                xa5.n((xa5) ha5VarO.S, da5Var);
                sp5VarQ.s((xa5) ha5VarO.a());
                return ci5VarI2;
            }
            String strR2 = r(context, "com.google.android.tvlauncher");
            if (strR2.isEmpty()) {
                hashSet.add(oj6Var);
            } else {
                ne1Var2.G("atv_tlvc", strR2);
            }
            ne1Var = new ne1(18, (byte) 0);
            uri = Uri.EMPTY;
            iB = t00.B(n(context));
            if (iB == 0) {
                uri = bl5.b;
                uri2 = uri;
                packageManager = context.getPackageManager();
                authority = uri2.getAuthority();
                yh5.e(authority);
                if (packageManager.resolveContentProvider(authority, 0) == null) {
                    ci5VarI = ne1Var.I();
                } else {
                    cursorQuery = context.getContentResolver().query(uri2, null, null, null, null);
                    yh5.e(cursorQuery);
                    while (cursorQuery.moveToNext()) {
                        String string5 = cursorQuery.getString(0);
                        yh5.e(string5);
                        String string6 = cursorQuery.getString(1);
                        yh5.e(string6);
                        ne1Var.G(string5, string6);
                    }
                    cursorQuery.close();
                    ci5VarI = ne1Var.I();
                }
            } else {
                if (iB != 1) {
                    uri = bl5.a;
                } else if (iB == 2) {
                    if (iB != 3) {
                    }
                    ci5VarI = ne1Var.I();
                } else {
                    uri = bl5.b;
                }
                uri2 = uri;
                packageManager = context.getPackageManager();
                authority = uri2.getAuthority();
                yh5.e(authority);
                if (packageManager.resolveContentProvider(authority, 0) == null) {
                    ci5VarI = ne1Var.I();
                } else {
                    cursorQuery = context.getContentResolver().query(uri2, null, null, null, null);
                    yh5.e(cursorQuery);
                    while (cursorQuery.moveToNext()) {
                        String string7 = cursorQuery.getString(0);
                        yh5.e(string7);
                        String string8 = cursorQuery.getString(1);
                        yh5.e(string8);
                        ne1Var.G(string7, string8);
                    }
                    cursorQuery.close();
                    ci5VarI = ne1Var.I();
                }
            }
            fh5 fh5VarB2 = ci5VarI.b();
            ne1Var2.J(((sh5) fh5VarB2).V + ne1Var2.S);
            while (r0.hasNext()) {
                ne1Var2.G(entry.getKey(), entry.getValue());
            }
        } catch (uf5 unused2) {
            hashSet.add(oj6.SIGNAL_COLLECTION_ERROR_NULL_CONTENT_PROVIDER_DATA);
        }
        String strR3 = r(context, "com.google.android.tvrecommendations");
        if (strR3.isEmpty()) {
            hashSet.add(oj6Var);
        } else {
            ne1Var2.G("atv_csvc", strR3);
        }
        ci5 ci5VarI3 = ne1Var2.I();
        sp5 sp5VarQ2 = sp5.q(context);
        mk6 mk6VarL2 = da5.l();
        mk6VarL2.c();
        da5.n((da5) mk6VarL2.S, hashSet);
        da5 da5Var2 = (da5) mk6VarL2.a();
        ha5 ha5VarO2 = o((Context) sp5VarQ2.S);
        ha5VarO2.c();
        xa5.n((xa5) ha5VarO2.S, da5Var2);
        sp5VarQ2.s((xa5) ha5VarO2.a());
        return ci5VarI3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0042  */
    public static String q() {
        String str;
        String str2 = Build.FINGERPRINT;
        if (TextUtils.isEmpty(str2)) {
            str = "";
        } else {
            str2.getClass();
            ye5 ye5Var = new ye5();
            ye5Var.S = 2;
            ye5Var.T = 0;
            ye5Var.U = Integer.MAX_VALUE;
            ArrayList arrayList = new ArrayList();
            while (ye5Var.hasNext()) {
                arrayList.add((String) ye5Var.next());
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            if (listUnmodifiableList.size() == 3) {
                str = (String) listUnmodifiableList.get(0);
            } else {
                str = "";
            }
        }
        return e65.d(str);
    }

    public static String r(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return Long.toString(Build.VERSION.SDK_INT >= 28 ? gw2.b(packageInfo) : packageInfo.versionCode);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return "";
    }

    public static boolean s(Context context, String str) {
        try {
            return (context.getPackageManager().getApplicationInfo(str, 0).flags & 1) != 0;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }
}
