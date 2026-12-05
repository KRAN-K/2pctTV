package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fc4 {
    public static final fc4 a = new fc4();
    public static final Set b = cu3.i("the", "a", "an", "of", "and", "in", "on");
    public static final mi3 c = new mi3("\\p{Mn}+");
    public static final mi3 d = new mi3("[^a-z0-9\\s]");
    public static final mi3 e = new mi3("\\s+");

    public static String a(String str) {
        xv1.f(str, "s");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        String strNormalize = Normalizer.normalize(lowerCase, Normalizer.Form.NFD);
        xv1.e(strNormalize, "normalize(...)");
        return c24.p0(e.e(d.e(c.e(strNormalize, ""), " "), " ")).toString();
    }

    public static double b(String str, String str2) {
        xv1.f(str, "a");
        xv1.f(str2, "b");
        int iMax = Math.max(str.length(), str2.length());
        if (iMax == 0) {
            return 0.0d;
        }
        int length = 0;
        if (!str.equals(str2)) {
            if (str.length() == 0) {
                length = str2.length();
            } else if (str2.length() == 0) {
                length = str.length();
            } else {
                int length2 = str2.length() + 1;
                int[] iArr = new int[length2];
                for (int i = 0; i < length2; i++) {
                    iArr[i] = i;
                }
                int[] iArr2 = new int[str2.length() + 1];
                int length3 = str.length();
                if (1 <= length3) {
                    iArr = iArr2;
                    int[] iArr3 = iArr;
                    int i2 = 1;
                    while (true) {
                        iArr[0] = i2;
                        int length4 = str2.length();
                        if (1 <= length4) {
                            int i3 = 1;
                            while (true) {
                                int i4 = i3 - 1;
                                iArr[i3] = Math.min(iArr3[i3] + 1, Math.min(iArr[i4] + 1, iArr3[i4] + (str.charAt(i2 + (-1)) == str2.charAt(i4) ? 0 : 1)));
                                if (i3 == length4) {
                                    break;
                                }
                                i3++;
                            }
                        }
                        if (i2 == length3) {
                            break;
                        }
                        i2++;
                        int[] iArr4 = iArr;
                        iArr = iArr3;
                        iArr3 = iArr4;
                    }
                }
                length = iArr[str2.length()];
            }
        }
        return 1.0d - (((double) length) / ((double) iMax));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    public static double c(String str, String str2) {
        Set set;
        xv1.f(str, "qn");
        xv1.f(str2, "tn");
        double d2 = 0.0d;
        if (str.length() == 0 || str2.length() == 0) {
            return 0.0d;
        }
        double dB = b(str, str2);
        int i = 0;
        double dB2 = b(k24.q(str, " ", "", false), k24.q(str2, " ", "", false));
        boolean z = true;
        List listZ = c24.Z(str, new char[]{' '}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZ) {
            double d3 = d2;
            if (!c24.J((String) obj)) {
                arrayList.add(obj);
            }
            d2 = d3;
        }
        double d4 = d2;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            set = b;
            if (i2 >= size) {
                break;
            }
            int i3 = i;
            Object obj2 = arrayList.get(i2);
            i2++;
            if (!set.contains((String) obj2)) {
                arrayList2.add(obj2);
            }
            i = i3;
        }
        int i4 = i;
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2;
        }
        char[] cArr = new char[1];
        cArr[i4] = ' ';
        List listZ2 = c24.Z(str2, cArr, 6);
        ArrayList<String> arrayList3 = new ArrayList();
        for (Object obj3 : listZ2) {
            if (!c24.J((String) obj3)) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i5 = i4;
        while (i5 < size2) {
            Object obj4 = arrayList3.get(i5);
            i5++;
            boolean z2 = z;
            if (!set.contains((String) obj4)) {
                arrayList4.add(obj4);
            }
            z = z2;
        }
        boolean z3 = z;
        if (!arrayList4.isEmpty()) {
            arrayList3 = arrayList4;
        }
        if (arrayList.isEmpty() || arrayList3.isEmpty()) {
            return Math.max(dB, dB2);
        }
        HashSet hashSet = new HashSet();
        int size3 = arrayList.size();
        double length = d4;
        double length2 = length;
        int i6 = i4;
        while (i6 < size3) {
            Object obj5 = arrayList.get(i6);
            int i7 = i6 + 1;
            String str3 = (String) obj5;
            int i8 = -1;
            double d5 = d4;
            int i9 = i4;
            for (String str4 : arrayList3) {
                i9++;
                length = length;
                str3 = str3;
                double dMax = Math.max(b(str3, str4), b(d(str3), d(str4)));
                if (dMax > d5) {
                    d5 = dMax;
                    i8 = i9;
                }
            }
            String str5 = str3;
            double d6 = length;
            if (i8 >= 0 && d5 >= 0.6d) {
                hashSet.add(Integer.valueOf(i8));
            }
            length2 = (d5 * ((double) str5.length())) + length2;
            length = d6 + ((double) str5.length());
            i6 = i7;
        }
        double d7 = length;
        if (d7 != d4) {
            d4 = length2 / d7;
        }
        double size4 = ((double) hashSet.size()) / ((double) arrayList3.size());
        ?? r4 = i4;
        double dB3 = b(k24.q(d(str), " ", "", r4), k24.q(d(str2), " ", "", r4));
        double[] dArr = new double[3];
        dArr[r4] = dB2;
        dArr[z3 ? 1 : 0] = dB3;
        dArr[2] = ((size4 * 0.3d) + 0.7d) * d4;
        for (?? r5 = r4; r5 < 3; r5++) {
            dB = Math.max(dB, dArr[r5]);
        }
        return dB;
    }

    public static String d(String str) {
        xv1.f(str, "s");
        if (str.length() < 2) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (sb.length() == 0 || sb.charAt(sb.length() - 1) != cCharAt) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }
}
