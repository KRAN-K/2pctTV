package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class kn0 {
    public static final Pattern a = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");
    public static final Charset b;
    public static final String c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        b = charsetForName;
        c = charsetForName.name();
        "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0122  */
    public static ah2 a(vj0 vj0Var, String str, String str2, mx2 mx2Var) throws IOException {
        String str3;
        g75 g75VarO;
        byte[] bArr = new byte[4];
        vj0Var.mark(4);
        vj0Var.read(bArr, 0, 4);
        vj0Var.reset();
        byte b2 = bArr[0];
        bx0 bx0Var = null;
        if ((b2 == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) || (b2 == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0)) {
            str3 = "UTF-32";
        } else if ((b2 == -2 && bArr[1] == -1) || (b2 == -1 && bArr[1] == -2)) {
            str3 = "UTF-16";
        } else if (b2 == -17 && bArr[1] == -69 && bArr[2] == -65) {
            vj0Var.read(bArr, 0, 3);
            str3 = "UTF-8";
        } else {
            str3 = null;
        }
        if (str3 != null) {
            str = str3;
        }
        Charset charsetForName = b;
        String str4 = c;
        if (str == null) {
            int i = vj0Var.S;
            vj0Var.T = (5120 - i) + vj0Var.T;
            vj0Var.S = 5120;
            vj0Var.mark(5120);
            vj0Var.W = false;
            try {
                try {
                    bx0 bx0VarG = mx2Var.R.g(new InputStreamReader(vj0Var, charsetForName), str2, mx2Var);
                    vj0Var.reset();
                    vj0Var.T = (i - vj0Var.S) + vj0Var.T;
                    vj0Var.S = i;
                    vj0Var.W = true;
                    f11 f11VarA0 = bx0VarG.a0("meta[http-equiv=content-type], meta[charset]");
                    int size = f11VarA0.size();
                    int i2 = 0;
                    String strH = null;
                    while (i2 < size) {
                        Object obj = f11VarA0.get(i2);
                        i2++;
                        c11 c11Var = (c11) obj;
                        if (c11Var.u("http-equiv")) {
                            String strH2 = c11Var.h("content");
                            if (strH2 == null) {
                                strH = null;
                            } else {
                                Matcher matcher = a.matcher(strH2);
                                if (matcher.find()) {
                                    strH = c(matcher.group(1).trim().replace("charset=", ""));
                                } else {
                                    strH = null;
                                }
                            }
                        }
                        if (strH == null && c11Var.u("charset")) {
                            strH = c11Var.h("charset");
                        }
                        if (strH != null) {
                            break;
                        }
                    }
                    if (strH == null && bx0VarG.W.size() > 0) {
                        rq2 rq2VarM = bx0VarG.m(0);
                        if (rq2VarM instanceof g75) {
                            g75VarO = (g75) rq2VarM;
                        } else if (rq2VarM instanceof qd0) {
                            qd0 qd0Var = (qd0) rq2VarM;
                            String strM = qd0Var.M();
                            if (strM.length() <= 1 || !(strM.startsWith("!") || strM.startsWith("?"))) {
                                g75VarO = null;
                            } else {
                                g75VarO = qd0Var.O();
                            }
                        } else {
                            g75VarO = null;
                        }
                        if (g75VarO != null && g75VarO.M().equalsIgnoreCase("xml")) {
                            strH = g75VarO.h("encoding");
                        }
                    }
                    String strC = c(strH);
                    if (strC != null && !strC.equalsIgnoreCase(str4)) {
                        str = strC.trim().replaceAll("[\"']", "");
                    } else if (vj0Var.R.V) {
                        vj0Var.close();
                        bx0Var = bx0VarG;
                    }
                } catch (UncheckedIOException e) {
                    throw e.getCause();
                }
            } catch (Throwable th) {
                vj0Var.W = true;
                throw th;
            }
        } else {
            qw4.g(str, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
        }
        if (str == null) {
            str = str4;
        }
        if (!str.equals(str4)) {
            charsetForName = Charset.forName(str);
        }
        ah2 ah2Var = new ah2();
        ah2Var.R = charsetForName;
        ah2Var.S = vj0Var;
        ah2Var.T = bx0Var;
        return ah2Var;
    }

    public static bx0 b(ah2 ah2Var, String str, mx2 mx2Var) throws IOException {
        bx0 bx0Var = (bx0) ah2Var.T;
        if (bx0Var != null) {
            return bx0Var;
        }
        vj0 vj0Var = (vj0) ah2Var.S;
        Charset charset = (Charset) ah2Var.R;
        InputStreamReader inputStreamReader = new InputStreamReader(vj0Var, charset);
        try {
            try {
                bx0 bx0VarG = mx2Var.R.g(inputStreamReader, str, mx2Var);
                bx0VarG.b0.S = charset;
                if (!charset.canEncode()) {
                    bx0VarG.f0(b);
                }
                inputStreamReader.close();
                return bx0VarG;
            } catch (UncheckedIOException e) {
                throw e.getCause();
            }
        } catch (Throwable th) {
            try {
                inputStreamReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String c(String str) {
        if (str != null && str.length() != 0) {
            String strReplaceAll = str.trim().replaceAll("[\"']", "");
            try {
                if (Charset.isSupported(strReplaceAll)) {
                    return strReplaceAll;
                }
                String upperCase = strReplaceAll.toUpperCase(Locale.ENGLISH);
                if (Charset.isSupported(upperCase)) {
                    return upperCase;
                }
            } catch (IllegalCharsetNameException unused) {
            }
        }
        return null;
    }
}
