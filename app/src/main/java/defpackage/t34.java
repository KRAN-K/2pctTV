package defpackage;

import com.google.mlkit.common.MlKitException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t34 {
    public static final List a;
    public static final List b;
    public static final mi3 c;
    public static final mi3 d;
    public static final List e;
    public static final List f;

    static {
        qw2 qw2Var = new qw2("hdcam", 450);
        qw2 qw2Var2 = new qw2("cam", 450);
        qw2 qw2Var3 = new qw2("hdts", 380);
        qw2 qw2Var4 = new qw2("telesync", 350);
        qw2 qw2Var5 = new qw2("ts", 350);
        Integer numValueOf = Integer.valueOf(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        a = jc0.v(qw2Var, qw2Var2, qw2Var3, qw2Var4, qw2Var5, new qw2("telecine", numValueOf), new qw2("tc", numValueOf), new qw2("workprint", 260), new qw2("dvdscr", 200), new qw2("screener", 200), new qw2("scr", 200));
        b = jc0.v("web-dl", "webdl", "web", "webrip", "bluray", "blu-ray", "bdrip", "brrip", "amzn", "nf", "hmax", "dsnp", "atvp");
        c = new mi3("dvd[-. _]?rip|\\bdvd\\b|\\bxvid\\b|\\bdivx\\b|\\bcd ?[12]\\b|\\bvhs\\b|\\bdvd5\\b|\\bdvd9\\b");
        d = new mi3("blu[-. _]?ray|\\bbd ?rip\\b|\\bbr ?rip\\b|remux|\\b(720|1080|2160)p\\b|web[-. _]?(dl|rip)|\\bweb\\b|\\bamzn\\b|\\bnf\\b|dsnp|hmax|atvp|\\buhd\\b");
        e = jc0.v("-hi.", ".hi.", "[hi]", "(hi)", "sdh", "hearing impaired", "hearing-impaired", "forced");
        f = jc0.v("2160p", "1080p", "720p", "480p", "web-dl", "webrip", "web", "bluray", "bdrip", "hdtv", "dvdrip", "amzn", "nf", "hmax", "max", "dsnp", "atvp", "crav", "pcok", "stan", "x264", "x265", "h264", "h265", "hevc", "avc", "ddp5", "dts", "atmos");
    }

    public static boolean a(String str) {
        xv1.f(str, "text");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        String strR = k24.r(lowerCase, '_', ' ');
        return c.a(strR) && !d.a(strR);
    }

    public static boolean b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        return d.a(k24.r(lowerCase, '_', ' '));
    }

    public static List c(List list, s34 s34Var, df1 df1Var) {
        xv1.f(list, "items");
        return ic0.o0(new bh(df1Var, s34Var), list);
    }

    public static int d(r34 r34Var, s34 s34Var) {
        String str;
        Object next;
        int iIntValue;
        int i;
        xv1.f(r34Var, "meta");
        String str2 = r34Var.a;
        String str3 = r34Var.b;
        String str4 = r34Var.c;
        String strA0 = ic0.a0(yg.v(new String[]{str2, str3, str4}), " ", null, null, null, 62);
        Locale locale = Locale.ROOT;
        String lowerCase = strA0.toLowerCase(locale);
        xv1.e(lowerCase, "toLowerCase(...)");
        String str5 = r34Var.d;
        if (str5 == null) {
            str5 = "";
        }
        String lowerCase2 = str5.toLowerCase(locale);
        xv1.e(lowerCase2, "toLowerCase(...)");
        String str6 = lowerCase2 + " " + lowerCase;
        Iterator it = a.iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!e(str6, (String) ((qw2) next).R));
        qw2 qw2Var = (qw2) next;
        Integer num = qw2Var != null ? (Integer) qw2Var.S : null;
        int i2 = 0;
        if (num == null) {
            List list = b;
            if (list != null && list.isEmpty()) {
                iIntValue = 0;
                break;
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    iIntValue = 0;
                    break;
                }
                if (e(str6, (String) it2.next())) {
                    iIntValue = 120;
                    break;
                }
            }
        } else {
            iIntValue = 0 - num.intValue();
        }
        if (num == null) {
            if (a(str6)) {
                iIntValue -= 150;
            } else if (!b(str6) && 1 <= (i = r34Var.g) && i < 2010) {
                iIntValue -= 80;
            }
        }
        List list2 = e;
        if (list2 == null || !list2.isEmpty()) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                if (c24.w(lowerCase, (String) it3.next(), false)) {
                    iIntValue -= 200;
                    break;
                }
            }
        }
        Integer num2 = r34Var.e;
        if (num2 == null || num2.intValue() <= 0) {
            num2 = null;
        }
        if (num2 != null && num2.intValue() == 25000) {
            iIntValue -= 60;
        }
        String str7 = s34Var.a;
        String lowerCase3 = (str7 != null ? str7 : "").toLowerCase(Locale.ROOT);
        xv1.e(lowerCase3, "toLowerCase(...)");
        if (!c24.J(lowerCase3) && !c24.J(lowerCase)) {
            int i3 = 0;
            for (String str8 : f) {
                if (e(lowerCase3, str8) && e(lowerCase, str8)) {
                    i3++;
                }
            }
            iIntValue += i3 * 40;
            if (str4 != null) {
                String lowerCase4 = str4.toLowerCase(Locale.ROOT);
                xv1.e(lowerCase4, "toLowerCase(...)");
                if (lowerCase4.length() >= 3) {
                    str = lowerCase4;
                }
            }
            if (str != null && c24.w(lowerCase3, str, false)) {
                iIntValue += 200;
            }
        }
        int i4 = r34Var.f;
        if (i4 >= 10000) {
            i2 = 40;
        } else if (i4 >= 1000) {
            i2 = 25;
        } else if (i4 >= 100) {
            i2 = 10;
        }
        return iIntValue + i2;
    }

    public static boolean e(String str, String str2) {
        int i = 0;
        while (true) {
            int iH = c24.H(str, str2, i, false, 4);
            if (iH < 0) {
                return false;
            }
            char cCharAt = iH == 0 ? ' ' : str.charAt(iH - 1);
            int length = str2.length() + iH;
            char cCharAt2 = length < str.length() ? str.charAt(length) : ' ';
            if (!Character.isLetterOrDigit(cCharAt) && !Character.isLetterOrDigit(cCharAt2)) {
                return true;
            }
            i = iH + 1;
        }
    }
}
