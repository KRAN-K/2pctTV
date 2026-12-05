package defpackage;

import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class e76 {
    public static ne1 a(String str) throws ProtocolException {
        int i;
        String strSubstring;
        xv1.f(str, "statusLine");
        boolean zU = k24.u(str, "HTTP/1.", false);
        ed3 ed3Var = ed3.HTTP_1_0;
        if (zU) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                ed3Var = ed3.HTTP_1_1;
            }
        } else {
            if (!k24.u(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            String strSubstring2 = str.substring(i, i2);
            xv1.e(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            int i3 = Integer.parseInt(strSubstring2);
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i + 4);
                xv1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            }
            return new ne1(ed3Var, i3, strSubstring, 15);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static final Object b(Object obj) {
        return obj instanceof ie0 ? o56.a(((ie0) obj).a) : obj;
    }
}
