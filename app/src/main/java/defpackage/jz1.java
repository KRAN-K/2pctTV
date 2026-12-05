package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class jz1 implements Closeable {
    public final Reader R;
    public long Z;
    public int a0;
    public String b0;
    public int[] c0;
    public String[] e0;
    public int[] f0;
    public boolean S = false;
    public final char[] T = new char[1024];
    public int U = 0;
    public int V = 0;
    public int W = 0;
    public int X = 0;
    public int Y = 0;
    public int d0 = 1;

    static {
        oi1.Z = new oi1(8);
    }

    public jz1(Reader reader) {
        int[] iArr = new int[32];
        this.c0 = iArr;
        iArr[0] = 6;
        this.e0 = new String[32];
        this.f0 = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.R = reader;
    }

    public String E() {
        return z(true);
    }

    public boolean G() throws IOException {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        return (iK == 2 || iK == 4 || iK == 17) ? false : true;
    }

    public final boolean J(char c) throws u72 {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        f();
        return false;
    }

    final String K() {
        StringBuilder sbK = sc0.k(this.W + 1, (this.U - this.X) + 1, " at line ", " column ", " path ");
        sbK.append(v());
        return sbK.toString();
    }

    public boolean L() {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 5) {
            this.Y = 0;
            int[] iArr = this.f0;
            int i = this.d0 - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iK != 6) {
            throw new IllegalStateException("Expected a boolean but was " + b0() + K());
        }
        this.Y = 0;
        int[] iArr2 = this.f0;
        int i2 = this.d0 - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    public double Q() throws IOException {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            this.Y = 0;
            int[] iArr = this.f0;
            int i = this.d0 - 1;
            iArr[i] = iArr[i] + 1;
            return this.Z;
        }
        if (iK == 16) {
            this.b0 = new String(this.T, this.U, this.a0);
            this.U += this.a0;
        } else if (iK == 8 || iK == 9) {
            this.b0 = Y(iK == 8 ? '\'' : '\"');
        } else if (iK == 10) {
            this.b0 = a0();
        } else if (iK != 11) {
            throw new IllegalStateException("Expected a double but was " + b0() + K());
        }
        this.Y = 11;
        double d = Double.parseDouble(this.b0);
        if (!this.S && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new u72("JSON forbids NaN and infinities: " + d + K());
        }
        this.b0 = null;
        this.Y = 0;
        int[] iArr2 = this.f0;
        int i2 = this.d0 - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public int T() {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            long j = this.Z;
            int i = (int) j;
            if (j != i) {
                throw new NumberFormatException("Expected an int but was " + this.Z + K());
            }
            this.Y = 0;
            int[] iArr = this.f0;
            int i2 = this.d0 - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iK == 16) {
            this.b0 = new String(this.T, this.U, this.a0);
            this.U += this.a0;
        } else {
            if (iK != 8 && iK != 9 && iK != 10) {
                throw new IllegalStateException("Expected an int but was " + b0() + K());
            }
            if (iK == 10) {
                this.b0 = a0();
            } else {
                this.b0 = Y(iK == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.b0);
                this.Y = 0;
                int[] iArr2 = this.f0;
                int i4 = this.d0 - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        }
        this.Y = 11;
        double d = Double.parseDouble(this.b0);
        int i5 = (int) d;
        if (i5 != d) {
            throw new NumberFormatException("Expected an int but was " + this.b0 + K());
        }
        this.b0 = null;
        this.Y = 0;
        int[] iArr3 = this.f0;
        int i6 = this.d0 - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public long U() throws IOException {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 15) {
            this.Y = 0;
            int[] iArr = this.f0;
            int i = this.d0 - 1;
            iArr[i] = iArr[i] + 1;
            return this.Z;
        }
        if (iK == 16) {
            this.b0 = new String(this.T, this.U, this.a0);
            this.U += this.a0;
        } else {
            if (iK != 8 && iK != 9 && iK != 10) {
                throw new IllegalStateException("Expected a long but was " + b0() + K());
            }
            if (iK == 10) {
                this.b0 = a0();
            } else {
                this.b0 = Y(iK == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.b0);
                this.Y = 0;
                int[] iArr2 = this.f0;
                int i2 = this.d0 - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException unused) {
            }
        }
        this.Y = 11;
        double d = Double.parseDouble(this.b0);
        long j2 = (long) d;
        if (j2 != d) {
            throw new NumberFormatException("Expected a long but was " + this.b0 + K());
        }
        this.b0 = null;
        this.Y = 0;
        int[] iArr3 = this.f0;
        int i3 = this.d0 - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String V() {
        String strY;
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 14) {
            strY = a0();
        } else if (iK == 12) {
            strY = Y('\'');
        } else {
            if (iK != 13) {
                throw new IllegalStateException("Expected a name but was " + b0() + K());
            }
            strY = Y('\"');
        }
        this.Y = 0;
        this.e0[this.d0 - 1] = strY;
        return strY;
    }

    public final int W(boolean z) throws IOException {
        int i = this.U;
        int i2 = this.V;
        while (true) {
            if (i == i2) {
                this.U = i;
                if (!r(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + K());
                }
                i = this.U;
                i2 = this.V;
            }
            int i3 = i + 1;
            char[] cArr = this.T;
            char c = cArr[i];
            if (c == '\n') {
                this.W++;
                this.X = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.U = i3;
                    if (i3 == i2) {
                        this.U = i;
                        boolean zR = r(2);
                        this.U++;
                        if (!zR) {
                        }
                        return c;
                    }
                    f();
                    int i4 = this.U;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.U = i4 + 1;
                        while (true) {
                            if (this.U + 2 > this.V && !r(2)) {
                                i0("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.U;
                            if (cArr[i5] != '\n') {
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= 2) {
                                        i = this.U + 2;
                                        i2 = this.V;
                                        break;
                                    }
                                    if (cArr[this.U + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                    i6++;
                                }
                            } else {
                                this.W++;
                                this.X = i5 + 1;
                            }
                            this.U++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.U = i4 + 1;
                        f0();
                        i = this.U;
                        i2 = this.V;
                    }
                } else {
                    if (c != '#') {
                        this.U = i3;
                        return c;
                    }
                    this.U = i3;
                    f();
                    f0();
                    i = this.U;
                    i2 = this.V;
                }
            }
            i = i3;
        }
    }

    public void X() {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 7) {
            throw new IllegalStateException("Expected null but was " + b0() + K());
        }
        this.Y = 0;
        int[] iArr = this.f0;
        int i = this.d0 - 1;
        iArr[i] = iArr[i] + 1;
    }

    public final String Y(char c) throws u72 {
        int i;
        char[] cArr;
        StringBuilder sb = null;
        do {
            int i2 = this.U;
            int i3 = this.V;
            while (true) {
                int i4 = i3;
                i = i2;
                while (true) {
                    cArr = this.T;
                    if (i2 < i4) {
                        int i5 = i2 + 1;
                        char c2 = cArr[i2];
                        if (c2 == c) {
                            this.U = i5;
                            int i6 = (i5 - i) - 1;
                            if (sb == null) {
                                return new String(cArr, i, i6);
                            }
                            sb.append(cArr, i, i6);
                            return sb.toString();
                        }
                        if (c2 == '\\') {
                            this.U = i5;
                            int i7 = i5 - i;
                            int i8 = i7 - 1;
                            if (sb == null) {
                                sb = new StringBuilder(Math.max(i7 * 2, 16));
                            }
                            sb.append(cArr, i, i8);
                            sb.append(d0());
                            i2 = this.U;
                            i3 = this.V;
                        } else {
                            if (c2 == '\n') {
                                this.W++;
                                this.X = i5;
                            }
                            i2 = i5;
                        }
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder(Math.max((i2 - i) * 2, 16));
            }
            sb.append(cArr, i, i2 - i);
            this.U = i2;
        } while (r(1));
        i0("Unterminated string");
        throw null;
    }

    public String Z() {
        String str;
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 10) {
            str = a0();
        } else if (iK == 8) {
            str = Y('\'');
        } else if (iK == 9) {
            str = Y('\"');
        } else if (iK == 11) {
            str = this.b0;
            this.b0 = null;
        } else if (iK == 15) {
            str = Long.toString(this.Z);
        } else {
            if (iK != 16) {
                throw new IllegalStateException("Expected a string but was " + b0() + K());
            }
            str = new String(this.T, this.U, this.a0);
            this.U += this.a0;
        }
        this.Y = 0;
        int[] iArr = this.f0;
        int i = this.d0 - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public void a() {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 3) {
            c0(1);
            this.f0[this.d0 - 1] = 0;
            this.Y = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + b0() + K());
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    public final String a0() throws u72 {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            int i2 = 0;
            while (true) {
                int i3 = this.U;
                int i4 = i3 + i2;
                int i5 = this.V;
                char[] cArr = this.T;
                if (i4 < i5) {
                    char c = cArr[i3 + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        f();
                    }
                    i = i2;
                } else if (i2 >= cArr.length) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(cArr, this.U, i2);
                    this.U += i2;
                    if (!r(1)) {
                    }
                } else if (!r(i2 + 1)) {
                    i = i2;
                }
                if (sb == null) {
                    string = new String(cArr, this.U, i);
                } else {
                    sb.append(cArr, this.U, i);
                    string = sb.toString();
                }
                this.U += i;
                return string;
            }
        }
    }

    public kz1 b0() {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        switch (iK) {
            case 1:
                return kz1.T;
            case 2:
                return kz1.U;
            case 3:
                return kz1.R;
            case 4:
                return kz1.S;
            case 5:
            case 6:
                return kz1.Y;
            case 7:
                return kz1.Z;
            case 8:
            case 9:
            case 10:
            case 11:
                return kz1.W;
            case 12:
            case 13:
            case 14:
                return kz1.V;
            case 15:
            case 16:
                return kz1.X;
            case 17:
                return kz1.a0;
            default:
                throw new AssertionError();
        }
    }

    public final void c0(int i) {
        int i2 = this.d0;
        int[] iArr = this.c0;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.c0 = Arrays.copyOf(iArr, i3);
            this.f0 = Arrays.copyOf(this.f0, i3);
            this.e0 = (String[]) Arrays.copyOf(this.e0, i3);
        }
        int[] iArr2 = this.c0;
        int i4 = this.d0;
        this.d0 = i4 + 1;
        iArr2[i4] = i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.Y = 0;
        this.c0[0] = 8;
        this.d0 = 1;
        this.R.close();
    }

    public void d() {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK == 1) {
            c0(3);
            this.Y = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + b0() + K());
        }
    }

    public final char d0() throws u72 {
        int i;
        if (this.U == this.V && !r(1)) {
            i0("Unterminated escape sequence");
            throw null;
        }
        int i2 = this.U;
        int i3 = i2 + 1;
        this.U = i3;
        char[] cArr = this.T;
        char c = cArr[i2];
        if (c == '\n') {
            this.W++;
            this.X = i3;
            return c;
        }
        if (c == '\"' || c == '\'' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            i0("Invalid escape sequence");
            throw null;
        }
        if (i2 + 5 > this.V && !r(4)) {
            i0("Unterminated escape sequence");
            throw null;
        }
        int i4 = this.U;
        int i5 = i4 + 4;
        char c2 = 0;
        while (i4 < i5) {
            char c3 = cArr[i4];
            char c4 = (char) (c2 << 4);
            if (c3 >= '0' && c3 <= '9') {
                i = c3 - '0';
            } else if (c3 >= 'a' && c3 <= 'f') {
                i = c3 - 'W';
            } else {
                if (c3 < 'A' || c3 > 'F') {
                    throw new NumberFormatException("\\u".concat(new String(cArr, this.U, 4)));
                }
                i = c3 - '7';
            }
            c2 = (char) (i + c4);
            i4++;
        }
        this.U += 4;
        return c2;
    }

    public final void e0(char c) throws u72 {
        do {
            int i = this.U;
            int i2 = this.V;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.T[i];
                if (c2 == c) {
                    this.U = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.U = i3;
                    d0();
                    i = this.U;
                    i2 = this.V;
                } else {
                    if (c2 == '\n') {
                        this.W++;
                        this.X = i3;
                    }
                    i = i3;
                }
            }
            this.U = i;
        } while (r(1));
        i0("Unterminated string");
        throw null;
    }

    public final void f() throws u72 {
        if (this.S) {
            return;
        }
        i0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public final void f0() {
        char c;
        do {
            if (this.U >= this.V && !r(1)) {
                return;
            }
            int i = this.U;
            int i2 = i + 1;
            this.U = i2;
            c = this.T[i];
            if (c == '\n') {
                this.W++;
                this.X = i2;
                return;
            }
        } while (c != '\r');
    }

    public final void g0() throws u72 {
        do {
            int i = 0;
            while (true) {
                int i2 = this.U;
                if (i2 + i < this.V) {
                    char c = this.T[i2 + i];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        f();
                    }
                    this.U += i;
                    return;
                }
                this.U = i2 + i;
            }
        } while (r(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void h0() throws IOException {
        int i = 0;
        do {
            int iK = this.Y;
            if (iK == 0) {
                iK = k();
            }
            switch (iK) {
                case 1:
                    c0(3);
                    i++;
                    this.Y = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.e0[this.d0 - 1] = null;
                    }
                    this.d0--;
                    i--;
                    this.Y = 0;
                    break;
                case 3:
                    c0(1);
                    i++;
                    this.Y = 0;
                    break;
                case 4:
                    this.d0--;
                    i--;
                    this.Y = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.Y = 0;
                    break;
                case 8:
                    e0('\'');
                    this.Y = 0;
                    break;
                case 9:
                    e0('\"');
                    this.Y = 0;
                    break;
                case 10:
                    g0();
                    this.Y = 0;
                    break;
                case 12:
                    e0('\'');
                    if (i == 0) {
                        this.e0[this.d0 - 1] = "<skipped>";
                    }
                    this.Y = 0;
                    break;
                case 13:
                    e0('\"');
                    if (i == 0) {
                        this.e0[this.d0 - 1] = "<skipped>";
                    }
                    this.Y = 0;
                    break;
                case 14:
                    g0();
                    if (i == 0) {
                        this.e0[this.d0 - 1] = "<skipped>";
                    }
                    this.Y = 0;
                    break;
                case 16:
                    this.U += this.a0;
                    this.Y = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.f0;
        int i2 = this.d0 - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    public final void i0(String str) throws u72 {
        throw new u72(str + K());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0146  */
    /* JADX WARN: Code duplicated, block: B:108:0x0162  */
    /* JADX WARN: Code duplicated, block: B:110:0x016a  */
    /* JADX WARN: Code duplicated, block: B:115:0x017f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x0180  */
    /* JADX WARN: Code duplicated, block: B:119:0x0192  */
    /* JADX WARN: Code duplicated, block: B:122:0x0198  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01a9 A[PHI: r4 r14
  0x01a9: PHI (r4v10 int) = (r4v9 int), (r4v15 int) binds: [B:118:0x0190, B:125:0x01a3] A[DONT_GENERATE, DONT_INLINE]
  0x01a9: PHI (r14v3 int) = (r14v2 int), (r14v4 int) binds: [B:118:0x0190, B:125:0x01a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:130:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:168:0x0214  */
    /* JADX WARN: Code duplicated, block: B:169:0x0216  */
    /* JADX WARN: Code duplicated, block: B:181:0x0237 A[DONT_INVERT, PHI: r13
  0x0237: PHI (r13v20 int) = (r13v19 int), (r13v21 int) binds: [B:167:0x0212, B:173:0x021f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:182:0x0239  */
    /* JADX WARN: Code duplicated, block: B:195:0x0256  */
    /* JADX WARN: Code duplicated, block: B:197:0x0259  */
    /* JADX WARN: Code duplicated, block: B:200:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x0267 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:205:0x0268  */
    /* JADX WARN: Code duplicated, block: B:207:0x0272  */
    /* JADX WARN: Code duplicated, block: B:209:0x0278  */
    /* JADX WARN: Code duplicated, block: B:211:0x027e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0281 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:214:0x0283  */
    /* JADX WARN: Code duplicated, block: B:216:0x0287  */
    /* JADX WARN: Code duplicated, block: B:226:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:228:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:269:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0136  */
    /* JADX WARN: Code duplicated, block: B:97:0x013d  */
    public final int k() throws IOException {
        int iW;
        int i;
        int iW2;
        char c;
        String str;
        String str2;
        int i2;
        int length;
        int i3;
        char c2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        char c3;
        int i8;
        int i9;
        int[] iArr = this.c0;
        int i10 = this.d0 - 1;
        int i11 = iArr[i10];
        char[] cArr = this.T;
        if (i11 == 1) {
            iArr[i10] = 2;
        } else if (i11 == 2) {
            int iW3 = W(true);
            if (iW3 != 44) {
                if (iW3 != 59) {
                    if (iW3 == 93) {
                        this.Y = 4;
                        return 4;
                    }
                    i0("Unterminated array");
                    throw null;
                }
                f();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10] = 4;
                if (i11 == 5 && (iW = W(true)) != 44) {
                    if (iW != 59) {
                        if (iW == 125) {
                            this.Y = 2;
                            return 2;
                        }
                        i0("Unterminated object");
                        throw null;
                    }
                    f();
                }
                int iW4 = W(true);
                if (iW4 == 34) {
                    this.Y = 13;
                    return 13;
                }
                if (iW4 == 39) {
                    f();
                    this.Y = 12;
                    return 12;
                }
                if (iW4 == 125) {
                    if (i11 != 5) {
                        this.Y = 2;
                        return 2;
                    }
                    i0("Expected name");
                    throw null;
                }
                f();
                this.U--;
                if (J((char) iW4)) {
                    this.Y = 14;
                    return 14;
                }
                i0("Expected name");
                throw null;
            }
            if (i11 != 4) {
                if (i11 == 6) {
                    if (this.S) {
                        W(true);
                        int i12 = this.U;
                        this.U = i12 - 1;
                        if (i12 + 4 <= this.V || r(5)) {
                            int i13 = this.U;
                            if (cArr[i13] == ')' && cArr[i13 + 1] == ']' && cArr[i13 + 2] == '}' && cArr[i13 + 3] == '\'' && cArr[i13 + 4] == '\n') {
                                this.U = i13 + 5;
                            }
                        }
                    }
                    this.c0[this.d0 - 1] = 7;
                } else if (i11 == 7) {
                    i = 0;
                    if (W(false) == -1) {
                        this.Y = 17;
                        return 17;
                    }
                    f();
                    this.U--;
                } else {
                    i = 0;
                    if (i11 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iW2 = W(true);
                if (iW2 != 34) {
                    this.Y = 9;
                    return 9;
                }
                if (iW2 != 39) {
                    f();
                    this.Y = 8;
                    return 8;
                }
                if (iW2 != 44 && iW2 != 59) {
                    if (iW2 != 91) {
                        this.Y = 3;
                        return 3;
                    }
                    if (iW2 != 93) {
                        if (iW2 != 123) {
                            this.Y = 1;
                            return 1;
                        }
                        int i14 = this.U - 1;
                        this.U = i14;
                        c = cArr[i14];
                        if (c != 't' || c == 'T') {
                            str = "true";
                            str2 = "TRUE";
                            i2 = 5;
                        } else {
                            if (c != 'f' && c != 'F') {
                                if (c != 'n' && c != 'N') {
                                    i2 = i;
                                    break;
                                }
                                str = "null";
                                str2 = "NULL";
                                i2 = 7;
                                if (i2 != 0) {
                                    return i2;
                                }
                                int i15 = this.U;
                                i4 = this.V;
                                i5 = i;
                                i6 = i5;
                                int i16 = i6;
                                i7 = i15;
                                z = true;
                                long j = 0;
                                while (true) {
                                    if (i7 + i6 != i4) {
                                        c3 = cArr[i7 + i6];
                                        if (c3 != '+') {
                                            if (c3 != 'E' || c3 == 'e') {
                                                if (i5 != 2 || i5 == 4) {
                                                    i5 = 5;
                                                    i6++;
                                                }
                                            } else if (c3 == '-') {
                                                if (i5 == 0) {
                                                    i5 = 1;
                                                    i16 = 1;
                                                } else {
                                                    if (i5 != 5) {
                                                    }
                                                    i5 = 6;
                                                }
                                                i6++;
                                            } else if (c3 != '.') {
                                                if (c3 >= '0' && c3 <= '9') {
                                                    if (i5 == 1 || i5 == 0) {
                                                        j = -(c3 - '0');
                                                        i5 = 2;
                                                    } else if (i5 == 2) {
                                                        if (j != 0) {
                                                            long j2 = (10 * j) - ((long) (c3 - '0'));
                                                            z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                                            j = j2;
                                                        }
                                                    } else if (i5 == 3) {
                                                        i5 = 4;
                                                    } else if (i5 == 5 || i5 == 6) {
                                                        i5 = 7;
                                                    }
                                                    i6++;
                                                } else if (!J(c3)) {
                                                    i9 = 2;
                                                    if (i5 != 2) {
                                                        if (i5 != i9 || i5 == 4 || i5 == 7) {
                                                            this.a0 = i6;
                                                            i8 = 16;
                                                            this.Y = 16;
                                                        }
                                                    } else if (z || ((j == Long.MIN_VALUE && i16 == 0) || (j == 0 && i16 != 0))) {
                                                        i9 = 2;
                                                        if (i5 != i9) {
                                                        }
                                                        this.a0 = i6;
                                                        i8 = 16;
                                                        this.Y = 16;
                                                    } else {
                                                        if (i16 == 0) {
                                                            j = -j;
                                                        }
                                                        this.Z = j;
                                                        this.U += i6;
                                                        i8 = 15;
                                                        this.Y = 15;
                                                    }
                                                }
                                            } else if (i5 == 2) {
                                                i5 = 3;
                                                i6++;
                                            }
                                            if (i8 != 0) {
                                                return i8;
                                            }
                                            if (J(cArr[this.U])) {
                                                i0("Expected value");
                                                throw null;
                                            }
                                            f();
                                            this.Y = 10;
                                            return 10;
                                        }
                                        if (i5 != 5) {
                                        }
                                        i5 = 6;
                                        i6++;
                                    } else if (i6 != cArr.length) {
                                        if (r(i6 + 1)) {
                                            i7 = this.U;
                                            i4 = this.V;
                                            c3 = cArr[i7 + i6];
                                            if (c3 != '+') {
                                                if (c3 != 'E') {
                                                    if (i5 != 2) {
                                                    }
                                                    i5 = 5;
                                                    i6++;
                                                } else {
                                                    if (i5 != 2) {
                                                    }
                                                    i5 = 5;
                                                    i6++;
                                                }
                                                if (i8 != 0) {
                                                    return i8;
                                                }
                                                if (J(cArr[this.U])) {
                                                    i0("Expected value");
                                                    throw null;
                                                }
                                                f();
                                                this.Y = 10;
                                                return 10;
                                            }
                                            if (i5 != 5) {
                                            }
                                            i5 = 6;
                                            i6++;
                                        }
                                        i9 = 2;
                                        if (i5 != 2) {
                                            if (i5 != i9) {
                                            }
                                            this.a0 = i6;
                                            i8 = 16;
                                            this.Y = 16;
                                        } else {
                                            if (z) {
                                            }
                                            i9 = 2;
                                            if (i5 != i9) {
                                            }
                                            this.a0 = i6;
                                            i8 = 16;
                                            this.Y = 16;
                                        }
                                        if (i8 != 0) {
                                            return i8;
                                        }
                                        if (J(cArr[this.U])) {
                                            i0("Expected value");
                                            throw null;
                                        }
                                        f();
                                        this.Y = 10;
                                        return 10;
                                    }
                                    i8 = 0;
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (J(cArr[this.U])) {
                                        i0("Expected value");
                                        throw null;
                                    }
                                    f();
                                    this.Y = 10;
                                    return 10;
                                }
                            }
                            str = "false";
                            str2 = "FALSE";
                            i2 = 6;
                        }
                        length = str.length();
                        i3 = 1;
                        while (true) {
                            if (i3 >= length) {
                                if ((this.U + length < this.V && !r(length + 1)) || !J(cArr[this.U + length])) {
                                    this.U += length;
                                    this.Y = i2;
                                    break;
                                }
                                break;
                            }
                            if ((this.U + i3 >= this.V || r(i3 + 1)) && ((c2 = cArr[this.U + i3]) == str.charAt(i3) || c2 == str2.charAt(i3))) {
                            }
                            i2 = i;
                            break;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        int i17 = this.U;
                        i4 = this.V;
                        i5 = i;
                        i6 = i5;
                        int i18 = i6;
                        i7 = i17;
                        z = true;
                        long j3 = 0;
                        while (true) {
                            if (i7 + i6 != i4) {
                                c3 = cArr[i7 + i6];
                                if (c3 != '+') {
                                    if (c3 != 'E') {
                                        if (i5 != 2) {
                                        }
                                        i5 = 5;
                                        i6++;
                                    } else {
                                        if (i5 != 2) {
                                        }
                                        i5 = 5;
                                        i6++;
                                    }
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (J(cArr[this.U])) {
                                        i0("Expected value");
                                        throw null;
                                    }
                                    f();
                                    this.Y = 10;
                                    return 10;
                                }
                                if (i5 != 5) {
                                }
                                i5 = 6;
                                i6++;
                            } else if (i6 != cArr.length) {
                                if (r(i6 + 1)) {
                                    i7 = this.U;
                                    i4 = this.V;
                                    c3 = cArr[i7 + i6];
                                    if (c3 != '+') {
                                        if (c3 != 'E') {
                                            if (i5 != 2) {
                                            }
                                            i5 = 5;
                                            i6++;
                                        } else {
                                            if (i5 != 2) {
                                            }
                                            i5 = 5;
                                            i6++;
                                        }
                                        if (i8 != 0) {
                                            return i8;
                                        }
                                        if (J(cArr[this.U])) {
                                            i0("Expected value");
                                            throw null;
                                        }
                                        f();
                                        this.Y = 10;
                                        return 10;
                                    }
                                    if (i5 != 5) {
                                    }
                                    i5 = 6;
                                    i6++;
                                }
                                i9 = 2;
                                if (i5 != 2) {
                                    if (i5 != i9) {
                                    }
                                    this.a0 = i6;
                                    i8 = 16;
                                    this.Y = 16;
                                } else {
                                    if (z) {
                                    }
                                    i9 = 2;
                                    if (i5 != i9) {
                                    }
                                    this.a0 = i6;
                                    i8 = 16;
                                    this.Y = 16;
                                }
                                if (i8 != 0) {
                                    return i8;
                                }
                                if (J(cArr[this.U])) {
                                    i0("Expected value");
                                    throw null;
                                }
                                f();
                                this.Y = 10;
                                return 10;
                            }
                            i8 = 0;
                            if (i8 != 0) {
                                return i8;
                            }
                            if (J(cArr[this.U])) {
                                i0("Expected value");
                                throw null;
                            }
                            f();
                            this.Y = 10;
                            return 10;
                        }
                    }
                    if (i11 == 1) {
                        this.Y = 4;
                        return 4;
                    }
                }
                if (i11 == 1 && i11 != 2) {
                    i0("Unexpected value");
                    throw null;
                }
                f();
                this.U--;
                this.Y = 7;
                return 7;
            }
            iArr[i10] = 5;
            int iW5 = W(true);
            if (iW5 != 58) {
                if (iW5 != 61) {
                    i0("Expected ':'");
                    throw null;
                }
                f();
                if (this.U < this.V || r(1)) {
                    int i19 = this.U;
                    if (cArr[i19] == '>') {
                        this.U = i19 + 1;
                    }
                }
            }
        }
        i = 0;
        iW2 = W(true);
        if (iW2 != 34) {
            this.Y = 9;
            return 9;
        }
        if (iW2 != 39) {
            f();
            this.Y = 8;
            return 8;
        }
        if (iW2 != 44) {
            if (iW2 != 91) {
                this.Y = 3;
                return 3;
            }
            if (iW2 != 93) {
                if (iW2 != 123) {
                    this.Y = 1;
                    return 1;
                }
                int i110 = this.U - 1;
                this.U = i110;
                c = cArr[i110];
                if (c != 't') {
                    str = "true";
                    str2 = "TRUE";
                    i2 = 5;
                    length = str.length();
                    i3 = 1;
                    while (true) {
                        if (i3 >= length) {
                            if (this.U + length < this.V) {
                            }
                            this.U += length;
                            this.Y = i2;
                            break;
                        }
                        i3 = this.U + i3 >= this.V ? i3 + 1 : i3 + 1;
                    }
                    if (i2 != 0) {
                        return i2;
                    }
                    int i111 = this.U;
                    i4 = this.V;
                    i5 = i;
                    i6 = i5;
                    int i112 = i6;
                    i7 = i111;
                    z = true;
                    long j4 = 0;
                    while (true) {
                        if (i7 + i6 != i4) {
                            c3 = cArr[i7 + i6];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                } else {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                }
                                if (i8 != 0) {
                                    return i8;
                                }
                                if (J(cArr[this.U])) {
                                    i0("Expected value");
                                    throw null;
                                }
                                f();
                                this.Y = 10;
                                return 10;
                            }
                            if (i5 != 5) {
                            }
                            i5 = 6;
                            i6++;
                        } else if (i6 != cArr.length) {
                            if (r(i6 + 1)) {
                                i7 = this.U;
                                i4 = this.V;
                                c3 = cArr[i7 + i6];
                                if (c3 != '+') {
                                    if (c3 != 'E') {
                                        if (i5 != 2) {
                                        }
                                        i5 = 5;
                                        i6++;
                                    } else {
                                        if (i5 != 2) {
                                        }
                                        i5 = 5;
                                        i6++;
                                    }
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (J(cArr[this.U])) {
                                        i0("Expected value");
                                        throw null;
                                    }
                                    f();
                                    this.Y = 10;
                                    return 10;
                                }
                                if (i5 != 5) {
                                }
                                i5 = 6;
                                i6++;
                            }
                            i9 = 2;
                            if (i5 != 2) {
                                if (i5 != i9) {
                                }
                                this.a0 = i6;
                                i8 = 16;
                                this.Y = 16;
                            } else {
                                if (z) {
                                }
                                i9 = 2;
                                if (i5 != i9) {
                                }
                                this.a0 = i6;
                                i8 = 16;
                                this.Y = 16;
                            }
                            if (i8 != 0) {
                                return i8;
                            }
                            if (J(cArr[this.U])) {
                                i0("Expected value");
                                throw null;
                            }
                            f();
                            this.Y = 10;
                            return 10;
                        }
                        i8 = 0;
                        if (i8 != 0) {
                            return i8;
                        }
                        if (J(cArr[this.U])) {
                            i0("Expected value");
                            throw null;
                        }
                        f();
                        this.Y = 10;
                        return 10;
                    }
                }
                str = "true";
                str2 = "TRUE";
                i2 = 5;
                length = str.length();
                i3 = 1;
                while (true) {
                    if (i3 >= length) {
                        if (this.U + length < this.V) {
                        }
                        this.U += length;
                        this.Y = i2;
                        break;
                    }
                    if (this.U + i3 >= this.V) {
                    }
                }
                if (i2 != 0) {
                    return i2;
                }
                int i113 = this.U;
                i4 = this.V;
                i5 = i;
                i6 = i5;
                int i114 = i6;
                i7 = i113;
                z = true;
                long j5 = 0;
                while (true) {
                    if (i7 + i6 != i4) {
                        c3 = cArr[i7 + i6];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (i5 != 2) {
                                }
                                i5 = 5;
                                i6++;
                            } else {
                                if (i5 != 2) {
                                }
                                i5 = 5;
                                i6++;
                            }
                            if (i8 != 0) {
                                return i8;
                            }
                            if (J(cArr[this.U])) {
                                i0("Expected value");
                                throw null;
                            }
                            f();
                            this.Y = 10;
                            return 10;
                        }
                        if (i5 != 5) {
                        }
                        i5 = 6;
                        i6++;
                    } else if (i6 != cArr.length) {
                        if (r(i6 + 1)) {
                            i7 = this.U;
                            i4 = this.V;
                            c3 = cArr[i7 + i6];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                } else {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                }
                                if (i8 != 0) {
                                    return i8;
                                }
                                if (J(cArr[this.U])) {
                                    i0("Expected value");
                                    throw null;
                                }
                                f();
                                this.Y = 10;
                                return 10;
                            }
                            if (i5 != 5) {
                            }
                            i5 = 6;
                            i6++;
                        }
                        i9 = 2;
                        if (i5 != 2) {
                            if (i5 != i9) {
                            }
                            this.a0 = i6;
                            i8 = 16;
                            this.Y = 16;
                        } else {
                            if (z) {
                            }
                            i9 = 2;
                            if (i5 != i9) {
                            }
                            this.a0 = i6;
                            i8 = 16;
                            this.Y = 16;
                        }
                        if (i8 != 0) {
                            return i8;
                        }
                        if (J(cArr[this.U])) {
                            i0("Expected value");
                            throw null;
                        }
                        f();
                        this.Y = 10;
                        return 10;
                    }
                    i8 = 0;
                    if (i8 != 0) {
                        return i8;
                    }
                    if (J(cArr[this.U])) {
                        i0("Expected value");
                        throw null;
                    }
                    f();
                    this.Y = 10;
                    return 10;
                }
                i2 = i;
                if (i2 != 0) {
                    return i2;
                }
                int i115 = this.U;
                i4 = this.V;
                i5 = i;
                i6 = i5;
                int i116 = i6;
                i7 = i115;
                z = true;
                long j6 = 0;
                while (true) {
                    if (i7 + i6 != i4) {
                        c3 = cArr[i7 + i6];
                        if (c3 != '+') {
                            if (c3 != 'E') {
                                if (i5 != 2) {
                                }
                                i5 = 5;
                                i6++;
                            } else {
                                if (i5 != 2) {
                                }
                                i5 = 5;
                                i6++;
                            }
                            if (i8 != 0) {
                                return i8;
                            }
                            if (J(cArr[this.U])) {
                                i0("Expected value");
                                throw null;
                            }
                            f();
                            this.Y = 10;
                            return 10;
                        }
                        if (i5 != 5) {
                        }
                        i5 = 6;
                        i6++;
                    } else if (i6 != cArr.length) {
                        if (r(i6 + 1)) {
                            i7 = this.U;
                            i4 = this.V;
                            c3 = cArr[i7 + i6];
                            if (c3 != '+') {
                                if (c3 != 'E') {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                } else {
                                    if (i5 != 2) {
                                    }
                                    i5 = 5;
                                    i6++;
                                }
                                if (i8 != 0) {
                                    return i8;
                                }
                                if (J(cArr[this.U])) {
                                    i0("Expected value");
                                    throw null;
                                }
                                f();
                                this.Y = 10;
                                return 10;
                            }
                            if (i5 != 5) {
                            }
                            i5 = 6;
                            i6++;
                        }
                        i9 = 2;
                        if (i5 != 2) {
                            if (i5 != i9) {
                            }
                            this.a0 = i6;
                            i8 = 16;
                            this.Y = 16;
                        } else {
                            if (z) {
                            }
                            i9 = 2;
                            if (i5 != i9) {
                            }
                            this.a0 = i6;
                            i8 = 16;
                            this.Y = 16;
                        }
                        if (i8 != 0) {
                            return i8;
                        }
                        if (J(cArr[this.U])) {
                            i0("Expected value");
                            throw null;
                        }
                        f();
                        this.Y = 10;
                        return 10;
                    }
                    i8 = 0;
                    if (i8 != 0) {
                        return i8;
                    }
                    if (J(cArr[this.U])) {
                        i0("Expected value");
                        throw null;
                    }
                    f();
                    this.Y = 10;
                    return 10;
                }
            }
            if (i11 == 1) {
                this.Y = 4;
                return 4;
            }
        }
        if (i11 == 1) {
        }
        f();
        this.U--;
        this.Y = 7;
        return 7;
    }

    public void n() {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + b0() + K());
        }
        int i = this.d0;
        this.d0 = i - 1;
        int[] iArr = this.f0;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.Y = 0;
    }

    public void q() {
        int iK = this.Y;
        if (iK == 0) {
            iK = k();
        }
        if (iK != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + b0() + K());
        }
        int i = this.d0;
        int i2 = i - 1;
        this.d0 = i2;
        this.e0[i2] = null;
        int[] iArr = this.f0;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.Y = 0;
    }

    public final boolean r(int i) throws IOException {
        int i2;
        int i3;
        int i4 = this.X;
        int i5 = this.U;
        this.X = i4 - i5;
        int i6 = this.V;
        char[] cArr = this.T;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.V = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.V = 0;
        }
        this.U = 0;
        do {
            int i8 = this.V;
            int i9 = this.R.read(cArr, i8, cArr.length - i8);
            if (i9 == -1) {
                return false;
            }
            i2 = this.V + i9;
            this.V = i2;
            if (this.W == 0 && (i3 = this.X) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.U++;
                this.X = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public String toString() {
        return getClass().getSimpleName() + K();
    }

    public String v() {
        return z(false);
    }

    public final String z(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.d0;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.c0[i];
            if (i3 == 1 || i3 == 2) {
                int i4 = this.f0[i];
                if (z && i4 > 0 && i == i2 - 1) {
                    i4--;
                }
                sb.append('[');
                sb.append(i4);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.e0[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }
}
