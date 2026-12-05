package defpackage;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g41 {
    public static final char[] a = {',', ';'};
    public static final HashMap b = new HashMap();
    public static final ArrayList c = new ArrayList(106);
    public static final e41 d = new e41(new r80(3), 0);
    public static final ThreadLocal e = new ThreadLocal();

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public static void a(Appendable appendable, f41 f41Var, int i) throws IOException {
        String str;
        int iBinarySearch = Arrays.binarySearch(f41Var.T, i);
        if (iBinarySearch >= 0) {
            String[] strArr = f41Var.U;
            if (iBinarySearch < strArr.length - 1) {
                int i2 = iBinarySearch + 1;
                if (f41Var.T[i2] == i) {
                    str = strArr[i2];
                } else {
                    str = strArr[iBinarySearch];
                }
            } else {
                str = strArr[iBinarySearch];
            }
        } else {
            str = "";
        }
        if ("".equals(str)) {
            appendable.append("&#x").append(Integer.toHexString(i)).append(';');
        } else {
            appendable.append('&').append(str).append(';');
        }
    }

    public static boolean b(int i, char c2, CharsetEncoder charsetEncoder) {
        int iB = t00.B(i);
        if (iB != 0) {
            if (iB != 1) {
                return charsetEncoder.canEncode(c2);
            }
            if (c2 >= 55296 && c2 < 57344) {
                return false;
            }
        } else if (c2 >= 128) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:89:0x0122  */
    /* JADX WARN: Code duplicated, block: B:90:0x0127  */
    /* JADX WARN: Code duplicated, block: B:92:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x013e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0145  */
    /* JADX WARN: Code duplicated, block: B:96:0x014e  */
    public static void c(Appendable appendable, String str, ax0 ax0Var, int i) throws IOException {
        int i2;
        char c2;
        char[] cArr;
        int chars;
        f41 f41Var = ax0Var.R;
        int i3 = ax0Var.W;
        Charset charset = ax0Var.S;
        String strName = charset.name();
        int i4 = 2;
        if (strName.equals("US-ASCII")) {
            i2 = 1;
        } else {
            i2 = strName.startsWith("UTF-") ? 2 : 3;
        }
        ThreadLocal threadLocal = e;
        CharsetEncoder charsetEncoderNewEncoder = (CharsetEncoder) threadLocal.get();
        if (charsetEncoderNewEncoder == null || !charsetEncoderNewEncoder.charset().equals(charset)) {
            charsetEncoderNewEncoder = charset.newEncoder();
            threadLocal.set(charsetEncoderNewEncoder);
        }
        int length = str.length();
        int iCharCount = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((i & 4) == 0) {
                c2 = (char) iCodePointAt;
                if (iCodePointAt < 65536) {
                    if (c2 != '\t' || c2 == '\n' || c2 == '\r') {
                        appendable.append(c2);
                    } else if (c2 != '\"') {
                        if (c2 != '<') {
                            if (c2 != '>') {
                                if (c2 != 160) {
                                    if (c2 == '&') {
                                        appendable.append("&amp;");
                                    } else if (c2 != '\'') {
                                        if (c2 < ' ' || !b(i2, c2, charsetEncoderNewEncoder)) {
                                            a(appendable, f41Var, iCodePointAt);
                                        } else {
                                            appendable.append(c2);
                                        }
                                    } else if ((i & 2) == 0 || (i & 1) == 0) {
                                        appendable.append('\'');
                                    } else if (f41Var == f41.xhtml) {
                                        appendable.append("&#x27;");
                                    } else {
                                        appendable.append("&apos;");
                                    }
                                } else if (f41Var != f41.xhtml) {
                                    appendable.append("&nbsp;");
                                } else {
                                    appendable.append("&#xa0;");
                                }
                            } else if ((i & 1) != 0) {
                                appendable.append("&gt;");
                            } else {
                                appendable.append(c2);
                            }
                        } else if ((i & 1) != 0 || f41Var == f41.xhtml || i3 == i4) {
                            appendable.append("&lt;");
                        } else {
                            appendable.append('<');
                        }
                    } else if ((i & 2) != 0) {
                        appendable.append("&quot;");
                    } else {
                        appendable.append(c2);
                    }
                } else if (b(i2, c2, charsetEncoderNewEncoder)) {
                    cArr = (char[]) d.get();
                    chars = Character.toChars(iCodePointAt, cArr, 0);
                    if (appendable instanceof StringBuilder) {
                        ((StringBuilder) appendable).append(cArr, 0, chars);
                    } else {
                        appendable.append(new String(cArr, 0, chars));
                    }
                } else {
                    a(appendable, f41Var, iCodePointAt);
                }
            } else if (!a24.f(iCodePointAt)) {
                if (z) {
                    appendable.append(' ');
                    z = false;
                }
                z2 = true;
                z3 = false;
                c2 = (char) iCodePointAt;
                if (iCodePointAt < 65536) {
                    if (c2 != '\t') {
                        appendable.append(c2);
                    } else {
                        appendable.append(c2);
                    }
                } else if (b(i2, c2, charsetEncoderNewEncoder)) {
                    cArr = (char[]) d.get();
                    chars = Character.toChars(iCodePointAt, cArr, 0);
                    if (appendable instanceof StringBuilder) {
                        ((StringBuilder) appendable).append(cArr, 0, chars);
                    } else {
                        appendable.append(new String(cArr, 0, chars));
                    }
                } else {
                    a(appendable, f41Var, iCodePointAt);
                }
            } else if (((i & 8) == 0 || z2) && !z3) {
                if ((i & 16) != 0) {
                    z = true;
                } else {
                    appendable.append(' ');
                    z3 = true;
                }
            }
            iCharCount += Character.charCount(iCodePointAt);
            i4 = 2;
        }
    }
}
