package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xp5 {
    public static final Class a;
    public static final fr5 b;
    public static final fr5 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        fr5 fr5Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                fr5Var = (fr5) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = fr5Var;
        c = new fr5();
    }

    public static int A(int i, Object obj, mp5 mp5Var) {
        Logger logger = ek5.Q;
        int iA = ((fj5) obj).a(mp5Var);
        return ek5.q(i << 3) + ek5.q(iA) + iA;
    }

    public static int B(int i, List list, mp5 mp5Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ = ek5.q(i << 3) * size;
        for (int i2 = 0; i2 < size; i2++) {
            int iA = ((fj5) list.get(i2)).a(mp5Var);
            iQ = u95.p(iA, iA, iQ);
        }
        return iQ;
    }

    public static int C(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof tl5)) {
            int iQ = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iQ += ek5.q((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iQ;
        }
        tl5 tl5Var = (tl5) list;
        int iQ2 = 0;
        while (i < size) {
            tl5Var.f(i);
            int i2 = tl5Var.S[i];
            iQ2 += ek5.q((i2 >> 31) ^ (i2 + i2));
            i++;
        }
        return iQ2;
    }

    public static int D(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = 0;
        for (int i = 0; i < size; i++) {
            long jLongValue = ((Long) list.get(i)).longValue();
            iR += ek5.r((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iR;
    }

    public static int E(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        boolean z = list instanceof xm5;
        int iQ = ek5.q(i << 3) * size;
        if (!z) {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof rj5) {
                    int iF = ((rj5) obj).f();
                    iQ = u95.p(iF, iF, iQ);
                } else {
                    iQ = ek5.p((String) obj) + iQ;
                }
                i2++;
            }
            return iQ;
        }
        xm5 xm5Var = (xm5) list;
        while (i2 < size) {
            Object objB = xm5Var.b(i2);
            if (objB instanceof rj5) {
                int iF2 = ((rj5) objB).f();
                iQ = u95.p(iF2, iF2, iQ);
            } else {
                iQ = ek5.p((String) objB) + iQ;
            }
            i2++;
        }
        return iQ;
    }

    public static int F(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof tl5)) {
            int iQ = 0;
            while (i < size) {
                iQ += ek5.q(((Integer) list.get(i)).intValue());
                i++;
            }
            return iQ;
        }
        tl5 tl5Var = (tl5) list;
        int iQ2 = 0;
        while (i < size) {
            tl5Var.f(i);
            iQ2 += ek5.q(tl5Var.S[i]);
            i++;
        }
        return iQ2;
    }

    public static int G(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = 0;
        for (int i = 0; i < size; i++) {
            iR += ek5.r(((Long) list.get(i)).longValue());
        }
        return iR;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void a(fr5 fr5Var, Object obj, Object obj2) {
        fr5Var.getClass();
        rl5 rl5Var = (rl5) obj;
        br5 br5Var = rl5Var.zzc;
        br5 br5Var2 = ((rl5) obj2).zzc;
        br5 br5Var3 = br5.e;
        if (!br5Var3.equals(br5Var2)) {
            if (br5Var3.equals(br5Var)) {
                br5Var.getClass();
                br5Var2.getClass();
                int[] iArrCopyOf = Arrays.copyOf(br5Var.a, 0);
                System.arraycopy(br5Var2.a, 0, iArrCopyOf, 0, 0);
                Object[] objArrCopyOf = Arrays.copyOf(br5Var.b, 0);
                System.arraycopy(br5Var2.b, 0, objArrCopyOf, 0, 0);
                br5Var = new br5(iArrCopyOf, objArrCopyOf, true);
            } else {
                br5Var.getClass();
                if (!br5Var2.equals(br5Var3)) {
                    if (!br5Var.d) {
                        throw new UnsupportedOperationException();
                    }
                    int[] iArr = br5Var.a;
                    int length = iArr.length;
                    System.arraycopy(br5Var2.a, 0, iArr, 0, 0);
                    System.arraycopy(br5Var2.b, 0, br5Var.b, 0, 0);
                }
            }
        }
        rl5Var.zzc = br5Var;
    }

    public static void b(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                ek5Var.k(i << 3);
                ek5Var.b(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        ek5Var.k(i3);
        while (i2 < list.size()) {
            ek5Var.b(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void c(int i, List list, j85 j85Var) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        j85Var.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((ek5) j85Var.S).d(i, (rj5) list.get(i2));
        }
    }

    public static void d(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ek5Var.g(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        ek5Var.k(i3);
        while (i2 < list.size()) {
            ek5Var.h(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void e(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ek5Var.k(i << 3);
                if (iIntValue >= 0) {
                    ek5Var.k(iIntValue);
                } else {
                    ek5Var.m(iIntValue);
                }
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO += ek5.o(((Integer) list.get(i3)).intValue());
        }
        ek5Var.k(iO);
        while (i2 < list.size()) {
            int iIntValue2 = ((Integer) list.get(i2)).intValue();
            if (iIntValue2 >= 0) {
                ek5Var.k(iIntValue2);
            } else {
                ek5Var.m(iIntValue2);
            }
            i2++;
        }
    }

    public static void f(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ek5Var.e(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ek5Var.k(i3);
        while (i2 < list.size()) {
            ek5Var.f(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void g(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ek5Var.g(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ek5Var.k(i3);
        while (i2 < list.size()) {
            ek5Var.h(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void h(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ek5Var.e(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        ek5Var.k(i3);
        while (i2 < list.size()) {
            ek5Var.f(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void i(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ek5Var.k(i << 3);
                if (iIntValue >= 0) {
                    ek5Var.k(iIntValue);
                } else {
                    ek5Var.m(iIntValue);
                }
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int iO = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iO += ek5.o(((Integer) list.get(i3)).intValue());
        }
        ek5Var.k(iO);
        while (i2 < list.size()) {
            int iIntValue2 = ((Integer) list.get(i2)).intValue();
            if (iIntValue2 >= 0) {
                ek5Var.k(iIntValue2);
            } else {
                ek5Var.m(iIntValue2);
            }
            i2++;
        }
    }

    public static void j(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ek5Var.l(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR += ek5.r(((Long) list.get(i3)).longValue());
        }
        ek5Var.k(iR);
        while (i2 < list.size()) {
            ek5Var.m(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void k(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ek5Var.e(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        ek5Var.k(i3);
        while (i2 < list.size()) {
            ek5Var.f(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void l(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ek5Var.g(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        ek5Var.k(i3);
        while (i2 < list.size()) {
            ek5Var.h(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void m(int i, List list, j85 j85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ek5Var.k(i << 3);
                ek5Var.k((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iQ += ek5.q((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        ek5Var.k(iQ);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            ek5Var.k((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    public static void n(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                ek5Var.l(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iR += ek5.r((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        ek5Var.k(iR);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            ek5Var.m((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void o(int i, List list, j85 j85Var) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!(list instanceof xm5)) {
            while (i2 < list.size()) {
                ek5Var.i(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        xm5 xm5Var = (xm5) list;
        while (i2 < list.size()) {
            Object objB = xm5Var.b(i2);
            if (objB instanceof String) {
                ek5Var.i(i, (String) objB);
            } else {
                ek5Var.d(i, (rj5) objB);
            }
            i2++;
        }
    }

    public static void p(int i, List list, j85 j85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                ek5Var.k(i << 3);
                ek5Var.k(iIntValue);
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int iQ = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iQ += ek5.q(((Integer) list.get(i3)).intValue());
        }
        ek5Var.k(iQ);
        while (i2 < list.size()) {
            ek5Var.k(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void q(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        ek5 ek5Var = (ek5) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                ek5Var.l(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        ek5Var.j(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR += ek5.r(((Long) list.get(i3)).longValue());
        }
        ek5Var.k(iR);
        while (i2 < list.size()) {
            ek5Var.m(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean r(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int s(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ = ek5.q(i << 3) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            int iF = ((rj5) list.get(i2)).f();
            iQ = u95.p(iF, iF, iQ);
        }
        return iQ;
    }

    public static int t(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof tl5)) {
            int iO = 0;
            while (i < size) {
                iO += ek5.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return iO;
        }
        tl5 tl5Var = (tl5) list;
        int iO2 = 0;
        while (i < size) {
            tl5Var.f(i);
            iO2 += ek5.o(tl5Var.S[i]);
            i++;
        }
        return iO2;
    }

    public static int u(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ek5.q(i << 3) + 4) * size;
    }

    public static int v(List list) {
        return list.size() * 4;
    }

    public static int w(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (ek5.q(i << 3) + 8) * size;
    }

    public static int x(List list) {
        return list.size() * 8;
    }

    public static int y(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof tl5)) {
            int iO = 0;
            while (i < size) {
                iO += ek5.o(((Integer) list.get(i)).intValue());
                i++;
            }
            return iO;
        }
        tl5 tl5Var = (tl5) list;
        int iO2 = 0;
        while (i < size) {
            tl5Var.f(i);
            iO2 += ek5.o(tl5Var.S[i]);
            i++;
        }
        return iO2;
    }

    public static int z(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = 0;
        for (int i = 0; i < size; i++) {
            iR += ek5.r(((Long) list.get(i)).longValue());
        }
        return iR;
    }
}
