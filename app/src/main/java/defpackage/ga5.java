package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ga5 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void c(oa5 oa5Var, kk6 kk6Var) throws IOException {
        StringWriter stringWriter = oa5Var.R;
        if (kk6Var == null || (kk6Var instanceof pk6)) {
            if (oa5Var.W != null) {
                oa5Var.n();
            }
            oa5Var.f();
            stringWriter.write("null");
            return;
        }
        if (kk6Var instanceof sk6) {
            sk6 sk6Var = (sk6) kk6Var;
            Serializable serializable = sk6Var.R;
            if (!(serializable instanceof Number)) {
                if (serializable instanceof Boolean) {
                    boolean zBooleanValue = ((Boolean) serializable).booleanValue();
                    oa5Var.n();
                    oa5Var.f();
                    stringWriter.write(true != zBooleanValue ? "false" : "true");
                    return;
                }
                String strE = sk6Var.e();
                if (strE != null) {
                    oa5Var.n();
                    oa5Var.f();
                    oa5Var.k(strE);
                    return;
                } else {
                    if (oa5Var.W != null) {
                        oa5Var.n();
                    }
                    oa5Var.f();
                    stringWriter.write("null");
                    return;
                }
            }
            Number numberG = sk6Var.g();
            oa5Var.n();
            String string = numberG.toString();
            if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
                Class<?> cls = numberG.getClass();
                if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !oa5.X.matcher(string).matches()) {
                    throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
                }
            } else if (!oa5Var.V) {
                throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
            }
            oa5Var.f();
            stringWriter.append((CharSequence) string);
            return;
        }
        if (kk6Var instanceof jk6) {
            oa5Var.n();
            oa5Var.f();
            int i = oa5Var.T;
            int[] iArr = oa5Var.S;
            if (i == iArr.length) {
                oa5Var.S = Arrays.copyOf(iArr, i + i);
            }
            int[] iArr2 = oa5Var.S;
            int i2 = oa5Var.T;
            oa5Var.T = i2 + 1;
            iArr2[i2] = 1;
            stringWriter.write(91);
            ArrayList arrayList = ((jk6) kk6Var).R;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                c(oa5Var, (kk6) obj);
            }
            oa5Var.d(1, 2, ']');
            return;
        }
        if (!(kk6Var instanceof qk6)) {
            Class<?> cls2 = kk6Var.getClass();
            cls2.toString();
            throw new IllegalArgumentException("Couldn't write ".concat(String.valueOf(cls2)));
        }
        oa5Var.n();
        oa5Var.f();
        int i4 = oa5Var.T;
        int[] iArr3 = oa5Var.S;
        if (i4 == iArr3.length) {
            oa5Var.S = Arrays.copyOf(iArr3, i4 + i4);
        }
        int[] iArr4 = oa5Var.S;
        int i5 = oa5Var.T;
        oa5Var.T = i5 + 1;
        iArr4[i5] = 3;
        stringWriter.write(123);
        Iterator it = ((vk6) kk6Var.f().R.entrySet()).iterator();
        while (((v32) it).hasNext()) {
            wk6 wk6VarB = ((uk6) it).b();
            String str = (String) wk6VarB.getKey();
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            if (oa5Var.W != null) {
                throw new IllegalStateException();
            }
            if (oa5Var.T == 0) {
                throw new IllegalStateException("JsonWriter is closed.");
            }
            oa5Var.W = str;
            c(oa5Var, (kk6) wk6VarB.getValue());
        }
        oa5Var.d(3, 5, '}');
    }

    public static final kk6 d(na5 na5Var, int i) {
        int i2 = i - 1;
        if (i2 == 5) {
            return new sk6(na5Var.f());
        }
        if (i2 == 6) {
            return new sk6(new tk6(na5Var.f()));
        }
        boolean z = true;
        if (i2 != 7) {
            if (i2 != 8) {
                throw new IllegalStateException("Unexpected token: ".concat(ex2.j(i)));
            }
            int iA = na5Var.X;
            if (iA == 0) {
                iA = na5Var.a();
            }
            if (iA != 7) {
                throw new IllegalStateException("Expected null but was " + ((Object) ex2.j(na5Var.k())) + na5Var.d());
            }
            na5Var.X = 0;
            int[] iArr = na5Var.d0;
            int i3 = na5Var.b0 - 1;
            iArr[i3] = iArr[i3] + 1;
            return pk6.R;
        }
        int iA2 = na5Var.X;
        if (iA2 == 0) {
            iA2 = na5Var.a();
        }
        if (iA2 == 5) {
            na5Var.X = 0;
            int[] iArr2 = na5Var.d0;
            int i4 = na5Var.b0 - 1;
            iArr2[i4] = iArr2[i4] + 1;
        } else {
            if (iA2 != 6) {
                throw new IllegalStateException("Expected a boolean but was " + ((Object) ex2.j(na5Var.k())) + na5Var.d());
            }
            na5Var.X = 0;
            int[] iArr3 = na5Var.d0;
            int i5 = na5Var.b0 - 1;
            iArr3[i5] = iArr3[i5] + 1;
            z = false;
        }
        return new sk6(Boolean.valueOf(z));
    }

    public static final kk6 e(na5 na5Var, int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            int iA = na5Var.X;
            if (iA == 0) {
                iA = na5Var.a();
            }
            if (iA == 3) {
                na5Var.z(1);
                na5Var.d0[na5Var.b0 - 1] = 0;
                na5Var.X = 0;
                return new jk6();
            }
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + ((Object) ex2.j(na5Var.k())) + na5Var.d());
        }
        if (i2 != 2) {
            return null;
        }
        int iA2 = na5Var.X;
        if (iA2 == 0) {
            iA2 = na5Var.a();
        }
        if (iA2 == 1) {
            na5Var.z(3);
            na5Var.X = 0;
            return new qk6();
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + ((Object) ex2.j(na5Var.k())) + na5Var.d());
    }

    public Object b(na5 na5Var) {
        String strR;
        int iK = na5Var.k();
        kk6 kk6VarE = e(na5Var, iK);
        if (kk6VarE == null) {
            return d(na5Var, iK);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            int iA = na5Var.X;
            if (iA == 0) {
                iA = na5Var.a();
            }
            String str = null;
            if (iA == 2 || iA == 4 || iA == 17) {
                if (kk6VarE instanceof jk6) {
                    int iA2 = na5Var.X;
                    if (iA2 == 0) {
                        iA2 = na5Var.a();
                    }
                    if (iA2 != 4) {
                        throw new IllegalStateException("Expected END_ARRAY but was " + ((Object) ex2.j(na5Var.k())) + na5Var.d());
                    }
                    int i = na5Var.b0;
                    na5Var.b0 = i - 1;
                    int[] iArr = na5Var.d0;
                    int i2 = i - 2;
                    iArr[i2] = iArr[i2] + 1;
                    na5Var.X = 0;
                } else {
                    int iA3 = na5Var.X;
                    if (iA3 == 0) {
                        iA3 = na5Var.a();
                    }
                    if (iA3 != 2) {
                        throw new IllegalStateException("Expected END_OBJECT but was " + ((Object) ex2.j(na5Var.k())) + na5Var.d());
                    }
                    int i3 = na5Var.b0;
                    int i4 = i3 - 1;
                    na5Var.b0 = i4;
                    na5Var.c0[i4] = null;
                    int[] iArr2 = na5Var.d0;
                    int i5 = i3 - 2;
                    iArr2[i5] = iArr2[i5] + 1;
                    na5Var.X = 0;
                }
                if (arrayDeque.isEmpty()) {
                    return kk6VarE;
                }
                kk6VarE = (kk6) arrayDeque.removeLast();
            } else {
                if (kk6VarE instanceof qk6) {
                    int iA4 = na5Var.X;
                    if (iA4 == 0) {
                        iA4 = na5Var.a();
                    }
                    if (iA4 == 14) {
                        strR = na5Var.v();
                    } else if (iA4 == 12) {
                        strR = na5Var.r('\'');
                    } else {
                        if (iA4 != 13) {
                            throw new IllegalStateException("Expected a name but was " + ((Object) ex2.j(na5Var.k())) + na5Var.d());
                        }
                        strR = na5Var.r('\"');
                    }
                    str = strR;
                    na5Var.X = 0;
                    na5Var.c0[na5Var.b0 - 1] = str;
                }
                int iK2 = na5Var.k();
                kk6 kk6VarE2 = e(na5Var, iK2);
                kk6 kk6VarD = kk6VarE2 == null ? d(na5Var, iK2) : kk6VarE2;
                if (kk6VarE instanceof jk6) {
                    ((jk6) kk6VarE).R.add(kk6VarD);
                } else {
                    ((qk6) kk6VarE).R.put(str, kk6VarD);
                }
                if (kk6VarE2 != null) {
                    arrayDeque.addLast(kk6VarE);
                    kk6VarE = kk6VarD;
                }
            }
        }
    }
}
