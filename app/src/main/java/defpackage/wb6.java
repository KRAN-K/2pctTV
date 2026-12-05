package defpackage;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class wb6 {
    public final /* synthetic */ int R = 1;

    public static int[] c(String str) {
        int iIndexOf;
        int[] iArr = new int[4];
        if (TextUtils.isEmpty(str)) {
            iArr[0] = -1;
            return iArr;
        }
        int length = str.length();
        int iIndexOf2 = str.indexOf(35);
        if (iIndexOf2 != -1) {
            length = iIndexOf2;
        }
        int iIndexOf3 = str.indexOf(63);
        if (iIndexOf3 == -1 || iIndexOf3 > length) {
            iIndexOf3 = length;
        }
        int iIndexOf4 = str.indexOf(47);
        if (iIndexOf4 == -1 || iIndexOf4 > iIndexOf3) {
            iIndexOf4 = iIndexOf3;
        }
        int iIndexOf5 = str.indexOf(58);
        if (iIndexOf5 > iIndexOf4) {
            iIndexOf5 = -1;
        }
        int i = iIndexOf5 + 2;
        if (i < iIndexOf3 && str.charAt(iIndexOf5 + 1) == '/' && str.charAt(i) == '/') {
            iIndexOf = str.indexOf(47, iIndexOf5 + 3);
            if (iIndexOf == -1 || iIndexOf > iIndexOf3) {
                iIndexOf = iIndexOf3;
            }
        } else {
            iIndexOf = iIndexOf5 + 1;
        }
        iArr[0] = iIndexOf5;
        iArr[1] = iIndexOf;
        iArr[2] = iIndexOf3;
        iArr[3] = length;
        return iArr;
    }

    public static String d(StringBuilder sb, int i, int i2) {
        int i3;
        int iLastIndexOf;
        if (i >= i2) {
            return sb.toString();
        }
        if (sb.charAt(i) == '/') {
            i++;
        }
        int i4 = i;
        int i5 = i4;
        while (i4 <= i2) {
            if (i4 == i2) {
                i3 = i4;
            } else if (sb.charAt(i4) == '/') {
                i3 = i4 + 1;
            } else {
                i4++;
            }
            int i6 = i5 + 1;
            if (i4 == i6 && sb.charAt(i5) == '.') {
                sb.delete(i5, i3);
                i2 -= i3 - i5;
            } else {
                if (i4 == i5 + 2 && sb.charAt(i5) == '.' && sb.charAt(i6) == '.') {
                    iLastIndexOf = sb.lastIndexOf("/", i5 - 2) + 1;
                    int i7 = iLastIndexOf > i ? iLastIndexOf : i;
                    sb.delete(i7, i3);
                    i2 -= i3 - i7;
                } else {
                    iLastIndexOf = i4 + 1;
                }
                i5 = iLastIndexOf;
            }
            i4 = i5;
        }
        return sb.toString();
    }

    public static String f(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        int[] iArrC = c(str2);
        if (iArrC[0] != -1) {
            sb.append(str2);
            d(sb, iArrC[1], iArrC[2]);
            return sb.toString();
        }
        int[] iArrC2 = c(str);
        if (iArrC[3] == 0) {
            sb.append((CharSequence) str, 0, iArrC2[3]);
            sb.append(str2);
            return sb.toString();
        }
        if (iArrC[2] == 0) {
            sb.append((CharSequence) str, 0, iArrC2[2]);
            sb.append(str2);
            return sb.toString();
        }
        int i = iArrC[1];
        if (i != 0) {
            int i2 = iArrC2[0] + 1;
            sb.append((CharSequence) str, 0, i2);
            sb.append(str2);
            return d(sb, iArrC[1] + i2, i2 + iArrC[2]);
        }
        if (str2.charAt(i) == '/') {
            sb.append((CharSequence) str, 0, iArrC2[1]);
            sb.append(str2);
            int i3 = iArrC2[1];
            return d(sb, i3, iArrC[2] + i3);
        }
        int i4 = iArrC2[0] + 2;
        int i5 = iArrC2[1];
        if (i4 >= i5 || i5 != iArrC2[2]) {
            int iLastIndexOf = str.lastIndexOf(47, iArrC2[2] - 1);
            int i6 = iLastIndexOf == -1 ? iArrC2[1] : iLastIndexOf + 1;
            sb.append((CharSequence) str, 0, i6);
            sb.append(str2);
            return d(sb, iArrC2[1], i6 + iArrC[2]);
        }
        sb.append((CharSequence) str, 0, i5);
        sb.append('/');
        sb.append(str2);
        int i7 = iArrC2[1];
        return d(sb, i7, iArrC[2] + i7 + 1);
    }

    public static Uri h(String str, String str2) {
        return Uri.parse(f(str, str2));
    }

    public abstract Object b();

    public String toString() {
        switch (this.R) {
            case 1:
                return b().toString();
            default:
                return super.toString();
        }
    }
}
