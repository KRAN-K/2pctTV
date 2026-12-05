package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ei6 {
    public static final Class a;
    public static final ti6 b;
    public static final ti6 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        ti6 ti6Var = null;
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
                ti6Var = (ti6) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        b = ti6Var;
        c = new ti6();
    }

    public static void a(int i, List list, j85 j85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                hf6Var.m(i << 3);
                hf6Var.m((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            iR += hf6.r((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        hf6Var.m(iR);
        while (i2 < list.size()) {
            int iIntValue3 = ((Integer) list.get(i2)).intValue();
            hf6Var.m((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i2++;
        }
    }

    public static void b(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long jLongValue = ((Long) list.get(i2)).longValue();
                hf6Var.n(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int iS = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            long jLongValue2 = ((Long) list.get(i3)).longValue();
            iS += hf6.s((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        hf6Var.m(iS);
        while (i2 < list.size()) {
            long jLongValue3 = ((Long) list.get(i2)).longValue();
            hf6Var.o((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i2++;
        }
    }

    public static void c(int i, List list, j85 j85Var, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                hf6Var.m(i << 3);
                hf6Var.m(iIntValue);
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int iR = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iR += hf6.r(((Integer) list.get(i3)).intValue());
        }
        hf6Var.m(iR);
        while (i2 < list.size()) {
            hf6Var.m(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void d(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hf6Var.n(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int iS = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iS += hf6.s(((Long) list.get(i3)).longValue());
        }
        hf6Var.m(iS);
        while (i2 < list.size()) {
            hf6Var.o(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yf6)) {
            int iP = 0;
            while (i < size) {
                iP += hf6.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return iP;
        }
        yf6 yf6Var = (yf6) list;
        int iP2 = 0;
        while (i < size) {
            yf6Var.f(i);
            iP2 += hf6.p(yf6Var.S[i]);
            i++;
        }
        return iP2;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hf6.r(i << 3) + 4) * size;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (hf6.r(i << 3) + 8) * size;
    }

    public static int i(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yf6)) {
            int iP = 0;
            while (i < size) {
                iP += hf6.p(((Integer) list.get(i)).intValue());
                i++;
            }
            return iP;
        }
        yf6 yf6Var = (yf6) list;
        int iP2 = 0;
        while (i < size) {
            yf6Var.f(i);
            iP2 += hf6.p(yf6Var.S[i]);
            i++;
        }
        return iP2;
    }

    public static int j(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yg6)) {
            int iS = 0;
            while (i < size) {
                iS += hf6.s(((Long) list.get(i)).longValue());
                i++;
            }
            return iS;
        }
        yg6 yg6Var = (yg6) list;
        int iS2 = 0;
        while (i < size) {
            yg6Var.e(i);
            iS2 += hf6.s(yg6Var.S[i]);
            i++;
        }
        return iS2;
    }

    public static int k(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yf6)) {
            int iR = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iR += hf6.r((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i++;
            }
            return iR;
        }
        yf6 yf6Var = (yf6) list;
        int iR2 = 0;
        while (i < size) {
            yf6Var.f(i);
            int i2 = yf6Var.S[i];
            iR2 += hf6.r((i2 >> 31) ^ (i2 + i2));
            i++;
        }
        return iR2;
    }

    public static int l(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yg6)) {
            int iS = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iS += hf6.s((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i++;
            }
            return iS;
        }
        yg6 yg6Var = (yg6) list;
        int iS2 = 0;
        while (i < size) {
            yg6Var.e(i);
            long j = yg6Var.S[i];
            iS2 += hf6.s((j >> 63) ^ (j + j));
            i++;
        }
        return iS2;
    }

    public static int m(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yf6)) {
            int iR = 0;
            while (i < size) {
                iR += hf6.r(((Integer) list.get(i)).intValue());
                i++;
            }
            return iR;
        }
        yf6 yf6Var = (yf6) list;
        int iR2 = 0;
        while (i < size) {
            yf6Var.f(i);
            iR2 += hf6.r(yf6Var.S[i]);
            i++;
        }
        return iR2;
    }

    public static int n(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof yg6)) {
            int iS = 0;
            while (i < size) {
                iS += hf6.s(((Long) list.get(i)).longValue());
                i++;
            }
            return iS;
        }
        yg6 yg6Var = (yg6) list;
        int iS2 = 0;
        while (i < size) {
            yg6Var.e(i);
            iS2 += hf6.s(yg6Var.S[i]);
            i++;
        }
        return iS2;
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
    public static void o(ti6 ti6Var, Object obj, Object obj2) {
        ti6Var.getClass();
        xf6 xf6Var = (xf6) obj;
        ri6 ri6Var = xf6Var.zzc;
        ri6 ri6Var2 = ((xf6) obj2).zzc;
        ri6 ri6Var3 = ri6.e;
        if (!ri6Var3.equals(ri6Var2)) {
            if (ri6Var3.equals(ri6Var)) {
                ri6Var.getClass();
                ri6Var2.getClass();
                int[] iArrCopyOf = Arrays.copyOf(ri6Var.a, 0);
                System.arraycopy(ri6Var2.a, 0, iArrCopyOf, 0, 0);
                Object[] objArrCopyOf = Arrays.copyOf(ri6Var.b, 0);
                System.arraycopy(ri6Var2.b, 0, objArrCopyOf, 0, 0);
                ri6Var = new ri6(iArrCopyOf, objArrCopyOf, true);
            } else {
                ri6Var.getClass();
                if (!ri6Var2.equals(ri6Var3)) {
                    if (!ri6Var.d) {
                        throw new UnsupportedOperationException();
                    }
                    int[] iArr = ri6Var.a;
                    int length = iArr.length;
                    System.arraycopy(ri6Var2.a, 0, iArr, 0, 0);
                    System.arraycopy(ri6Var2.b, 0, ri6Var.b, 0, 0);
                }
            }
        }
        xf6Var.zzc = ri6Var;
    }

    public static void p(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean zBooleanValue = ((Boolean) list.get(i2)).booleanValue();
                hf6Var.m(i << 3);
                hf6Var.d(zBooleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        hf6Var.m(i3);
        while (i2 < list.size()) {
            hf6Var.d(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void q(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hf6Var.i(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        hf6Var.m(i3);
        while (i2 < list.size()) {
            hf6Var.j(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void r(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                hf6Var.m(i << 3);
                if (iIntValue >= 0) {
                    hf6Var.m(iIntValue);
                } else {
                    hf6Var.o(iIntValue);
                }
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += hf6.p(((Integer) list.get(i3)).intValue());
        }
        hf6Var.m(iP);
        while (i2 < list.size()) {
            int iIntValue2 = ((Integer) list.get(i2)).intValue();
            if (iIntValue2 >= 0) {
                hf6Var.m(iIntValue2);
            } else {
                hf6Var.o(iIntValue2);
            }
            i2++;
        }
    }

    public static void s(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hf6Var.g(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        hf6Var.m(i3);
        while (i2 < list.size()) {
            hf6Var.h(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void t(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hf6Var.i(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        hf6Var.m(i3);
        while (i2 < list.size()) {
            hf6Var.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void u(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hf6Var.g(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        hf6Var.m(i3);
        while (i2 < list.size()) {
            hf6Var.h(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void v(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                hf6Var.m(i << 3);
                if (iIntValue >= 0) {
                    hf6Var.m(iIntValue);
                } else {
                    hf6Var.o(iIntValue);
                }
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int iP = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iP += hf6.p(((Integer) list.get(i3)).intValue());
        }
        hf6Var.m(iP);
        while (i2 < list.size()) {
            int iIntValue2 = ((Integer) list.get(i2)).intValue();
            if (iIntValue2 >= 0) {
                hf6Var.m(iIntValue2);
            } else {
                hf6Var.o(iIntValue2);
            }
            i2++;
        }
    }

    public static void w(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hf6Var.n(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int iS = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            iS += hf6.s(((Long) list.get(i3)).longValue());
        }
        hf6Var.m(iS);
        while (i2 < list.size()) {
            hf6Var.o(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void x(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hf6Var.g(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        hf6Var.m(i3);
        while (i2 < list.size()) {
            hf6Var.h(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void y(int i, List list, j85 j85Var, boolean z) throws am0 {
        if (list == null || list.isEmpty()) {
            return;
        }
        hf6 hf6Var = (hf6) j85Var.S;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                hf6Var.i(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        hf6Var.l(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        hf6Var.m(i3);
        while (i2 < list.size()) {
            hf6Var.j(((Long) list.get(i2)).longValue());
            i2++;
        }
    }
}
