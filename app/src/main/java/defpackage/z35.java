package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z35 {
    public static final Pattern c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    public static final Pattern d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    public final jx2 a = new jx2();
    public final StringBuilder b = new StringBuilder();

    public static String a(jx2 jx2Var, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int i = jx2Var.b;
        int i2 = jx2Var.c;
        while (i < i2 && !z) {
            char c2 = (char) jx2Var.a[i];
            if ((c2 < 'A' || c2 > 'Z') && ((c2 < 'a' || c2 > 'z') && !((c2 >= '0' && c2 <= '9') || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_'))) {
                z = true;
            } else {
                i++;
                sb.append(c2);
            }
        }
        jx2Var.H(i - jx2Var.b);
        return sb.toString();
    }

    public static String b(jx2 jx2Var, StringBuilder sb) {
        c(jx2Var);
        if (jx2Var.a() == 0) {
            return null;
        }
        String strA = a(jx2Var, sb);
        if (!"".equals(strA)) {
            return strA;
        }
        return "" + ((char) jx2Var.u());
    }

    public static void c(jx2 jx2Var) {
        while (true) {
            for (boolean z = true; jx2Var.a() > 0 && z; z = false) {
                int i = jx2Var.b;
                byte[] bArr = jx2Var.a;
                byte b = bArr[i];
                char c2 = (char) b;
                if (c2 == '\t' || c2 == '\n' || c2 == '\f' || c2 == '\r' || c2 == ' ') {
                    jx2Var.H(1);
                } else {
                    int i2 = jx2Var.c;
                    int i3 = i + 2;
                    if (i3 <= i2) {
                        int i4 = i + 1;
                        if (b == 47 && bArr[i4] == 42) {
                            while (true) {
                                int i5 = i3 + 1;
                                if (i5 >= i2) {
                                    break;
                                }
                                if (((char) bArr[i3]) == '*' && ((char) bArr[i5]) == '/') {
                                    i3 += 2;
                                    i2 = i3;
                                } else {
                                    i3 = i5;
                                }
                            }
                            jx2Var.H(i2 - jx2Var.b);
                        }
                    }
                }
            }
            return;
        }
    }
}
