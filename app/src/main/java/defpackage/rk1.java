package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rk1 {
    public ArrayList a;

    public rk1(List list) {
        this.a = new ArrayList(list);
    }

    public static String k(rk1 rk1Var) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = rk1Var.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(((qe3) obj).getClass().getSimpleName());
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) " | ");
            }
        }
        return sb.toString();
    }

    public void a(String str, String str2) {
        xv1.f(str, "name");
        xv1.f(str2, "value");
        zc6.a(str);
        zc6.b(str2, str);
        c(str, str2);
    }

    public void b(String str) {
        int iG = c24.G(str, ':', 1, 4);
        if (iG != -1) {
            String strSubstring = str.substring(0, iG);
            xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strSubstring2 = str.substring(iG + 1);
            xv1.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
            c(strSubstring, strSubstring2);
            return;
        }
        if (str.charAt(0) != ':') {
            c("", str);
            return;
        }
        String strSubstring3 = str.substring(1);
        xv1.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
        c("", strSubstring3);
    }

    public void c(String str, String str2) {
        xv1.f(str, "name");
        xv1.f(str2, "value");
        ArrayList arrayList = this.a;
        arrayList.add(str);
        arrayList.add(c24.p0(str2).toString());
    }

    public void d(String str, String str2) {
        xv1.f(str, "name");
        xv1.f(str2, "value");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                throw new IllegalArgumentException(kw4.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str).toString());
            }
        }
        c(str, str2);
    }

    public sk1 e() {
        return new sk1((String[]) this.a.toArray(new String[0]));
    }

    public jf2 f() {
        if (this.a == null) {
            return jf2.c;
        }
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("controlCategories", this.a);
        return new jf2(bundle, this.a);
    }

    public boolean g(Class cls) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (cls.isAssignableFrom(((qe3) obj).getClass())) {
                return true;
            }
        }
        return false;
    }

    public qe3 h(Class cls) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qe3 qe3Var = (qe3) obj;
            if (qe3Var.getClass() == cls) {
                return qe3Var;
            }
        }
        return null;
    }

    public String i(String str) {
        xv1.f(str, "name");
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 2;
        int iB = a36.b(size, 0, -2);
        if (iB > size) {
            return null;
        }
        while (!str.equalsIgnoreCase((String) arrayList.get(size))) {
            if (size == iB) {
                return null;
            }
            size -= 2;
        }
        return (String) arrayList.get(size + 1);
    }

    public void j(String str) {
        ArrayList arrayList = this.a;
        xv1.f(str, "name");
        int i = 0;
        while (i < arrayList.size()) {
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public rk1() {
        this.a = new ArrayList(20);
    }

    public rk1(ArrayList arrayList) {
        this.a = arrayList;
    }
}
