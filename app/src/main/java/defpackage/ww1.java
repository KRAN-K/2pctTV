package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ww1 {
    public long a;
    public boolean b;
    public long c;
    public long d;
    public char e;
    public final Reader f;
    public boolean g;
    public long h;
    public final im0 i;

    public ww1(StringReader stringReader, im0 im0Var) {
        this.i = im0Var;
        this.f = stringReader.markSupported() ? stringReader : new BufferedReader(stringReader);
        this.b = false;
        this.g = false;
        this.e = (char) 0;
        this.c = 0L;
        this.a = 1L;
        this.h = 0L;
        this.d = 1L;
    }

    public final void a() {
        if (!this.g) {
            long j = this.c;
            if (j > 0) {
                this.c = j - 1;
                char c = this.e;
                if (c == '\r' || c == '\n') {
                    this.d--;
                    this.a = this.h;
                } else {
                    long j2 = this.a;
                    if (j2 > 0) {
                        this.a = j2 - 1;
                    }
                }
                this.g = true;
                this.b = false;
                return;
            }
        }
        throw new sw1("Stepping back two steps is not supported");
    }

    public final char b() {
        int i;
        if (this.g) {
            this.g = false;
            i = this.e;
        } else {
            try {
                i = this.f.read();
            } catch (IOException e) {
                throw new sw1(e.getMessage(), e);
            }
        }
        if (i <= 0) {
            this.b = true;
            return (char) 0;
        }
        if (i > 0) {
            this.c++;
            if (i == 13) {
                this.d++;
                this.h = this.a;
                this.a = 0L;
            } else if (i == 10) {
                if (this.e != '\r') {
                    this.d++;
                    this.h = this.a;
                }
                this.a = 0L;
            } else {
                this.a++;
            }
        }
        char c = (char) i;
        this.e = c;
        return c;
    }

    public final char c() {
        char cB;
        do {
            cB = b();
            if (cB == 0) {
                break;
            }
        } while (cB <= ' ');
        return cB;
    }

    public final Object d(char c) {
        char cB;
        if (c != '\"' && c != '\'') {
            StringBuilder sb = new StringBuilder();
            while (c >= ' ' && ",:]}/\\\"[{;=#".indexOf(c) < 0) {
                sb.append(c);
                c = b();
            }
            if (!this.b) {
                a();
            }
            String strTrim = sb.toString().trim();
            if ("".equals(strTrim)) {
                throw f("Missing value");
            }
            Pattern pattern = tw1.b;
            if ("".equals(strTrim)) {
                return strTrim;
            }
            if ("true".equalsIgnoreCase(strTrim)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(strTrim)) {
                return Boolean.FALSE;
            }
            if ("null".equalsIgnoreCase(strTrim)) {
                return tw1.c;
            }
            char cCharAt = strTrim.charAt(0);
            if ((cCharAt < '0' || cCharAt > '9') && cCharAt != '-') {
                return strTrim;
            }
            try {
                return tw1.E(strTrim);
            } catch (Exception unused) {
                return strTrim;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            cB = b();
            if (cB == 0 || cB == '\n' || cB == '\r') {
                break;
            }
            if (cB == '\\') {
                char cB2 = b();
                if (cB2 == '\"' || cB2 == '\'' || cB2 == '/' || cB2 == '\\') {
                    sb2.append(cB2);
                } else if (cB2 == 'b') {
                    sb2.append('\b');
                } else if (cB2 == 'f') {
                    sb2.append('\f');
                } else if (cB2 == 'n') {
                    sb2.append('\n');
                } else if (cB2 == 'r') {
                    sb2.append('\r');
                } else if (cB2 == 't') {
                    sb2.append('\t');
                } else {
                    if (cB2 != 'u') {
                        throw f("Illegal escape. Escape sequence  \\" + cB2 + " is not valid.");
                    }
                    char[] cArr = new char[4];
                    for (int i = 0; i < 4; i++) {
                        cArr[i] = b();
                        if (this.b && !this.g) {
                            throw f("Substring bounds error");
                        }
                    }
                    String str = new String(cArr);
                    try {
                        sb2.append((char) Integer.parseInt(str, 16));
                    } catch (NumberFormatException e) {
                        throw new sw1(cd2.p("Illegal escape. \\u must be followed by a 4 digit hexadecimal number. \\", str, " is not valid.") + toString(), e);
                    }
                }
            } else {
                if (cB == c) {
                    return sb2.toString();
                }
                sb2.append(cB);
            }
        }
        throw f("Unterminated string. Character with int code " + ((int) cB) + " is not allowed within a quoted string.");
    }

    public final Object e() {
        char c = c();
        im0 im0Var = this.i;
        if (c == '[') {
            a();
            try {
                return new rw1(this, im0Var);
            } catch (StackOverflowError e) {
                throw new sw1("JSON Array or Object depth too large to process.", e);
            }
        }
        if (c != '{') {
            return d(c);
        }
        a();
        try {
            return new tw1(this, im0Var);
        } catch (StackOverflowError e2) {
            throw new sw1("JSON Array or Object depth too large to process.", e2);
        }
    }

    public final sw1 f(String str) {
        return new sw1(str + toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" at ");
        sb.append(this.c);
        sb.append(" [character ");
        sb.append(this.a);
        sb.append(" line ");
        return cd2.t(sb, this.d, "]");
    }

    public ww1(String str) {
        this(new StringReader(str), new im0(16));
    }

    public ww1(String str, im0 im0Var) {
        this(new StringReader(str), im0Var);
    }
}
