package defpackage;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s80 {
    public static final rt0 n = new rt0(new r80(0));
    public static final rt0 o = new rt0(new r80(1));
    public Reader b;
    public int d;
    public int e;
    public int g;
    public boolean i;
    public String l;
    public int m;
    public int f = 0;
    public int h = -1;
    public ArrayList j = null;
    public int k = 1;
    public char[] c = (char[]) o.h();
    public String[] a = (String[]) n.h();

    public s80(Reader reader) {
        this.b = reader;
        b();
    }

    public static String c(char[] cArr, String[] strArr, int i, int i2) {
        if (i2 > 12) {
            return new String(cArr, i, i2);
        }
        if (i2 < 1) {
            return "";
        }
        int i3 = i2 + i;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = i; i6 < i3; i6++) {
            i5 = (i5 * 31) + cArr[i6];
        }
        int i7 = i5 & 511;
        String str = strArr[i7];
        if (str != null && i2 == str.length()) {
            int i8 = i;
            int i9 = i2;
            while (true) {
                int i10 = i9 - 1;
                if (i9 == 0) {
                    return str;
                }
                int i11 = i8 + 1;
                int i12 = i4 + 1;
                if (cArr[i8] == str.charAt(i4)) {
                    i8 = i11;
                    i9 = i10;
                    i4 = i12;
                }
            }
        }
        String str2 = new String(cArr, i, i2);
        strArr[i7] = str2;
        return str2;
    }

    public final void a() {
        this.d++;
    }

    public final void b() {
        int i;
        if (this.i || (i = this.d) < this.f || this.h != -1) {
            return;
        }
        this.g += i;
        int i2 = this.e - i;
        this.e = i2;
        if (i2 > 0) {
            char[] cArr = this.c;
            System.arraycopy(cArr, i, cArr, 0, i2);
        }
        this.d = 0;
        while (true) {
            int i3 = this.e;
            if (i3 >= 2048) {
                break;
            }
            try {
                Reader reader = this.b;
                char[] cArr2 = this.c;
                int i4 = reader.read(cArr2, i3, cArr2.length - i3);
                if (i4 == -1) {
                    this.i = true;
                    break;
                }
                this.e += i4;
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        this.f = Math.min(this.e, 1024);
        ArrayList arrayList = this.j;
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                int iN = n(this.g);
                if (iN == -1) {
                    iN = 0;
                }
                Integer num = (Integer) this.j.get(iN);
                num.getClass();
                this.k += iN;
                this.j.clear();
                this.j.add(num);
            }
            for (int i5 = this.d; i5 < this.e; i5++) {
                if (this.c[i5] == '\n') {
                    this.j.add(Integer.valueOf(this.g + 1 + i5));
                }
            }
        }
        this.l = null;
    }

    public final void d() {
        rt0 rt0Var = n;
        rt0 rt0Var2 = o;
        Reader reader = this.b;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
            this.b = null;
            Arrays.fill(this.c, (char) 0);
            rt0Var2.D(this.c);
            this.c = null;
            rt0Var.D(this.a);
        } catch (IOException unused) {
            this.b = null;
            Arrays.fill(this.c, (char) 0);
            rt0Var2.D(this.c);
            this.c = null;
            rt0Var.D(this.a);
        } finally {
            this.b = null;
            Arrays.fill(this.c, (char) 0);
            rt0Var2.D(this.c);
            this.c = null;
            rt0Var.D(this.a);
            this.a = null;
        }
    }

    public final char e() {
        b();
        int i = this.d;
        char c = i >= this.e ? (char) 65535 : this.c[i];
        this.d = i + 1;
        return c;
    }

    public final String f(boolean z) {
        int i = this.d;
        int i2 = this.e;
        char[] cArr = this.c;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0) {
                break;
            }
            if (c != '\"') {
                if (c == '&' || (c == '\'' && z)) {
                    break;
                }
                i3++;
            } else {
                if (!z) {
                    break;
                }
                i3++;
            }
        }
        this.d = i3;
        return i3 > i ? c(this.c, this.a, i, i3 - i) : "";
    }

    public final String g() {
        int i = this.d;
        int i2 = this.e;
        char[] cArr = this.c;
        int i3 = i;
        while (i3 < i2) {
            char c = cArr[i3];
            if (c == 0 || c == '&' || c == '<') {
                break;
            }
            i3++;
        }
        this.d = i3;
        return i3 > i ? c(this.c, this.a, i, i3 - i) : "";
    }

    public final String h() {
        char c;
        b();
        int i = this.d;
        while (true) {
            int i2 = this.d;
            if (i2 >= this.e || (((c = this.c[i2]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.d++;
        }
        return c(this.c, this.a, i, this.d - i);
    }

    public final String i(char c) {
        int i;
        b();
        int i2 = this.d;
        while (true) {
            if (i2 >= this.e) {
                i = -1;
                break;
            }
            if (c == this.c[i2]) {
                i = i2 - this.d;
                break;
            }
            i2++;
        }
        if (i != -1) {
            String strC = c(this.c, this.a, this.d, i);
            this.d += i;
            return strC;
        }
        b();
        char[] cArr = this.c;
        String[] strArr = this.a;
        int i3 = this.d;
        String strC2 = c(cArr, strArr, i3, this.e - i3);
        this.d = this.e;
        return strC2;
    }

    public final String j(char... cArr) {
        b();
        int i = this.d;
        int i2 = this.e;
        char[] cArr2 = this.c;
        int i3 = i;
        loop0: while (i3 < i2) {
            for (char c : cArr) {
                if (cArr2[i3] == c) {
                    break loop0;
                }
            }
            i3++;
        }
        this.d = i3;
        return i3 > i ? c(this.c, this.a, i, i3 - i) : "";
    }

    public final String k(char... cArr) {
        b();
        int i = this.d;
        int i2 = this.e;
        char[] cArr2 = this.c;
        int i3 = i;
        while (i3 < i2 && Arrays.binarySearch(cArr, cArr2[i3]) < 0) {
            i3++;
        }
        this.d = i3;
        return i3 > i ? c(this.c, this.a, i, i3 - i) : "";
    }

    public final char l() {
        b();
        int i = this.d;
        if (i >= this.e) {
            return (char) 65535;
        }
        return this.c[i];
    }

    public final boolean m() {
        b();
        return this.d >= this.e;
    }

    public final int n(int i) {
        ArrayList arrayList = this.j;
        if (arrayList == null) {
            return 0;
        }
        int iBinarySearch = Collections.binarySearch(arrayList, Integer.valueOf(i));
        return iBinarySearch < -1 ? Math.abs(iBinarySearch) - 2 : iBinarySearch;
    }

    public final boolean o(String str) {
        b();
        b();
        int length = str.length();
        if (length <= this.e - this.d) {
            for (int i = 0; i < length; i++) {
                if (str.charAt(i) == this.c[this.d + i]) {
                }
            }
            this.d = str.length() + this.d;
            return true;
        }
        return false;
    }

    public final boolean p(String str) {
        b();
        int length = str.length();
        if (length <= this.e - this.d) {
            for (int i = 0; i < length; i++) {
                if (Character.toUpperCase(str.charAt(i)) == Character.toUpperCase(this.c[this.d + i])) {
                }
            }
            this.d = str.length() + this.d;
            return true;
        }
        return false;
    }

    public final boolean q(char c) {
        return !m() && this.c[this.d] == c;
    }

    public final boolean r(char... cArr) {
        if (!m()) {
            b();
            char c = this.c[this.d];
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean s() {
        if (m()) {
            return false;
        }
        char c = this.c[this.d];
        if (c < 'A' || c > 'Z') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }

    public final boolean t() {
        if (m()) {
            return false;
        }
        char c = this.c[this.d];
        if (c < 'A' || c > 'Z') {
            return (c >= 'a' && c <= 'z') || Character.isLetter(c);
        }
        return true;
    }

    public final String toString() {
        int i = this.e;
        int i2 = this.d;
        return i - i2 < 0 ? "" : new String(this.c, i2, i - i2);
    }

    public final int u(String str) {
        b();
        char cCharAt = str.charAt(0);
        int i = this.d;
        while (i < this.e) {
            if (cCharAt != this.c[i]) {
                do {
                    i++;
                    if (i >= this.e) {
                        break;
                    }
                } while (cCharAt != this.c[i]);
            }
            int i2 = i + 1;
            int length = (str.length() + i2) - 1;
            int i3 = this.e;
            if (i < i3 && length <= i3) {
                int i4 = i2;
                for (int i5 = 1; i4 < length && str.charAt(i5) == this.c[i4]; i5++) {
                    i4++;
                }
                if (i4 == length) {
                    return i - this.d;
                }
            }
            i = i2;
        }
        return -1;
    }

    public final int v() {
        return this.g + this.d;
    }

    public final String w() {
        int iN;
        StringBuilder sb = new StringBuilder();
        int iV = v();
        int i = 1;
        if (this.j != null) {
            int iN2 = n(iV);
            i = iN2 == -1 ? this.k : 1 + iN2 + this.k;
        }
        sb.append(i);
        sb.append(":");
        int iV2 = v();
        if (this.j != null && (iN = n(iV2)) != -1) {
            iV2 -= ((Integer) this.j.get(iN)).intValue();
        }
        sb.append(iV2 + 1);
        return sb.toString();
    }

    public final void x() {
        int i = this.h;
        if (i == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.d = i;
        this.h = -1;
    }

    public final void y() {
        int i = this.d;
        if (i < 1) {
            throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
        }
        this.d = i - 1;
    }
}
