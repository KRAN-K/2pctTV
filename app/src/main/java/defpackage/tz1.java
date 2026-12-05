package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class tz1 implements Closeable, Flushable {
    public static final Pattern Z = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] a0 = new String[128];
    public static final String[] b0;
    public final Writer R;
    public int[] S;
    public int T;
    public final String U;
    public boolean V;
    public boolean W;
    public String X;
    public boolean Y;

    static {
        for (int i = 0; i <= 31; i++) {
            a0[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = a0;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        b0 = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public tz1(Writer writer) {
        int[] iArr = new int[32];
        this.S = iArr;
        this.T = 0;
        if (iArr.length == 0) {
            this.S = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.S;
        int i = this.T;
        this.T = i + 1;
        iArr2[i] = 6;
        this.U = ":";
        this.Y = true;
        Objects.requireNonNull(writer, "out == null");
        this.R = writer;
    }

    public final int E() {
        int i = this.T;
        if (i != 0) {
            return this.S[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void G(String str) throws IOException {
        String str2;
        String[] strArr = this.W ? b0 : a0;
        Writer writer = this.R;
        writer.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        writer.write(str, i, i2 - i);
                    }
                    writer.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    writer.write(str, i, i2 - i);
                }
                writer.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            writer.write(str, i, length - i);
        }
        writer.write(34);
    }

    public void J(double d) throws IOException {
        V();
        if (this.V || !(Double.isNaN(d) || Double.isInfinite(d))) {
            a();
            this.R.append((CharSequence) Double.toString(d));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
    }

    public void K(long j) throws IOException {
        V();
        a();
        this.R.write(Long.toString(j));
    }

    public void L(Boolean bool) throws IOException {
        if (bool == null) {
            z();
            return;
        }
        V();
        a();
        this.R.write(bool.booleanValue() ? "true" : "false");
    }

    public void Q(Number number) throws IOException {
        if (number == null) {
            z();
            return;
        }
        V();
        String string = number.toString();
        if (!string.equals("-Infinity") && !string.equals("Infinity") && !string.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Double.class && cls != Float.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class && !Z.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        } else if (!this.V) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
        }
        a();
        this.R.append((CharSequence) string);
    }

    public void T(String str) throws IOException {
        if (str == null) {
            z();
            return;
        }
        V();
        a();
        G(str);
    }

    public void U(boolean z) throws IOException {
        V();
        a();
        this.R.write(z ? "true" : "false");
    }

    public final void V() throws IOException {
        if (this.X != null) {
            int iE = E();
            if (iE == 5) {
                this.R.write(44);
            } else if (iE != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            v();
            this.S[this.T - 1] = 4;
            G(this.X);
            this.X = null;
        }
    }

    public final void a() throws IOException {
        int iE = E();
        if (iE == 1) {
            this.S[this.T - 1] = 2;
            v();
            return;
        }
        Writer writer = this.R;
        if (iE == 2) {
            writer.append(',');
            v();
        } else {
            if (iE == 4) {
                writer.append((CharSequence) this.U);
                this.S[this.T - 1] = 5;
                return;
            }
            if (iE != 6) {
                if (iE != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.V) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.S[this.T - 1] = 7;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.R.close();
        int i = this.T;
        if (i > 1 || (i == 1 && this.S[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.T = 0;
    }

    public void d() throws IOException {
        V();
        a();
        int i = this.T;
        int[] iArr = this.S;
        if (i == iArr.length) {
            this.S = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.S;
        int i2 = this.T;
        this.T = i2 + 1;
        iArr2[i2] = 1;
        this.R.write(91);
    }

    public void f() throws IOException {
        V();
        a();
        int i = this.T;
        int[] iArr = this.S;
        if (i == iArr.length) {
            this.S = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.S;
        int i2 = this.T;
        this.T = i2 + 1;
        iArr2[i2] = 3;
        this.R.write(123);
    }

    public void flush() throws IOException {
        if (this.T == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.R.flush();
    }

    public final void k(int i, int i2, char c) throws IOException {
        int iE = E();
        if (iE != i2 && iE != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.X != null) {
            throw new IllegalStateException("Dangling name: " + this.X);
        }
        this.T--;
        if (iE == i2) {
            v();
        }
        this.R.write(c);
    }

    public void n() throws IOException {
        k(1, 2, ']');
    }

    public void q() throws IOException {
        k(3, 5, '}');
    }

    public void r(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.X != null) {
            throw new IllegalStateException();
        }
        if (this.T == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.X = str;
    }

    public tz1 z() throws IOException {
        if (this.X != null) {
            if (!this.Y) {
                this.X = null;
                return this;
            }
            V();
        }
        a();
        this.R.write("null");
        return this;
    }

    public final void v() {
    }
}
