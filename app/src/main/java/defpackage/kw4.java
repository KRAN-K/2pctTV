package defpackage;

import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kw4 {
    public static final byte[] a;
    public static final sk1 b = zc6.g(new String[0]);
    public static final lg3 c;
    public static final kv2 d;
    public static final TimeZone e;
    public static final mi3 f;
    public static final String g;

    static {
        int i;
        int i2 = 0;
        byte[] bArr = new byte[0];
        a = bArr;
        hx hxVar = new hx();
        hxVar.write(bArr, 0, 0);
        long j = 0;
        c = new lg3(null, j, hxVar, 1);
        c(j, j, j);
        uy uyVar = uy.U;
        uy[] uyVarArr = {rv5.o("efbbbf"), rv5.o("feff"), rv5.o("fffe"), rv5.o("0000ffff"), rv5.o("ffff0000")};
        ArrayList arrayList = new ArrayList(new jg(uyVarArr, false));
        nc0.D(arrayList);
        ArrayList arrayList2 = new ArrayList(5);
        for (int i3 = 0; i3 < 5; i3++) {
            uy uyVar2 = uyVarArr[i3];
            arrayList2.add(-1);
        }
        Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
        ArrayList arrayListX = jc0.x(Arrays.copyOf(numArr, numArr.length));
        int i4 = 0;
        int i5 = 0;
        while (i4 < 5) {
            uy uyVar3 = uyVarArr[i4];
            int i6 = i5 + 1;
            int size = arrayList.size();
            int size2 = arrayList.size();
            if (size < 0) {
                throw new IllegalArgumentException(t00.o("fromIndex (0) is greater than toIndex (", size, ")."));
            }
            if (size > size2) {
                throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
            }
            int i7 = size - 1;
            int i8 = 0;
            while (true) {
                if (i8 > i7) {
                    i = -(i8 + 1);
                    break;
                }
                i = (i8 + i7) >>> 1;
                int iB = d76.b((Comparable) arrayList.get(i), uyVar3);
                if (iB < 0) {
                    i8 = i + 1;
                } else if (iB <= 0) {
                    break;
                } else {
                    i7 = i - 1;
                }
            }
            arrayListX.set(i, Integer.valueOf(i5));
            i4++;
            i5 = i6;
        }
        if (((uy) arrayList.get(0)).c() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i9 = 0;
        while (i9 < arrayList.size()) {
            uy uyVar4 = (uy) arrayList.get(i9);
            int i10 = i9 + 1;
            int i11 = i10;
            while (i11 < arrayList.size()) {
                uy uyVar5 = (uy) arrayList.get(i11);
                uyVar5.getClass();
                xv1.f(uyVar4, "prefix");
                if (!uyVar5.h(uyVar4, uyVar4.c())) {
                    break;
                }
                if (uyVar5.c() == uyVar4.c()) {
                    throw new IllegalArgumentException(("duplicate option: " + uyVar5).toString());
                }
                if (((Number) arrayListX.get(i11)).intValue() > ((Number) arrayListX.get(i9)).intValue()) {
                    arrayList.remove(i11);
                    arrayListX.remove(i11);
                } else {
                    i11++;
                }
            }
            i9 = i10;
        }
        hx hxVar2 = new hx();
        g16.a(0L, hxVar2, 0, arrayList, 0, arrayList.size(), arrayListX);
        int[] iArr = new int[(int) (hxVar2.S / ((long) 4))];
        while (!hxVar2.v()) {
            iArr[i2] = hxVar2.readInt();
            i2++;
        }
        Object[] objArrCopyOf = Arrays.copyOf(uyVarArr, 5);
        xv1.e(objArrCopyOf, "copyOf(this, size)");
        d = new kv2((uy[]) objArrCopyOf, iArr);
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        xv1.c(timeZone);
        e = timeZone;
        f = new mi3("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        g = c24.T(c24.S(ut2.class.getName(), "okhttp3."), "Client");
    }

    public static final boolean a(cq1 cq1Var, cq1 cq1Var2) {
        xv1.f(cq1Var, "<this>");
        xv1.f(cq1Var2, "other");
        return xv1.a(cq1Var.d, cq1Var2.d) && cq1Var.e == cq1Var2.e && xv1.a(cq1Var.a, cq1Var2.a);
    }

    public static final int b(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalStateException(str.concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(str.concat(" too large.").toString());
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(str.concat(" too small.").toString());
    }

    public static final void c(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        xv1.f(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void e(Socket socket) {
        xv1.f(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!xv1.a(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final int f(int i, int i2, String str, String str2) {
        xv1.f(str, "<this>");
        while (i < i2) {
            if (c24.x(str2, str.charAt(i))) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int g(String str, char c2, int i, int i2) {
        xv1.f(str, "<this>");
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final String h(String str, Object... objArr) {
        xv1.f(str, "format");
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final boolean i(String[] strArr, String[] strArr2, Comparator comparator) {
        xv1.f(strArr, "<this>");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                c1 c1VarG = n26.g(strArr2);
                while (c1VarG.hasNext()) {
                    if (comparator.compare(str, (String) c1VarG.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long j(ul3 ul3Var) {
        String strD = ul3Var.W.d("Content-Length");
        if (strD == null) {
            return -1L;
        }
        try {
            return Long.parseLong(strD);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List k(Object... objArr) {
        xv1.f(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        List listUnmodifiableList = Collections.unmodifiableList(jc0.v(Arrays.copyOf(objArr2, objArr2.length)));
        xv1.e(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int l(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (xv1.g(cCharAt, 31) <= 0 || xv1.g(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int m(int i, int i2, String str) {
        xv1.f(str, "<this>");
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int n(int i, int i2, String str) {
        xv1.f(str, "<this>");
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 != i) {
                    i3--;
                }
            }
        }
        return i;
    }

    public static final String[] o(String[] strArr, String[] strArr2, Comparator comparator) {
        xv1.f(strArr2, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean p(String str) {
        xv1.f(str, "name");
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    public static final int q(char c2) {
        if ('0' <= c2 && c2 < ':') {
            return c2 - '0';
        }
        if ('a' <= c2 && c2 < 'g') {
            return c2 - 'W';
        }
        if ('A' > c2 || c2 >= 'G') {
            return -1;
        }
        return c2 - '7';
    }

    public static final Charset r(rx rxVar, Charset charset) {
        xv1.f(rxVar, "<this>");
        xv1.f(charset, "default");
        int iL = rxVar.l(d);
        if (iL == -1) {
            return charset;
        }
        if (iL == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            xv1.e(charset2, "UTF_8");
            return charset2;
        }
        if (iL == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            xv1.e(charset3, "UTF_16BE");
            return charset3;
        }
        if (iL == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            xv1.e(charset4, "UTF_16LE");
            return charset4;
        }
        if (iL == 3) {
            Charset charset5 = u80.a;
            Charset charset6 = u80.g;
            if (charset6 != null) {
                return charset6;
            }
            Charset charsetForName = Charset.forName("UTF-32BE");
            xv1.e(charsetForName, "forName(...)");
            u80.g = charsetForName;
            return charsetForName;
        }
        if (iL != 4) {
            throw new AssertionError();
        }
        Charset charset7 = u80.a;
        Charset charset8 = u80.f;
        if (charset8 != null) {
            return charset8;
        }
        Charset charsetForName2 = Charset.forName("UTF-32LE");
        xv1.e(charsetForName2, "forName(...)");
        u80.f = charsetForName2;
        return charsetForName2;
    }

    public static final int s(rx rxVar) {
        xv1.f(rxVar, "<this>");
        return (rxVar.readByte() & 255) | ((rxVar.readByte() & 255) << 16) | ((rxVar.readByte() & 255) << 8);
    }

    public static final boolean t(rx3 rx3Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xv1.f(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = rx3Var.c().e() ? rx3Var.c().c() - jNanoTime : Long.MAX_VALUE;
        rx3Var.c().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            hx hxVar = new hx();
            while (rx3Var.s(hxVar, 8192L) != -1) {
                hxVar.a();
            }
            if (jC == Long.MAX_VALUE) {
                rx3Var.c().a();
                return true;
            }
            rx3Var.c().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                rx3Var.c().a();
                return false;
            }
            rx3Var.c().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                rx3Var.c().a();
            } else {
                rx3Var.c().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final sk1 u(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nk1 nk1Var = (nk1) it.next();
            uy uyVar = nk1Var.a;
            uy uyVar2 = nk1Var.b;
            String strK = uyVar.k();
            String strK2 = uyVar2.k();
            arrayList.add(strK);
            arrayList.add(c24.p0(strK2).toString());
        }
        return new sk1((String[]) arrayList.toArray(new String[0]));
    }

    public static final String v(cq1 cq1Var, boolean z) {
        int i;
        xv1.f(cq1Var, "<this>");
        int i2 = cq1Var.e;
        String str = cq1Var.d;
        if (c24.w(str, ":", false)) {
            str = "[" + str + ']';
        }
        if (!z) {
            String str2 = cq1Var.a;
            xv1.f(str2, "scheme");
            if (str2.equals("http")) {
                i = 80;
            } else {
                i = str2.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return str;
            }
        }
        return str + ':' + i2;
    }

    public static final List w(List list) {
        xv1.f(list, "<this>");
        List listUnmodifiableList = Collections.unmodifiableList(ic0.y0(list));
        xv1.e(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final int x(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static final String y(int i, int i2, String str) {
        xv1.f(str, "<this>");
        int iM = m(i, i2, str);
        String strSubstring = str.substring(iM, n(iM, i2, str));
        xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
