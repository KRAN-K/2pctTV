package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d24 {
    public static void a(StringBuilder sb, Object obj, df1 df1Var) {
        if (df1Var != null) {
            sb.append((CharSequence) df1Var.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) String.valueOf(obj));
        }
    }

    public static boolean b(Context context, int i, String str) {
        xv1.f(context, "ctx");
        xv1.f(str, "type");
        ArrayList arrayListC = c(context);
        if (!arrayListC.isEmpty()) {
            int size = arrayListC.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListC.get(i2);
                i2++;
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                if (tmdbMovie.getId() == i && xv1.a(tmdbMovie.getMediaType(), str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ArrayList c(Context context) {
        xv1.f(context, "ctx");
        d35 d35Var = d35.a;
        List listB = d35.b(context);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (hashSet.add(Integer.valueOf(((b35) obj).a))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            j93 j93Var = j93.a;
            if (j93.u0(context, ((b35) obj2).a) > 0.0f) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList2.isEmpty() && !j93.v(context).getBoolean("cw_progress_seen", false)) {
            j93.v(context).edit().putBoolean("cw_progress_seen", true).apply();
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        List listP0 = arrayList2;
        if (zIsEmpty) {
            listP0 = arrayList2;
            if (!j93.v(context).getBoolean("cw_progress_seen", false)) {
                listP0 = ic0.p0(arrayList, 20);
            }
        }
        List list = ix2.a;
        boolean zH = ix2.h(context);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listP0) {
            b35 b35Var = (b35) obj3;
            me4 me4Var = me4.a;
            int i3 = b35Var.a;
            if (!me4.P(i3, b35Var.b)) {
                if (zH) {
                    List list2 = ix2.a;
                    if (ix2.c(context, me4.m(i3), me4.w(i3))) {
                    }
                }
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj4 = arrayList3.get(i);
            i++;
            b35 b35Var2 = (b35) obj4;
            arrayList4.add(new TmdbMovie(b35Var2.a, b35Var2.c, b35Var2.d, b35Var2.e, "", b35Var2.f, b35Var2.h, b35Var2.b, null, 0, false, null, null, 7936, null));
        }
        return arrayList4;
    }

    public static void d(Context context, int i, String str) {
        xv1.f(context, "ctx");
        xv1.f(str, "type");
        if (!j93.v(context).getBoolean("cw_progress_seen", false)) {
            j93.v(context).edit().putBoolean("cw_progress_seen", true).apply();
        }
        j93 j93Var = j93.a;
        j93.p(context, i);
        d35 d35Var = d35.a;
        d35.g(context, i, str);
    }

    public static String e(String str) {
        xv1.f(str, "<this>");
        List listN = c24.N(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (!c24.J((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!p66.d(str2.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str2.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Integer num = (Integer) ic0.f0(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listN.size();
        int iU = jc0.u(listN);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listN) {
            int i3 = i + 1;
            if (i < 0) {
                jc0.A();
                throw null;
            }
            String str3 = (String) obj3;
            String strZ = ((i == 0 || i == iU) && c24.J(str3)) ? null : c24.z(iIntValue, str3);
            if (strZ != null) {
                arrayList3.add(strZ);
            }
            i = i3;
        }
        StringBuilder sb = new StringBuilder(length3);
        ic0.Y(arrayList3, sb, "\n", "", "", "...", null);
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public static String f(String str) {
        xv1.f(str, "<this>");
        if (c24.J("|")) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listN = c24.N(str);
        int length = str.length();
        listN.size();
        int iU = jc0.u(listN);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listN) {
            int i2 = i + 1;
            String strSubstring = null;
            if (i < 0) {
                jc0.A();
                throw null;
            }
            String str2 = (String) obj;
            if ((i != 0 && i != iU) || !c24.J(str2)) {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!p66.d(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 != -1 && k24.t(str2, i3, "|", false)) {
                    strSubstring = str2.substring("|".length() + i3);
                    xv1.e(strSubstring, "substring(...)");
                }
                if (strSubstring == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        ic0.Y(arrayList, sb, "\n", "", "", "...", null);
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }
}
