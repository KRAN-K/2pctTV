package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k24 extends j24 {
    public static boolean m(String str, String str2, boolean z) {
        xv1.f(str, "<this>");
        xv1.f(str2, "suffix");
        return !z ? str.endsWith(str2) : o(str.length() - str2.length(), 0, str2.length(), str, str2, true);
    }

    public static boolean n(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static boolean o(int i, int i2, int i3, String str, String str2, boolean z) {
        xv1.f(str, "<this>");
        xv1.f(str2, "other");
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static String p(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = str.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(str.length() * i);
        if (1 <= i) {
            while (true) {
                sb.append((CharSequence) str);
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        String string = sb.toString();
        xv1.c(string);
        return string;
    }

    public static String q(String str, String str2, String str3, boolean z) {
        xv1.f(str, "<this>");
        xv1.f(str2, "oldValue");
        int i = 0;
        int iE = c24.E(str, str2, 0, z);
        if (iE < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iE);
            sb.append(str3);
            i = iE + length;
            if (iE >= str.length()) {
                break;
            }
            iE = c24.E(str, str2, iE + i2, z);
        } while (iE > 0);
        sb.append((CharSequence) str, i, str.length());
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public static String r(String str, char c, char c2) {
        xv1.f(str, "<this>");
        String strReplace = str.replace(c, c2);
        xv1.e(strReplace, "replace(...)");
        return strReplace;
    }

    public static String s(String str, String str2, String str3) {
        xv1.f(str, "<this>");
        xv1.f(str3, "newValue");
        int iH = c24.H(str, str2, 0, false, 2);
        return iH < 0 ? str : c24.V(str, iH, str2.length() + iH, str3).toString();
    }

    public static boolean t(String str, int i, String str2, boolean z) {
        xv1.f(str, "<this>");
        return !z ? str.startsWith(str2, i) : o(i, 0, str2.length(), str, str2, z);
    }

    public static boolean u(String str, String str2, boolean z) {
        xv1.f(str, "<this>");
        xv1.f(str2, "prefix");
        return !z ? str.startsWith(str2) : o(0, 0, str2.length(), str, str2, z);
    }
}
