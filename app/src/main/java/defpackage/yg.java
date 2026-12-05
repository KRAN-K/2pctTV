package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yg extends o26 {
    public static List A(int i, byte[] bArr) {
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested element count ", i, " is less than zero.").toString());
        }
        if (i != 0) {
            int i2 = 0;
            if (i < bArr.length) {
                if (i == 1) {
                    return v66.p(Byte.valueOf(bArr[0]));
                }
                ArrayList arrayList = new ArrayList(i);
                int length = bArr.length;
                int i3 = 0;
                while (i2 < length) {
                    arrayList.add(Byte.valueOf(bArr[i2]));
                    i3++;
                    if (i3 == i) {
                        break;
                    }
                    i2++;
                }
                return arrayList;
            }
            int length2 = bArr.length;
            if (length2 != 0) {
                if (length2 == 1) {
                    return v66.p(Byte.valueOf(bArr[0]));
                }
                ArrayList arrayList2 = new ArrayList(bArr.length);
                int length3 = bArr.length;
                while (i2 < length3) {
                    arrayList2.add(Byte.valueOf(bArr[i2]));
                    i2++;
                }
                return arrayList2;
            }
        }
        return j21.R;
    }

    public static final void B(Object[] objArr, HashSet hashSet) {
        for (Object obj : objArr) {
            hashSet.add(obj);
        }
    }

    public static List C(Object[] objArr) {
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? new ArrayList(new jg(objArr, false)) : v66.p(objArr[0]);
        }
        return j21.R;
    }

    public static List n(Object[] objArr) {
        xv1.f(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        xv1.e(listAsList, "asList(...)");
        return listAsList;
    }

    public static double o(float[] fArr) {
        xv1.f(fArr, "<this>");
        double d = 0.0d;
        int i = 0;
        for (float f : fArr) {
            d += (double) f;
            i++;
        }
        if (i == 0) {
            return Double.NaN;
        }
        return d / ((double) i);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0010 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0012 A[RETURN] */
    public static boolean p(char[] cArr, char c) {
        int length = cArr.length;
        int i = 0;
        while (i < length) {
            if (c == cArr[i]) {
                if (i >= 0) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return true;
        }
        return false;
    }

    public static void q(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        xv1.f(bArr, "<this>");
        xv1.f(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
    }

    public static void r(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        xv1.f(objArr, "<this>");
        xv1.f(objArr2, "destination");
        System.arraycopy(objArr, i2, objArr2, i, i3 - i2);
    }

    public static byte[] s(int i, byte[] bArr, int i2) {
        xv1.f(bArr, "<this>");
        o26.a(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        xv1.e(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static void t(int i, int i2, Object obj, Object[] objArr) {
        xv1.f(objArr, "<this>");
        Arrays.fill(objArr, i, i2, obj);
    }

    public static List v(Object[] objArr) {
        xv1.f(objArr, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static String w(int i, Object[] objArr) {
        String str = (i & 1) != 0 ? ", " : "\u0001";
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i2 = 0;
        for (Object obj : objArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            d24.a(sb, obj, null);
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public static String x(byte[] bArr, df1 df1Var) {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (byte b : bArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) "");
            }
            if (df1Var != null) {
                sb.append((CharSequence) df1Var.invoke(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public static byte[] y(byte[] bArr, byte[] bArr2) {
        xv1.f(bArr, "<this>");
        xv1.f(bArr2, "elements");
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        xv1.c(bArrCopyOf);
        return bArrCopyOf;
    }

    public static byte[] z(byte[] bArr, mv1 mv1Var) {
        xv1.f(mv1Var, "indices");
        return mv1Var.isEmpty() ? new byte[0] : s(mv1Var.R, bArr, mv1Var.S + 1);
    }
}
