package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class t00 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14};

    public static /* synthetic */ String A(int i) {
        switch (i) {
            case 1:
                return "RELEASED";
            case 2:
                return "RELEASING";
            case 3:
                return "INITIALIZED";
            case 4:
                return "PENDING_OPEN";
            case 5:
                return "CLOSING";
            case 6:
                return "REOPENING_QUIRK";
            case 7:
                return "REOPENING";
            case 8:
                return "OPENING";
            case 9:
                return "OPENED";
            case 10:
                return "CONFIGURED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int B(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ String C(int i) {
        switch (i) {
            case 1:
                return "RELEASED";
            case 2:
                return "RELEASING";
            case 3:
                return "INITIALIZED";
            case 4:
                return "PENDING_OPEN";
            case 5:
                return "CLOSING";
            case 6:
                return "REOPENING_QUIRK";
            case 7:
                return "REOPENING";
            case 8:
                return "OPENING";
            case 9:
                return "OPENED";
            case 10:
                return "CONFIGURED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String D(int i) {
        switch (i) {
            case 1:
                return "UNINITIALIZED";
            case 2:
                return "INITIALIZED";
            case 3:
                return "GET_SURFACE";
            case 4:
                return "OPENING";
            case 5:
                return "OPENED";
            case 6:
                return "CLOSED";
            case 7:
                return "RELEASING";
            case 8:
                return "RELEASED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ int[] E(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static int b(double d, int i, int i2) {
        return (Double.hashCode(d) + i) * i2;
    }

    public static ia1 c(String str, String str2) {
        return mi3.c(new mi3(str), str2);
    }

    public static b92 d(Pattern pattern, String str, String str2, int i, String str3) {
        Matcher matcher = pattern.matcher(str);
        xv1.e(matcher, str2);
        return b56.a(matcher, i, str3);
    }

    public static ut2 e(DnsResolver dnsResolver, tt2 tt2Var, tt2 tt2Var2) {
        tt2Var.c(dnsResolver.getDoh());
        return new ut2(tt2Var2);
    }

    public static r74 f(String str) {
        r74 r74Var = new r74(21);
        r74Var.w(str);
        return r74Var;
    }

    public static r74 g(String str, String str2, String str3) {
        xv1.f(str, str2);
        r74 r74Var = new r74(21);
        r74Var.w(str3);
        return r74Var;
    }

    public static Object h(int i, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i);
    }

    public static Object i(r74 r74Var, Class cls, String str) {
        Object objB = r74Var.z().b(cls);
        xv1.e(objB, str);
        return objB;
    }

    public static Object j(JsoupConverterFactory.Companion companion, r74 r74Var, Class cls, String str) {
        r74Var.p(companion.create());
        Object objB = r74Var.z().b(cls);
        xv1.e(objB, str);
        return objB;
    }

    public static String k(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String l(int i, String str, String str2) {
        return i + str + str2;
    }

    public static String m(c11 c11Var, String str) {
        String strD0 = c11Var.d0();
        xv1.e(strD0, str);
        return c24.p0(strD0).toString();
    }

    public static String n(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.C());
        return sb.toString();
    }

    public static String o(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String p(String str, String str2) {
        return str + str2;
    }

    public static String q(String str, StringBuilder sb, boolean z) {
        sb.append(z);
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder r(String str, long j, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder s(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder t(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static ArrayList u(f11 f11Var, String str) {
        xv1.e(f11Var, str);
        return new ArrayList();
    }

    public static Map v(String str, String str2) {
        return q82.d(new qw2(str, str2));
    }

    public static Map w(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static Matcher x(String str, String str2, String str3, String str4) {
        Pattern patternCompile = Pattern.compile(str);
        xv1.e(patternCompile, str2);
        Matcher matcher = patternCompile.matcher(str3);
        xv1.e(matcher, str4);
        return matcher;
    }

    public static Matcher y(String str, String str2, String str3, String str4, String str5) {
        Pattern patternCompile = Pattern.compile(str);
        xv1.e(patternCompile, str2);
        xv1.f(str3, str4);
        return patternCompile.matcher(str5);
    }

    public static String z(String str, String str2) {
        return str + str2;
    }
}
