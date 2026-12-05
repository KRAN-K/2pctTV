package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oa5 implements Closeable, Flushable {
    public static final Pattern X = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    public static final String[] Y = new String[128];
    public final StringWriter R;
    public int[] S;
    public int T;
    public final String U;
    public boolean V;
    public String W;

    static {
        for (int i = 0; i <= 31; i++) {
            Y[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = Y;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public oa5(StringWriter stringWriter) {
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
        this.R = stringWriter;
    }

    public final int a() {
        int i = this.T;
        if (i != 0) {
            return this.S[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.R.close();
        int i = this.T;
        if (i > 1 || (i == 1 && this.S[0] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.T = 0;
    }

    public final void d(int i, int i2, char c) throws IOException {
        int iA = a();
        if (iA != i2 && iA != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        String str = this.W;
        if (str != null) {
            throw new IllegalStateException("Dangling name: ".concat(str));
        }
        this.T--;
        this.R.write(c);
    }

    public final void f() throws IOException {
        int iA = a();
        if (iA == 1) {
            this.S[this.T - 1] = 2;
            return;
        }
        StringWriter stringWriter = this.R;
        if (iA == 2) {
            stringWriter.append(',');
            return;
        }
        if (iA == 4) {
            stringWriter.append((CharSequence) this.U);
            this.S[this.T - 1] = 5;
            return;
        }
        if (iA != 6) {
            if (iA != 7) {
                throw new IllegalStateException("Nesting problem.");
            }
            if (!this.V) {
                throw new IllegalStateException("JSON must have only one top-level value.");
            }
        }
        this.S[this.T - 1] = 7;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.T == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.R.flush();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    public final void k(String str) throws IOException {
        String str2;
        StringWriter stringWriter = this.R;
        stringWriter.write(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = Y[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        stringWriter.write(str, i, i2 - i);
                    }
                    stringWriter.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    stringWriter.write(str, i, i2 - i);
                }
                stringWriter.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            stringWriter.write(str, i, length - i);
        }
        stringWriter.write(34);
    }

    public final void n() throws IOException {
        if (this.W != null) {
            int iA = a();
            if (iA == 5) {
                this.R.write(44);
            } else if (iA != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            this.S[this.T - 1] = 4;
            k(this.W);
            this.W = null;
        }
    }
}
