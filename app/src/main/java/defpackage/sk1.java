package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sk1 implements Iterable, a02 {
    public final String[] R;

    public sk1(String[] strArr) {
        this.R = strArr;
    }

    public final String d(String str) {
        xv1.f(str, "name");
        String[] strArr = this.R;
        int length = strArr.length - 2;
        int iB = a36.b(length, 0, -2);
        if (iB > length) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[length])) {
            if (length == iB) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final String e(int i) {
        return this.R[i * 2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sk1) {
            return Arrays.equals(this.R, ((sk1) obj).R);
        }
        return false;
    }

    public final rk1 f() {
        rk1 rk1Var = new rk1();
        ArrayList arrayList = rk1Var.a;
        xv1.f(arrayList, "<this>");
        String[] strArr = this.R;
        xv1.f(strArr, "elements");
        arrayList.addAll(yg.n(strArr));
        return rk1Var;
    }

    public final TreeMap g() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        xv1.e(comparator, "CASE_INSENSITIVE_ORDER");
        TreeMap treeMap = new TreeMap(comparator);
        int size = size();
        for (int i = 0; i < size; i++) {
            String strE = e(i);
            Locale locale = Locale.US;
            String strJ = sc0.j(locale, "US", strE, locale, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(strJ);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(strJ, arrayList);
            }
            arrayList.add(h(i));
        }
        return treeMap;
    }

    public final String h(int i) {
        return this.R[(i * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.R);
    }

    public final List i(String str) {
        xv1.f(str, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(e(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(h(i));
            }
        }
        if (arrayList == null) {
            return j21.R;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        xv1.e(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        qw2[] qw2VarArr = new qw2[size];
        for (int i = 0; i < size; i++) {
            qw2VarArr[i] = new qw2(e(i), h(i));
        }
        return n26.g(qw2VarArr);
    }

    public final int size() {
        return this.R.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strE = e(i);
            String strH = h(i);
            sb.append(strE);
            sb.append(": ");
            if (kw4.p(strE)) {
                strH = "██";
            }
            sb.append(strH);
            sb.append("\n");
        }
        String string = sb.toString();
        xv1.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
