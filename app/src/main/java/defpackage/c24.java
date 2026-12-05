package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c24 extends k24 {
    public static String A(int i, String str) {
        xv1.f(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested character count ", i, " is less than zero.").toString());
        }
        int length = str.length() - i;
        if (length < 0) {
            length = 0;
        }
        return m0(length, str);
    }

    public static boolean B(CharSequence charSequence, CharSequence charSequence2) {
        xv1.f(charSequence, "<this>");
        xv1.f(charSequence2, "suffix");
        return ((charSequence instanceof String) && (charSequence2 instanceof String)) ? k24.m((String) charSequence, (String) charSequence2, false) : R(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), false);
    }

    public static Character C(String str) {
        if (str.length() == 0) {
            return null;
        }
        return Character.valueOf(str.charAt(0));
    }

    public static int D(CharSequence charSequence) {
        xv1.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int E(CharSequence charSequence, String str, int i, boolean z) {
        xv1.f(charSequence, "<this>");
        xv1.f(str, "string");
        return (z || !(charSequence instanceof String)) ? F(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int F(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        kv1 kv1Var;
        if (z2) {
            int iD = D(charSequence);
            if (i > iD) {
                i = iD;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            kv1Var = new kv1(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            kv1Var = new mv1(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = kv1Var.T;
        int i4 = kv1Var.S;
        int i5 = kv1Var.R;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (R(charSequence4, 0, charSequence3, i5, charSequence2.length(), z5)) {
                        return i5;
                    }
                    if (i5 != i4) {
                        i5 += i3;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    }
                }
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            int i6 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (k24.o(0, i6, str.length(), str, (String) charSequence, z6)) {
                    return i6;
                }
                if (i6 != i4) {
                    i6 += i3;
                    z = z6;
                }
            }
        }
        return -1;
    }

    public static int G(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        xv1.f(charSequence, "<this>");
        return !(charSequence instanceof String) ? I(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int H(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return E(charSequence, str, i, z);
    }

    public static final int I(CharSequence charSequence, char[] cArr, int i, boolean z) {
        xv1.f(charSequence, "<this>");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i);
        }
        if (i < 0) {
            i = 0;
        }
        int iD = D(charSequence);
        if (i > iD) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (p66.c(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == iD) {
                return -1;
            }
            i++;
        }
    }

    public static boolean J(CharSequence charSequence) {
        xv1.f(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!p66.d(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int K(int i, String str, String str2) {
        int iD = (i & 2) != 0 ? D(str) : 0;
        xv1.f(str, "<this>");
        xv1.f(str2, "string");
        return str.lastIndexOf(str2, iD);
    }

    public static int L(String str, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = D(str);
        }
        xv1.f(str, "<this>");
        return str.lastIndexOf(c, i);
    }

    public static xj4 M(CharSequence charSequence) {
        xv1.f(charSequence, "<this>");
        return as3.k(Q(charSequence, new String[]{"\r\n", "\n", "\r"}, 0), new y(charSequence, 17));
    }

    public static List N(CharSequence charSequence) {
        xv1.f(charSequence, "<this>");
        return as3.o(M(charSequence));
    }

    public static String O(int i, String str) {
        CharSequence charSequenceSubSequence;
        xv1.f(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Desired length ", i, " is less than zero."));
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static char P(CharSequence charSequence) {
        y1 y1Var = of3.R;
        xv1.f(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        return charSequence.charAt(of3.R.c(charSequence.length()));
    }

    public static lt0 Q(CharSequence charSequence, String[] strArr, int i) {
        W(i);
        return new lt0(charSequence, i, new nb0(yg.n(strArr), 2));
    }

    public static final boolean R(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        xv1.f(charSequence, "<this>");
        xv1.f(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!p66.c(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String S(String str, String str2) {
        xv1.f(str, "<this>");
        xv1.f(str2, "prefix");
        if (!b0(str2, str)) {
            return str;
        }
        String strSubstring = str.substring(str2.length());
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String T(String str, String str2) {
        xv1.f(str, "<this>");
        xv1.f(str2, "suffix");
        if (!B(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - str2.length());
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String U(String str, String str2) {
        xv1.f(str, "<this>");
        if (str.length() < str2.length() + str2.length() || !b0(str2, str) || !B(str, str2)) {
            return str;
        }
        String strSubstring = str.substring(str2.length(), str.length() - str2.length());
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final StringBuilder V(CharSequence charSequence, int i, int i2, String str) {
        xv1.f(charSequence, "<this>");
        xv1.f(str, "replacement");
        if (i2 >= i) {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence, 0, i);
            sb.append((CharSequence) str);
            sb.append(charSequence, i2, charSequence.length());
            return sb;
        }
        throw new IndexOutOfBoundsException("End index (" + i2 + ") is less than start index (" + i + ").");
    }

    public static final void W(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(cd2.l(i, "Limit must be non-negative, but was ").toString());
        }
    }

    public static StringBuilder X(String str) {
        xv1.f(str, "<this>");
        StringBuilder sbReverse = new StringBuilder((CharSequence) str).reverse();
        xv1.e(sbReverse, "reverse(...)");
        return sbReverse;
    }

    public static final List Y(String str, CharSequence charSequence, int i) {
        W(i);
        int iE = E(charSequence, str, 0, false);
        if (iE == -1 || i == 1) {
            return v66.p(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iE).toString());
            length = str.length() + iE;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            iE = E(charSequence, str, length, false);
        } while (iE != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List Z(CharSequence charSequence, char[] cArr, int i) {
        int i2 = (i & 4) != 0 ? 0 : 2;
        xv1.f(charSequence, "<this>");
        if (cArr.length == 1) {
            return Y(String.valueOf(cArr[0]), charSequence, i2);
        }
        W(i2);
        eu1 eu1Var = new eu1(new lt0(charSequence, i2, new nb0(cArr, 1)));
        ArrayList arrayList = new ArrayList(kc0.B(eu1Var, 10));
        Iterator it = eu1Var.iterator();
        while (true) {
            kt0 kt0Var = (kt0) it;
            if (!kt0Var.hasNext()) {
                return arrayList;
            }
            arrayList.add(d0(charSequence, (mv1) kt0Var.next()));
        }
    }

    public static List a0(CharSequence charSequence, String[] strArr, int i, int i2) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        xv1.f(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return Y(str, charSequence, i);
            }
        }
        eu1 eu1Var = new eu1(Q(charSequence, strArr, i));
        ArrayList arrayList = new ArrayList(kc0.B(eu1Var, 10));
        Iterator it = eu1Var.iterator();
        while (true) {
            kt0 kt0Var = (kt0) it;
            if (!kt0Var.hasNext()) {
                return arrayList;
            }
            arrayList.add(d0(charSequence, (mv1) kt0Var.next()));
        }
    }

    public static boolean b0(CharSequence charSequence, String str) {
        xv1.f(str, "<this>");
        xv1.f(charSequence, "prefix");
        return charSequence instanceof String ? k24.u(str, (String) charSequence, false) : R(str, 0, charSequence, 0, charSequence.length(), false);
    }

    public static boolean c0(String str, char c) {
        return str.length() > 0 && p66.c(str.charAt(0), c, false);
    }

    public static final String d0(CharSequence charSequence, mv1 mv1Var) {
        xv1.f(charSequence, "<this>");
        xv1.f(mv1Var, "range");
        return charSequence.subSequence(mv1Var.R, mv1Var.S + 1).toString();
    }

    public static String e0(String str, char c, String str2) {
        xv1.f(str, "<this>");
        xv1.f(str2, "missingDelimiterValue");
        int iG = G(str, c, 0, 6);
        if (iG == -1) {
            return str2;
        }
        String strSubstring = str.substring(iG + 1, str.length());
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String f0(String str, String str2, String str3) {
        xv1.f(str, "<this>");
        xv1.f(str2, "delimiter");
        xv1.f(str3, "missingDelimiterValue");
        int iH = H(str, str2, 0, false, 6);
        if (iH == -1) {
            return str3;
        }
        String strSubstring = str.substring(str2.length() + iH, str.length());
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String g0(String str, char c) {
        xv1.f(str, "<this>");
        xv1.f(str, "missingDelimiterValue");
        int iL = L(str, c, 0, 6);
        if (iL == -1) {
            return str;
        }
        String strSubstring = str.substring(iL + 1, str.length());
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String h0(String str, String str2) {
        xv1.f(str, "<this>");
        xv1.f(str, "missingDelimiterValue");
        int iK = K(6, str, str2);
        if (iK == -1) {
            return str;
        }
        String strSubstring = str.substring(str2.length() + iK, str.length());
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String i0(String str, String str2, String str3) {
        xv1.f(str, "<this>");
        xv1.f(str3, "missingDelimiterValue");
        int iH = H(str, str2, 0, false, 6);
        if (iH == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iH);
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String j0(String str, char c) {
        xv1.f(str, "<this>");
        xv1.f(str, "missingDelimiterValue");
        int iG = G(str, c, 0, 6);
        if (iG == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iG);
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String k0(String str, char c, String str2) {
        xv1.f(str, "<this>");
        xv1.f(str2, "missingDelimiterValue");
        int iL = L(str, c, 0, 6);
        if (iL == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iL);
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String l0(String str, String str2) {
        xv1.f(str, "<this>");
        xv1.f(str2, "delimiter");
        xv1.f(str, "missingDelimiterValue");
        int iK = K(6, str, str2);
        if (iK == -1) {
            return str;
        }
        String strSubstring = str.substring(0, iK);
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String m0(int i, String str) {
        xv1.f(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested character count ", i, " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String strSubstring = str.substring(0, i);
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String n0(int i, String str) {
        xv1.f(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested character count ", i, " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String strSubstring = str.substring(length - i);
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static ArrayList o0(String str) {
        xv1.f(str, "<this>");
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            arrayList.add(Character.valueOf(str.charAt(i)));
        }
        return arrayList;
    }

    public static CharSequence p0(CharSequence charSequence) {
        xv1.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zD = p66.d(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zD) {
                    break;
                }
                length--;
            } else if (zD) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String q0(String str, char... cArr) {
        xv1.f(str, "<this>");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zP = yg.p(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zP) {
                    break;
                }
                length--;
            } else if (zP) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static CharSequence r0(String str) {
        xv1.f(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!p66.d(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    public static String s0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        xv1.f(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            if (!yg.p(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence t0(String str) {
        xv1.f(str, "<this>");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!p66.d(str.charAt(i))) {
                return str.subSequence(i, str.length());
            }
        }
        return "";
    }

    public static String u0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        xv1.f(str, "<this>");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!yg.p(cArr, str.charAt(i))) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    public static ArrayList v(int i, String str) {
        xv1.f(str, "<this>");
        a76.a(i, i);
        int length = str.length();
        int i2 = 0;
        ArrayList arrayList = new ArrayList((length / i) + (length % i == 0 ? 0 : 1));
        while (i2 >= 0 && i2 < length) {
            int i3 = i2 + i;
            CharSequence charSequenceSubSequence = str.subSequence(i2, (i3 < 0 || i3 > length) ? length : i3);
            xv1.f(charSequenceSubSequence, TranslateLanguage.ITALIAN);
            arrayList.add(charSequenceSubSequence.toString());
            i2 = i3;
        }
        return arrayList;
    }

    public static boolean w(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        xv1.f(charSequence, "<this>");
        xv1.f(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (H(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (F(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean x(CharSequence charSequence, char c) {
        xv1.f(charSequence, "<this>");
        return G(charSequence, c, 0, 2) >= 0;
    }

    public static String z(int i, String str) {
        xv1.f(str, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(t00.o("Requested character count ", i, " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        String strSubstring = str.substring(i);
        xv1.e(strSubstring, "substring(...)");
        return strSubstring;
    }
}
