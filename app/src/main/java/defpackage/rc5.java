package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class rc5 {
    public static final Class a;
    public static final zc5 b;
    public static final zc5 c;
    public static final zc5 d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = u(false);
        c = u(true);
        d = new zc5();
    }

    public static int A(List list) {
        return list.size() * 8;
    }

    public static int B(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof nb5)) {
            int iY = 0;
            while (i < size) {
                iY += ab5.y(((Integer) list.get(i)).intValue());
                i++;
            }
            return iY;
        }
        nb5 nb5Var = (nb5) list;
        int iY2 = 0;
        while (i < size) {
            nb5Var.f(i);
            iY2 += ab5.y(nb5Var.S[i]);
            i++;
        }
        return iY2;
    }

    public static int C(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK = 0;
        for (int i = 0; i < size; i++) {
            iK += ab5.k(((Long) list.get(i)).longValue());
        }
        return iK;
    }

    public static int D(int i, Object obj, qc5 qc5Var) {
        qa5 qa5Var = (qa5) obj;
        int iJ = ab5.j(i << 3);
        hb5 hb5Var = (hb5) qa5Var;
        int iZza = hb5Var.zzd;
        if (iZza == -1) {
            iZza = qc5Var.zza(qa5Var);
            hb5Var.zzd = iZza;
        }
        return u95.m(iZza, iZza, iJ);
    }

    public static int E(int i, List list, qc5 qc5Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA = ab5.A(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            qa5 qa5Var = (qa5) list.get(i2);
            hb5 hb5Var = (hb5) qa5Var;
            int iZza = hb5Var.zzd;
            if (iZza == -1) {
                iZza = qc5Var.zza(qa5Var);
                hb5Var.zzd = iZza;
            }
            iA = u95.m(iZza, iZza, iA);
        }
        return iA;
    }

    public static int F(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof nb5)) {
            int iJ = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iJ += ab5.j((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iJ;
        }
        nb5 nb5Var = (nb5) list;
        int iJ2 = 0;
        while (i < size) {
            nb5Var.f(i);
            int i2 = nb5Var.S[i];
            iJ2 += ab5.j((i2 >> 31) ^ (i2 + i2));
            i++;
        }
        return iJ2;
    }

    public static int G(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iK += ab5.k((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iK;
    }

    public static int H(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iA = ab5.A(i) * size;
        if (!(list instanceof wb5)) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof va5) {
                    int iF = ((va5) obj).f();
                    iA = u95.m(iF, iF, iA);
                } else {
                    iA = ab5.z((String) obj) + iA;
                }
                i2++;
            }
            return iA;
        }
        wb5 wb5Var = (wb5) list;
        while (i2 < size) {
            Object objZzf = wb5Var.zzf(i2);
            if (objZzf instanceof va5) {
                int iF2 = ((va5) objZzf).f();
                iA = u95.m(iF2, iF2, iA);
            } else {
                iA = ab5.z((String) objZzf) + iA;
            }
            i2++;
        }
        return iA;
    }

    public static int I(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof nb5)) {
            int iJ = 0;
            while (i < size) {
                iJ += ab5.j(((Integer) list.get(i)).intValue());
                i++;
            }
            return iJ;
        }
        nb5 nb5Var = (nb5) list;
        int iJ2 = 0;
        while (i < size) {
            nb5Var.f(i);
            iJ2 += ab5.j(nb5Var.S[i]);
            i++;
        }
        return iJ2;
    }

    public static int J(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK = 0;
        for (int i = 0; i < size; i++) {
            iK += ab5.k(((Long) list.get(i)).longValue());
        }
        return iK;
    }

    public static Object a(int i, List list, ob5 ob5Var, Object obj, zc5 zc5Var) {
        if (ob5Var == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!ob5Var.zza(iIntValue)) {
                    obj = b(i, iIntValue, obj, zc5Var);
                    it.remove();
                }
            }
            return obj;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int iIntValue2 = num.intValue();
            if (ob5Var.zza(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj = b(i, iIntValue2, obj, zc5Var);
            }
        }
        if (i2 == size) {
            return obj;
        }
        list.subList(i2, size).clear();
        return obj;
    }

    public static Object b(int i, int i2, Object obj, zc5 zc5Var) {
        if (obj == null) {
            zc5Var.getClass();
            obj = yc5.b();
        }
        zc5Var.getClass();
        ((yc5) obj).c(i << 3, Long.valueOf(i2));
        return obj;
    }

    public static void c(zc5 zc5Var, Object obj, Object obj2) {
        zc5Var.getClass();
        hb5 hb5Var = (hb5) obj;
        yc5 yc5Var = hb5Var.zzc;
        yc5 yc5Var2 = ((hb5) obj2).zzc;
        if (!yc5Var2.equals(yc5.f)) {
            int i = yc5Var.a + yc5Var2.a;
            int[] iArrCopyOf = Arrays.copyOf(yc5Var.b, i);
            System.arraycopy(yc5Var2.b, 0, iArrCopyOf, yc5Var.a, yc5Var2.a);
            Object[] objArrCopyOf = Arrays.copyOf(yc5Var.c, i);
            System.arraycopy(yc5Var2.c, 0, objArrCopyOf, yc5Var.a, yc5Var2.a);
            yc5Var = new yc5(i, iArrCopyOf, objArrCopyOf, true);
        }
        hb5Var.zzc = yc5Var;
    }

    public static void d(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                ab5Var.u(i << 3);
                ab5Var.l(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        ab5Var.u(i3);
        while (i2 < list.size()) {
            ab5Var.l(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void e(int i, List list, m35 m35Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m35Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((ab5) m35Var.S).n(i, (va5) list.get(i2));
        }
    }

    public static void f(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ab5Var.q(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ab5Var.u(i3);
        while (i2 < list.size()) {
            ab5Var.r(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void g(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ab5Var.u(i << 3);
                if (iIntValue >= 0) {
                    ab5Var.u(iIntValue);
                } else {
                    ab5Var.w(iIntValue);
                }
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += ab5.y(((Integer) list.get(i3)).intValue());
        }
        ab5Var.u(iY);
        while (i2 < list.size()) {
            int iIntValue2 = ((Integer) list.get(i2)).intValue();
            if (iIntValue2 >= 0) {
                ab5Var.u(iIntValue2);
            } else {
                ab5Var.w(iIntValue2);
            }
            i2++;
        }
    }

    public static void h(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ab5Var.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ab5Var.u(i3);
        while (i2 < list.size()) {
            ab5Var.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void i(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ab5Var.q(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ab5Var.u(i3);
        while (i2 < list.size()) {
            ab5Var.r(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void j(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ab5Var.o(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ab5Var.u(i3);
        while (i2 < list.size()) {
            ab5Var.p(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void k(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ab5Var.u(i << 3);
                if (iIntValue >= 0) {
                    ab5Var.u(iIntValue);
                } else {
                    ab5Var.w(iIntValue);
                }
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int iY = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iY += ab5.y(((Integer) list.get(i3)).intValue());
        }
        ab5Var.u(iY);
        while (i2 < list.size()) {
            int iIntValue2 = ((Integer) list.get(i2)).intValue();
            if (iIntValue2 >= 0) {
                ab5Var.u(iIntValue2);
            } else {
                ab5Var.w(iIntValue2);
            }
            i2++;
        }
    }

    public static void l(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ab5Var.v(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iK += ab5.k(((Long) list.get(i3)).longValue());
        }
        ab5Var.u(iK);
        while (i2 < list.size()) {
            ab5Var.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void m(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ab5Var.o(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ab5Var.u(i3);
        while (i2 < list.size()) {
            ab5Var.p(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void n(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ab5Var.q(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ab5Var.u(i3);
        while (i2 < list.size()) {
            ab5Var.r(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void o(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ab5Var.u(i << 3);
                ab5Var.u((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iJ += ab5.j((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        ab5Var.u(iJ);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            ab5Var.u((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    public static void p(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ab5Var.v(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iK += ab5.k((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        ab5Var.u(iK);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            ab5Var.w((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void q(int i, List list, m35 m35Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!(list instanceof wb5)) {
            while (i2 < list.size()) {
                ab5Var.s(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        wb5 wb5Var = (wb5) list;
        while (i2 < list.size()) {
            Object objZzf = wb5Var.zzf(i2);
            if (objZzf instanceof String) {
                ab5Var.s(i, (String) objZzf);
            } else {
                ab5Var.n(i, (va5) objZzf);
            }
            i2++;
        }
    }

    public static void r(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ab5Var.u(i << 3);
                ab5Var.u(iIntValue);
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int iJ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iJ += ab5.j(((Integer) list.get(i3)).intValue());
        }
        ab5Var.u(iJ);
        while (i2 < list.size()) {
            ab5Var.u(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void s(int i, List list, m35 m35Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ab5 ab5Var = (ab5) m35Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ab5Var.v(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ab5Var.t(i, 2);
        int iK = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iK += ab5.k(((Long) list.get(i3)).longValue());
        }
        ab5Var.u(iK);
        while (i2 < list.size()) {
            ab5Var.w(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean t(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static zc5 u(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (zc5) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static int v(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iA = ab5.A(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int iF = ((va5) list.get(i2)).f();
            iA = u95.m(iF, iF, iA);
        }
        return iA;
    }

    public static int w(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof nb5)) {
            int iY = 0;
            while (i < size) {
                iY += ab5.y(((Integer) list.get(i)).intValue());
                i++;
            }
            return iY;
        }
        nb5 nb5Var = (nb5) list;
        int iY2 = 0;
        while (i < size) {
            nb5Var.f(i);
            iY2 += ab5.y(nb5Var.S[i]);
            i++;
        }
        return iY2;
    }

    public static int x(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ab5.j(i << 3) + 4) * size;
    }

    public static int y(List list) {
        return list.size() * 4;
    }

    public static int z(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ab5.j(i << 3) + 8) * size;
    }
}
