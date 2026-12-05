package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ex {
    public static final List a = jc0.v("US", "GB", "CA", "AU", "NZ", "IE", "ZA", "NG", "GH", "JM", "TT", "PR", "FR", "BE", "CH", "DE", "AT", "NL", "DK", "SE", "NO", "FI", "IS", "EE", "LV", "LT", "PL", "CZ", "SK", "HU", "RO", "BG", "GR", "CY", "HR", "RS", "BA", "SI", "UA", "RU", "BY", "KZ", "GE", "IT", "ES", "PT", "TR", "IL", "IR", "EG", "SA", "AE", "MA", "DZ", "TN", "LB", "SY", "JO", "IQ", "KW", "QA", "KE", "TZ", "UG", "ET", "SN", "IN", "PK", "BD", "LK", "NP", "CN", "TW", "HK", "JP", "KR", "TH", "VN", "ID", "MY", "SG", "PH", "MX", "AR", "CO", "CL", "PE", "VE", "CU", "UY", "EC", "DO", "BO", "BR");

    public static List a(ArrayList arrayList, ax axVar, cx cxVar, bx bxVar) {
        xv1.f(arrayList, "list");
        xv1.f(axVar, "sort");
        xv1.f(bxVar, "types");
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TmdbMovie tmdbMovie = (TmdbMovie) obj;
            xv1.f(tmdbMovie, "m");
            if (xv1.a(tmdbMovie.getMediaType(), "tv") ? bxVar.b : bxVar.a) {
                if (cxVar != null) {
                    Integer numK = j24.k(tmdbMovie.getYear());
                    if (numK != null) {
                        int iIntValue = numK.intValue();
                        int i2 = cxVar.a;
                        if (iIntValue > cxVar.b || i2 > iIntValue) {
                        }
                    }
                }
                arrayList2.add(obj);
            }
        }
        int iOrdinal = axVar.ordinal();
        if (iOrdinal == 0) {
            return arrayList2;
        }
        if (iOrdinal == 1) {
            return ic0.o0(new dx(new be2(6), 1), arrayList2);
        }
        if (iOrdinal == 2) {
            return ic0.o0(new be2(8), arrayList2);
        }
        if (iOrdinal == 3) {
            return ic0.o0(new dx(new be2(5), 0), arrayList2);
        }
        if (iOrdinal == 4) {
            return ic0.o0(new be2(7), arrayList2);
        }
        if (iOrdinal == 5) {
            return ic0.o0(new be2(9), arrayList2);
        }
        throw new ke0();
    }

    public static String b(zc zcVar, String str) {
        xv1.f(str, "code");
        return sc0.f(d(str), "  ", new Locale("", str).getDisplayCountry(zcVar.getResources().getConfiguration().getLocales().get(0)));
    }

    public static ArrayList c(Context context) {
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        List<String> list = a;
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        for (String str : list) {
            arrayList.add(new qw2(sc0.f(d(str), "  ", new Locale("", str).getDisplayCountry(locale)), str));
        }
        return ic0.i0(ic0.o0(new dx(locale, 2), arrayList), v66.p(new qw2(context.getString(R.string.browse_all_countries), null)));
    }

    public static String d(String str) {
        Locale locale = Locale.US;
        xv1.e(locale, "US");
        String upperCase = str.toUpperCase(locale);
        xv1.e(upperCase, "toUpperCase(...)");
        ArrayList arrayList = new ArrayList(upperCase.length());
        for (int i = 0; i < upperCase.length(); i++) {
            char[] chars = Character.toChars(upperCase.charAt(i) - 3675);
            xv1.e(chars, "toChars(...)");
            arrayList.add(new String(chars));
        }
        return ic0.a0(arrayList, "", null, null, null, 62);
    }

    public static ArrayList e(Context context) {
        xv1.f(context, "ctx");
        List listV = jc0.v(Integer.valueOf(R.string.sort_popular), Integer.valueOf(R.string.sort_rating), Integer.valueOf(R.string.sort_newest), Integer.valueOf(R.string.sort_oldest), Integer.valueOf(R.string.sort_title), Integer.valueOf(R.string.sort_title_desc));
        ArrayList arrayList = new ArrayList(kc0.B(listV, 10));
        Iterator it = listV.iterator();
        while (it.hasNext()) {
            arrayList.add(context.getString(((Number) it.next()).intValue()));
        }
        return arrayList;
    }

    public static ArrayList f(Context context) {
        int i = Calendar.getInstance().get(1);
        ArrayList arrayListX = jc0.x(new qw2(context.getString(R.string.browse_any_year), null));
        int i2 = i - 9;
        if (i2 <= i) {
            int i3 = i;
            while (true) {
                arrayListX.add(new qw2(String.valueOf(i3), new cx(i3, i3)));
                if (i3 == i2) {
                    break;
                }
                i3--;
            }
        }
        for (int i4 = ((i - 10) / 10) * 10; i4 >= 1960; i4 += -10) {
            int i5 = i4 + 9;
            arrayListX.add(new qw2(i4 + "–" + i5, new cx(i4, i5)));
        }
        arrayListX.add(new qw2(context.getString(R.string.browse_before_fmt, 1960), new cx(1874, 1959)));
        return arrayListX;
    }
}
