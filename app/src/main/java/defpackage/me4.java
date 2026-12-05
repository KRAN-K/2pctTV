package defpackage;

import android.content.SharedPreferences;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class me4 {
    public static final rr3 A;
    public static final f74 B;
    public static final f74 C;
    public static final Set D;
    public static final mi3 E;
    public static final mi3 F;
    public static final mi3 G;
    public static final Set H;
    public static final ye1 I;
    public static volatile String J = null;
    public static final ye1 K;
    public static final Set L;
    public static final List M;
    public static final Object N;
    public static final ConcurrentHashMap O;
    public static final ConcurrentHashMap P;
    public static final me4 a = new me4();
    public static String b = "";
    public static volatile long c;
    public static volatile long d;
    public static final ut2 e;
    public static final ConcurrentHashMap f;
    public static final Set g;
    public static final Set h;
    public static final Map i;
    public static final Object j;
    public static final Object k;
    public static final Object l;
    public static final Object m;
    public static final ConcurrentHashMap n;
    public static final Object o;
    public static final Set p;
    public static final ConcurrentHashMap q;
    public static volatile boolean r;
    public static volatile boolean s;
    public static final Set t;
    public static final Set u;
    public static final ConcurrentHashMap v;
    public static volatile boolean w;
    public static volatile boolean x;
    public static final nj0 y;
    public static final ConcurrentHashMap z;

    static {
        tt2 tt2Var = new tt2();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2Var.b(15L, timeUnit);
        tt2Var.e(15L, timeUnit);
        TimeUnit timeUnit2 = TimeUnit.MINUTES;
        tt2Var.b = new qk5(32);
        ConcurrentHashMap concurrentHashMap = v04.a;
        tt2Var.c(v04.d());
        tt2Var.c.add(new mg0(5));
        e = new ut2(tt2Var);
        f = new ConcurrentHashMap();
        g = cu3.h(1112);
        h = cu3.h(10342);
        i = q82.d(new qw2(25, "25|127928"));
        j = q82.e(new qw2(213, 8), new qw2(2552, 350), new qw2(1024, 9), new qw2(453, 15), new qw2(2739, 337), new qw2(49, 1899), new qw2(3186, 1899), new qw2(4330, 531), new qw2(3353, 386), new qw2(1112, 283), new qw2(67, 37), new qw2(318, 43), new qw2(174, 526));
        k = q82.e(new qw2(28, 10759), new qw2(12, 10759), new qw2(16, 16), new qw2(35, 35), new qw2(80, 80), new qw2(99, 99), new qw2(18, 18), new qw2(10751, 10751), new qw2(14, 10765), new qw2(878, 10765), new qw2(9648, 9648), new qw2(37, 37), new qw2(10752, 10768));
        l = q82.e(new qw2(10759, 28), new qw2(16, 16), new qw2(35, 35), new qw2(80, 80), new qw2(99, 99), new qw2(18, 18), new qw2(10751, 10751), new qw2(10762, 10751), new qw2(10765, 878), new qw2(9648, 9648), new qw2(37, 37), new qw2(10768, 10752));
        m = q82.e(new qw2(27, "tv_horror"), new qw2(10749, "tv_romance"), new qw2(53, "tv_thriller"));
        n = new ConcurrentHashMap();
        o = q82.e(new qw2("wall e", new qw2(10681, "movie")), new qw2("walle", new qw2(10681, "movie")), new qw2("m a s h", new qw2(9277, "movie")), new qw2("mash", new qw2(9277, "movie")));
        p = cu3.i("NC-17", "X", "18", "18+", "R18", "R18+", "R-18", "AO");
        q = new ConcurrentHashMap();
        t = cu3.i("NC-17", "X", "R18", "R18+", "R-18", "AO");
        u = cu3.i("softcore", "pink film", "roman porno", "erotic movie", "sexploitation", "hentai");
        v = new ConcurrentHashMap();
        y = e86.a(y76.c(new l44(), jw0.b));
        z = new ConcurrentHashMap();
        A = new rr3(16);
        B = di5.e(ic4.U);
        C = di5.e(ic4.V);
        D = cu3.i(27, 12703, 11394, 28731, 14945, 14174, 315837, 110414, 258216, 664413, 829557, 829560, 216015, 337166, 337167, 17609, 76016, 152584, 9453, 24402, 17351, 24458, 5336, 10802, 979, 1364);
        E = new mi3("\\b(anal|milf|gangbang|bukkake|creampie|deepthroat|orgy|orgies|bdsm|incest|camgirl|pornstar|nudes)\\b");
        F = new mi3("^[A-Z]{2,6}-\\d{3,5}\\b");
        G = new mi3("\\b(gangbang|bukkake|creampies?|deepthroat|blowjobs?|handjobs?|cumshots?|cums?(?! laude)|squirting|anal|xxx parody|jav)\\b|[a-z]\\*{2,}[a-z]");
        H = cu3.i(10767, 10763, 10766);
        I = new ye1(64, 0.75f, true, 4);
        K = new ye1(64, 0.75f, true, 3);
        L = cu3.i("NR", "UNRATED", "NOT RATED", "N/A", "NA", "-", "?");
        M = jc0.v("US", "GB", "IE", "AU", "NZ", "CA", "DE", "FR", "ES", "IT", "NL", "BE", "AT", "CH", "DK", "SE", "NO", "FI", "PT", "PL");
        N = q82.e(new qw2(TranslateLanguage.DUTCH, "NL"), new qw2(TranslateLanguage.GERMAN, "DE"), new qw2(TranslateLanguage.FRENCH, "FR"), new qw2(TranslateLanguage.SPANISH, "ES"), new qw2(TranslateLanguage.ITALIAN, "IT"), new qw2(TranslateLanguage.PORTUGUESE, "PT"), new qw2(TranslateLanguage.POLISH, "PL"), new qw2(TranslateLanguage.SWEDISH, "SE"), new qw2(TranslateLanguage.DANISH, "DK"), new qw2("nb", "NO"), new qw2(TranslateLanguage.NORWEGIAN, "NO"), new qw2(TranslateLanguage.FINNISH, "FI"), new qw2(TranslateLanguage.CZECH, "CZ"), new qw2(TranslateLanguage.SLOVAK, "SK"), new qw2(TranslateLanguage.HUNGARIAN, "HU"), new qw2(TranslateLanguage.ROMANIAN, "RO"), new qw2(TranslateLanguage.BULGARIAN, "BG"), new qw2(TranslateLanguage.CROATIAN, "HR"), new qw2(TranslateLanguage.GREEK, "GR"), new qw2(TranslateLanguage.TURKISH, "TR"), new qw2(TranslateLanguage.RUSSIAN, "RU"), new qw2(TranslateLanguage.UKRAINIAN, "UA"), new qw2(TranslateLanguage.JAPANESE, "JP"), new qw2(TranslateLanguage.KOREAN, "KR"), new qw2(TranslateLanguage.THAI, "TH"), new qw2(TranslateLanguage.VIETNAMESE, "VN"), new qw2(TranslateLanguage.INDONESIAN, "ID"), new qw2(TranslateLanguage.MALAY, "MY"), new qw2(TranslateLanguage.HINDI, "IN"), new qw2(TranslateLanguage.ARABIC, "AE"), new qw2(TranslateLanguage.HEBREW, "IL"), new qw2(TranslateLanguage.ESTONIAN, "EE"), new qw2(TranslateLanguage.LITHUANIAN, "LT"), new qw2(TranslateLanguage.LATVIAN, "LV"), new qw2("sr", "RS"), new qw2(TranslateLanguage.CATALAN, "ES"));
        O = new ConcurrentHashMap();
        P = new ConcurrentHashMap();
    }

    public static void A() {
        String str;
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        ClipBoxApplication clipBoxApplicationC = r66.c();
        try {
            j93 j93Var = j93.a;
            boolean zH0 = j93.h0(clipBoxApplicationC);
            List list = ix2.a;
            str = zH0 + "/" + (ix2.h(clipBoxApplicationC) ? ix2.a(clipBoxApplicationC) : -1);
        } catch (Throwable unused) {
            str = "?";
        }
        if (xv1.a(str, J)) {
            return;
        }
        J = str;
        ye1 ye1Var = I;
        synchronized (ye1Var) {
            ye1Var.clear();
        }
    }

    public static String B(int i2, String str) {
        return (xv1.a(str, "tv") ? "tv:" : "movie:") + i2;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Map] */
    public static String F0(String str) {
        xv1.f(str, "movieGenres");
        int i2 = 0;
        List listZ = c24.Z(str, new char[]{','}, 6);
        ArrayList arrayList = new ArrayList(kc0.B(listZ, 10));
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            Integer numK = j24.k(c24.p0((String) it.next()).toString());
            if (numK == null) {
                return null;
            }
            arrayList.add(numK);
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) k.get(Integer.valueOf(((Number) obj).intValue()));
            if (num == null) {
                return null;
            }
            arrayList2.add(num);
        }
        return ic0.a0(ic0.O(arrayList2), ",", null, null, null, 62);
    }

    public static Map G(String str) {
        String strY;
        Object objA;
        k21 k21Var = k21.R;
        try {
            strY = y();
        } catch (Throwable unused) {
            strY = "en-US";
        }
        String strF = sc0.f(str, "|", strY);
        ConcurrentHashMap concurrentHashMap = n;
        Map map = (Map) concurrentHashMap.get(strF);
        if (map != null) {
            return map;
        }
        try {
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            String string = r66.c().getSharedPreferences("tmdb_genre_names", 0).getString(strF, null);
            if (string == null) {
                return k21Var;
            }
            tw1 tw1Var = new tw1(string);
            HashMap map2 = new HashMap(tw1Var.a.size());
            Iterator itN = tw1Var.n();
            xv1.e(itN, "keys(...)");
            while (itN.hasNext()) {
                String str2 = (String) itN.next();
                xv1.c(str2);
                Integer numK = j24.k(str2);
                if (numK != null) {
                    int iIntValue = numK.intValue();
                    String strW = tw1Var.w(str2, "");
                    xv1.c(strW);
                    if (c24.J(strW)) {
                        strW = null;
                    }
                    if (strW != null) {
                        map2.put(Integer.valueOf(iIntValue), strW);
                    }
                }
            }
            boolean zIsEmpty = map2.isEmpty();
            objA = map2;
            if (!zIsEmpty) {
                concurrentHashMap.put(strF, map2);
                objA = map2;
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = k21Var;
        if (!(objA instanceof dm3)) {
            obj = objA;
        }
        return (Map) obj;
    }

    public static Object H(me4 me4Var, String str, String str2, String str3, int i2, sj0 sj0Var, int i3) {
        if ((i3 & 2) != 0) {
            str2 = "";
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            str3 = null;
        }
        String str5 = str3;
        if ((i3 & 8) != 0) {
            i2 = 3;
        }
        me4Var.getClass();
        return l46.g(jw0.b, new dd4(i2, str5, str4, str, null), sj0Var);
    }

    public static final ArrayList H0(rw1 rw1Var) {
        mv1 mv1VarH = q46.h(0, rw1Var.R.size());
        ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
        Iterator it = mv1VarH.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it;
            if (!lv1Var.T) {
                return arrayList;
            }
            tw1 tw1VarF = rw1Var.f(lv1Var.nextInt());
            Integer numValueOf = Integer.valueOf(tw1VarF.g("episode_number"));
            String strW = tw1VarF.w("name", "");
            xv1.c(strW);
            String str = null;
            if (c24.J(strW) || strW.equals("null")) {
                strW = null;
            }
            String strW2 = tw1VarF.w("overview", "");
            xv1.c(strW2);
            if (!c24.J(strW2) && !strW2.equals("null")) {
                str = strW2;
            }
            arrayList.add(new vk4(numValueOf, new qw2(strW, str), tw1VarF));
        }
    }

    public static Set I() {
        return (Set) B.getValue();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, java.util.Map] */
    public static qw2 I0(int i2, String str) {
        Integer num;
        xv1.f(str, "kind");
        qw2 qw2VarL = l(i2, str);
        if (qw2VarL != null) {
            return new qw2(new qw2((String) qw2VarL.R, Integer.valueOf(i2)), new qw2((String) qw2VarL.S, Integer.valueOf(i2)));
        }
        switch (str.hashCode()) {
            case 92962932:
                if (!str.equals("anime")) {
                    return null;
                }
                break;
            case 98240899:
                if (!str.equals("genre")) {
                    return null;
                }
                Integer num2 = (Integer) k.get(Integer.valueOf(i2));
                if (num2 != null) {
                    return new qw2(new qw2("genre", Integer.valueOf(i2)), new qw2("tv_genre", Integer.valueOf(num2.intValue())));
                }
                String str2 = (String) m.get(Integer.valueOf(i2));
                if (str2 != null) {
                    return new qw2(new qw2("genre", Integer.valueOf(i2)), new qw2(str2, 0));
                }
                return null;
            case 466520183:
                if (!str.equals("tv_anime")) {
                    return null;
                }
                break;
            case 471798150:
                if (str.equals("tv_genre") && (num = (Integer) l.get(Integer.valueOf(i2))) != null) {
                    return new qw2(new qw2("genre", Integer.valueOf(num.intValue())), new qw2("tv_genre", Integer.valueOf(i2)));
                }
                return null;
            default:
                return null;
        }
        return new qw2(new qw2("anime", 0), new qw2("tv_anime", 0));
    }

    public static void K0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qw2 qw2Var = (qw2) it.next();
            int iIntValue = ((Number) qw2Var.R).intValue();
            String str = (String) qw2Var.S;
            if (q.get(Integer.valueOf(iIntValue)) == null) {
                u(iIntValue, str);
            }
        }
    }

    public static /* synthetic */ Object L(String str, int i2, int i3, v54 v54Var, int i4) {
        if ((i4 & 4) != 0) {
            i3 = 1;
        }
        return a.K(str, i2, i3, 5, v54Var);
    }

    public static String M() {
        String strConcat;
        String strN = N();
        if (strN == null || (strConcat = "|".concat(strN)) == null) {
            strConcat = "";
        }
        return "&with_original_language=en".concat(strConcat);
    }

    public static String M0(lc4 lc4Var, String str) {
        Integer num = lc4Var.c;
        String string = num != null ? num.toString() : null;
        if (str == null || c24.J(str)) {
            str = null;
        }
        List listV = yg.v(new String[]{string, str});
        return ((ArrayList) listV).isEmpty() ? "" : "&with_genres=".concat(ic0.a0(listV, ",", null, null, null, 62));
    }

    public static String N() {
        Object objA;
        try {
            objA = y();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = "en-US";
        }
        String lowerCase = c24.j0((String) objA, '-').toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 0) {
            if (iHashCode != 3241) {
                if (iHashCode != 3508) {
                    if (iHashCode != 3520 || !lowerCase.equals("nn")) {
                        return lowerCase;
                    }
                } else if (!lowerCase.equals("nb")) {
                    return lowerCase;
                }
                return TranslateLanguage.NORWEGIAN;
            }
            if (!lowerCase.equals(TranslateLanguage.ENGLISH)) {
                return lowerCase;
            }
        } else if (!lowerCase.equals("")) {
            return lowerCase;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    public static String O(String str) {
        String string;
        if (str != null && (string = c24.p0(str).toString()) != null) {
            if (c24.J(string)) {
                string = null;
            } else {
                String upperCase = string.toUpperCase(Locale.ROOT);
                xv1.e(upperCase, "toUpperCase(...)");
                if (L.contains(upperCase)) {
                    string = null;
                }
            }
            if (string != null && y8.b(string) != null) {
                return string;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0074  */
    public static boolean P(int i2, String str) {
        boolean zContains;
        xv1.f(str, "type");
        if (str.equals("movie")) {
            zContains = I().contains("m" + i2);
        } else if (str.equals("tv")) {
            zContains = I().contains("t" + i2);
        } else {
            if (I().contains("m" + i2)) {
                zContains = true;
            } else {
                if (I().contains("t" + i2)) {
                    zContains = true;
                } else {
                    zContains = false;
                }
            }
        }
        if (!zContains) {
            nj0 nj0Var = mj3.a;
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            Set set = mj3.d(r66.c()).D;
            if (!set.isEmpty()) {
                if (str.equals("movie")) {
                    return set.contains("m" + i2);
                }
                if (str.equals("tv")) {
                    return set.contains("t" + i2);
                }
                if (!set.contains("m" + i2)) {
                    if (set.contains("t" + i2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean Q(String str) {
        return xv1.a(str, TranslateLanguage.ENGLISH) || xv1.a(str, N());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:? A[LOOP:1: B:63:0x0113->B:125:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:57:0x0101  */
    /* JADX WARN: Code duplicated, block: B:59:0x0107  */
    /* JADX WARN: Code duplicated, block: B:62:0x010f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0119  */
    /* JADX WARN: Code duplicated, block: B:70:0x0134  */
    /* JADX WARN: Code duplicated, block: B:72:0x013a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0143  */
    /* JADX WARN: Code duplicated, block: B:79:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x016f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0181  */
    /* JADX WARN: Code duplicated, block: B:94:0x0184  */
    public static boolean R(TmdbMovie tmdbMovie, int i2, int i3) {
        boolean zH0;
        String posterPath;
        boolean z2;
        Integer numK;
        boolean z3;
        List<Integer> genreIds;
        Iterator<T> it;
        boolean z4;
        boolean z5;
        boolean z6 = (i3 & 2) == 0;
        int i4 = (i3 & 4) != 0 ? 150 : i2;
        try {
            j93 j93Var = j93.a;
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            zH0 = j93.h0(r66.c());
        } catch (Throwable unused) {
            zH0 = false;
        }
        if (zH0) {
            if ((z6 || !c24.J(tmdbMovie.getOverview()) || tmdbMovie.getVoteCount() != 0) && (!z6 || !c24.J(tmdbMovie.getOverview()) || !c24.J(tmdbMovie.getReleaseDate()) || tmdbMovie.getVoteCount() != 0 || tmdbMovie.getVoteAverage() > 0.0d)) {
                if (z6) {
                    posterPath = tmdbMovie.getPosterPath();
                    if (posterPath != null || c24.J(posterPath)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zJ = c24.J(tmdbMovie.getReleaseDate());
                    if ((z2 || !zJ) && (!z2 || tmdbMovie.getVoteCount() >= 3)) {
                        numK = j24.k(tmdbMovie.getYear());
                        int i5 = Calendar.getInstance().get(1);
                        if (!z2 || (c24.J(tmdbMovie.getOverview()) && tmdbMovie.getVoteCount() <= 0)) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if ((numK != null || numK.intValue() >= i5 - 2 || ((z6 && z3) || tmdbMovie.getVoteCount() >= 15)) && ((numK == null || numK.intValue() <= i5 + 1 || tmdbMovie.getVoteCount() >= 10) && (z6 || Q(tmdbMovie.getOriginalLanguage()) || c24.J(tmdbMovie.getOriginalLanguage()) || tmdbMovie.getVoteCount() >= i4))) {
                            return true;
                        }
                    }
                } else {
                    genreIds = tmdbMovie.getGenreIds();
                    if (genreIds != null || !genreIds.isEmpty()) {
                        it = genreIds.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z4 = false;
                                break;
                            }
                            if (H.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                                z4 = true;
                                break;
                            }
                        }
                    } else {
                        z4 = false;
                        break;
                    }
                    if (!z4) {
                        posterPath = tmdbMovie.getPosterPath();
                        if (posterPath != null) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        boolean zJ2 = c24.J(tmdbMovie.getReleaseDate());
                        if (z2) {
                            numK = j24.k(tmdbMovie.getYear());
                            int i6 = Calendar.getInstance().get(1);
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            return numK != null ? true : true;
                        }
                        numK = j24.k(tmdbMovie.getYear());
                        int i7 = Calendar.getInstance().get(1);
                        if (z2) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (numK != null) {
                        }
                    }
                }
            }
        } else if (!tmdbMovie.getAdult()) {
            if (!D.contains(Integer.valueOf(tmdbMovie.getId()))) {
                String title = tmdbMovie.getTitle();
                Locale locale = Locale.ROOT;
                String lowerCase = title.toLowerCase(locale);
                xv1.e(lowerCase, "toLowerCase(...)");
                String lowerCase2 = tmdbMovie.getOverview().toLowerCase(locale);
                xv1.e(lowerCase2, "toLowerCase(...)");
                List listV = jc0.v("erotic", "softcore", "hardcore", "hentai", "pornography", "pornographic", "pink film", "pinku eiga", "sensual massage", "indecent act", "indecent acts", "indecent assault", "unsimulated sex", "unsimulated sexual", "explicit sex", "explicit sexual", "fellatio", "cunnilingus", "blowjob", "ejaculation", "orgasm", "sexually explicit");
                if (!listV.isEmpty()) {
                    Iterator it2 = listV.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z5 = false;
                            break;
                        }
                        String str = (String) it2.next();
                        if (c24.w(lowerCase, str, false) || c24.w(lowerCase2, str, false)) {
                            z5 = true;
                            break;
                        }
                    }
                } else {
                    z5 = false;
                    break;
                }
                if (!z5 && !E.a(lowerCase)) {
                    if (z6) {
                        if (z6) {
                            posterPath = tmdbMovie.getPosterPath();
                            if (posterPath != null) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            boolean zJ3 = c24.J(tmdbMovie.getReleaseDate());
                            if (z2) {
                                numK = j24.k(tmdbMovie.getYear());
                                int i8 = Calendar.getInstance().get(1);
                                if (z2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (numK != null) {
                                }
                            }
                            numK = j24.k(tmdbMovie.getYear());
                            int i9 = Calendar.getInstance().get(1);
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (numK != null) {
                            }
                        }
                        genreIds = tmdbMovie.getGenreIds();
                        if (genreIds != null) {
                            it = genreIds.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z4 = false;
                                    break;
                                }
                                if (H.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                                    z4 = true;
                                    break;
                                }
                            }
                        } else {
                            it = genreIds.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z4 = false;
                                    break;
                                }
                                if (H.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                                    z4 = true;
                                    break;
                                }
                            }
                        }
                        if (!z4) {
                            posterPath = tmdbMovie.getPosterPath();
                            if (posterPath != null) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            boolean zJ4 = c24.J(tmdbMovie.getReleaseDate());
                            if (z2) {
                                numK = j24.k(tmdbMovie.getYear());
                                int i10 = Calendar.getInstance().get(1);
                                if (z2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (numK != null) {
                                }
                            }
                            numK = j24.k(tmdbMovie.getYear());
                            int i11 = Calendar.getInstance().get(1);
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (numK != null) {
                            }
                        }
                    } else {
                        if (z6) {
                            posterPath = tmdbMovie.getPosterPath();
                            if (posterPath != null) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            boolean zJ5 = c24.J(tmdbMovie.getReleaseDate());
                            if (z2) {
                                numK = j24.k(tmdbMovie.getYear());
                                int i12 = Calendar.getInstance().get(1);
                                if (z2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (numK != null) {
                                }
                            }
                            numK = j24.k(tmdbMovie.getYear());
                            int i13 = Calendar.getInstance().get(1);
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (numK != null) {
                            }
                        }
                        genreIds = tmdbMovie.getGenreIds();
                        if (genreIds != null) {
                            it = genreIds.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z4 = false;
                                    break;
                                }
                                if (H.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                                    z4 = true;
                                    break;
                                }
                            }
                        } else {
                            it = genreIds.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z4 = false;
                                    break;
                                }
                                if (H.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                                    z4 = true;
                                    break;
                                }
                            }
                        }
                        if (!z4) {
                            posterPath = tmdbMovie.getPosterPath();
                            if (posterPath != null) {
                                z2 = true;
                            } else {
                                z2 = true;
                            }
                            boolean zJ6 = c24.J(tmdbMovie.getReleaseDate());
                            if (z2) {
                                numK = j24.k(tmdbMovie.getYear());
                                int i14 = Calendar.getInstance().get(1);
                                if (z2) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (numK != null) {
                                }
                            }
                            numK = j24.k(tmdbMovie.getYear());
                            int i15 = Calendar.getInstance().get(1);
                            if (z2) {
                                z3 = false;
                            } else {
                                z3 = false;
                            }
                            if (numK != null) {
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean S(String str) {
        String string;
        if (str == null || (string = c24.p0(str).toString()) == null) {
            return false;
        }
        String upperCase = string.toUpperCase(Locale.ROOT);
        xv1.e(upperCase, "toUpperCase(...)");
        if (c24.J(upperCase)) {
            upperCase = null;
        }
        if (upperCase == null) {
            return false;
        }
        return p.contains(upperCase);
    }

    public static boolean T(String str) {
        int length = str.length();
        boolean z2 = false;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isLetter(cCharAt)) {
                if (cCharAt > 'z' || (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '['))) {
                    return false;
                }
                z2 = true;
            }
        }
        return z2;
    }

    public static boolean U(String str) {
        xv1.f(str, "title");
        String string = c24.p0(str).toString();
        if (string.length() > 25 && F.a(string)) {
            return true;
        }
        String lowerCase = string.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        return G.a(lowerCase);
    }

    public static boolean V(TmdbMovie tmdbMovie) {
        xv1.f(tmdbMovie, "m");
        return tmdbMovie.getAdult() || U(tmdbMovie.getTitle()) || U(tmdbMovie.getOriginalTitle());
    }

    public static boolean W(TmdbMovie tmdbMovie) {
        xv1.f(tmdbMovie, "m");
        if (V(tmdbMovie) || P(tmdbMovie.getId(), tmdbMovie.getMediaType())) {
            return true;
        }
        if (I().contains((xv1.a(tmdbMovie.getMediaType(), "tv") ? "t" : "m") + tmdbMovie.getId())) {
            return true;
        }
        Set set = (Set) C.getValue();
        String str = xv1.a(tmdbMovie.getMediaType(), "tv") ? "t" : "m";
        int id = tmdbMovie.getId();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(id);
        return set.contains(sb.toString());
    }

    public static boolean X(String str) {
        xv1.f(str, "kind");
        return cu3.i("tv", "on_the_air", "top_rated_tv", "tv_anime", "tv_genre", "network", "company_tv", "trending_tv", "tv_horror", "tv_romance", "tv_thriller").contains(str);
    }

    public static final String Y(String str) {
        if (str != null) {
            if (str.length() < 10 || str.equals("null")) {
                str = null;
            }
            if (str != null) {
                String strSubstring = str.substring(0, 10);
                xv1.e(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    public static final Object a(ArrayList arrayList, sj0 sj0Var) {
        Object objA;
        boolean z2;
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        ClipBoxApplication clipBoxApplicationC = r66.c();
        int i2 = 0;
        try {
            j93 j93Var = j93.a;
            if (j93.h0(clipBoxApplicationC)) {
                z2 = false;
            } else {
                List list = ix2.a;
                if (ix2.h(clipBoxApplicationC)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            objA = Boolean.valueOf(z2);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        pu4 pu4Var = pu4.a;
        if (!zBooleanValue) {
            return pu4Var;
        }
        a0();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (q.get(new Integer(((TmdbMovie) obj2).getId())) == null) {
                arrayList2.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            if (hashSet.add(new Integer(((TmdbMovie) obj3).getId()))) {
                arrayList3.add(obj3);
            }
        }
        List<TmdbMovie> listP0 = ic0.p0(arrayList3, 8);
        if (listP0.isEmpty()) {
            return pu4Var;
        }
        ArrayList arrayList4 = new ArrayList(kc0.B(listP0, 10));
        for (TmdbMovie tmdbMovie : listP0) {
            arrayList4.add(u(tmdbMovie.getId(), tmdbMovie.getMediaType()));
        }
        Object objF = d96.f(1200L, new oc4(arrayList4, null, i2), sj0Var);
        return objF == tk0.R ? objF : pu4Var;
    }

    public static void a0() {
        if (r) {
            return;
        }
        r = true;
        try {
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            SharedPreferences sharedPreferences = r66.c().getSharedPreferences("tmdb_cert_cache", 0);
            String string = sharedPreferences.getString("data", null);
            if (string == null) {
                return;
            }
            tw1 tw1Var = new tw1(string);
            boolean z2 = sharedPreferences.getInt("v", 1) >= 2;
            Iterator itN = tw1Var.n();
            xv1.e(itN, "keys(...)");
            while (itN.hasNext()) {
                String str = (String) itN.next();
                String strW = tw1Var.w(str, "");
                xv1.c(strW);
                if (strW.length() > 0 || z2) {
                    xv1.c(str);
                    Integer numK = j24.k(str);
                    if (numK != null) {
                        q.put(Integer.valueOf(numK.intValue()), strW);
                    }
                }
            }
            if (z2) {
                return;
            }
            s = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object b(int i2, sj0 sj0Var, String str) {
        wc4 wc4Var;
        me4 me4Var;
        if (sj0Var instanceof wc4) {
            wc4Var = (wc4) sj0Var;
            int i3 = wc4Var.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wc4Var.U = i3 - Integer.MIN_VALUE;
            } else {
                wc4Var = new wc4(sj0Var);
            }
        } else {
            wc4Var = new wc4(sj0Var);
        }
        wc4 wc4Var2 = wc4Var;
        Object objH = wc4Var2.T;
        tk0 tk0Var = tk0.R;
        int i4 = wc4Var2.U;
        if (i4 == 0) {
            o56.d(objH);
            String strL = cd2.l(i2, xv1.a(str, "tv") ? "/tv/" : "/movie/");
            me4 me4Var2 = a;
            wc4Var2.R = me4Var2;
            wc4Var2.S = str;
            wc4Var2.U = 1;
            objH = H(me4Var2, strL, null, null, 0, wc4Var2, 14);
            if (objH == tk0Var) {
                return tk0Var;
            }
            me4Var = me4Var2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = wc4Var2.S;
            me4Var = wc4Var2.R;
            o56.d(objH);
        }
        tw1 tw1Var = (tw1) objH;
        if (tw1Var == null) {
            return null;
        }
        me4Var.getClass();
        return k0(tw1Var, str);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object c(String str, sj0 sj0Var) {
        bd4 bd4Var;
        Object objA;
        qw2 qw2Var;
        String str2;
        tw1 tw1VarJ;
        tw1 tw1VarJ2;
        TmdbMovie tmdbMovieK0;
        me4 me4Var = a;
        if (sj0Var instanceof bd4) {
            bd4Var = (bd4) sj0Var;
            int i2 = bd4Var.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bd4Var.T = i2 - Integer.MIN_VALUE;
            } else {
                bd4Var = new bd4(sj0Var);
            }
        } else {
            bd4Var = new bd4(sj0Var);
        }
        bd4 bd4Var2 = bd4Var;
        Object obj = bd4Var2.S;
        tk0 tk0Var = tk0.R;
        int i3 = bd4Var2.T;
        if (i3 == 0) {
            o56.d(obj);
            try {
                objA = y();
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = "";
            }
            String str3 = objA + "|" + str;
            ye1 ye1Var = K;
            synchronized (ye1Var) {
                qw2Var = (qw2) ye1Var.get(str3);
            }
            if (qw2Var != null) {
                return qw2Var.R;
            }
            String strZ = t00.z("/find/", str);
            bd4Var2.R = str3;
            bd4Var2.T = 1;
            Object objH = H(me4Var, strZ, "&external_source=imdb_id", null, 1, bd4Var2, 4);
            if (objH == tk0Var) {
                return tk0Var;
            }
            obj = objH;
            str2 = str3;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = bd4Var2.R;
            o56.d(obj);
        }
        tw1 tw1Var = (tw1) obj;
        TmdbMovie tmdbMovieK1 = null;
        if (tw1Var == null) {
            return null;
        }
        rw1 rw1VarS = tw1Var.s("movie_results");
        if (rw1VarS == null || (tw1VarJ2 = rw1VarS.j(0)) == null || (tmdbMovieK0 = k0(tw1VarJ2, "movie")) == null) {
            rw1 rw1VarS2 = tw1Var.s("tv_results");
            if (rw1VarS2 != null && (tw1VarJ = rw1VarS2.j(0)) != null) {
                tmdbMovieK1 = k0(tw1VarJ, "tv");
            }
        } else {
            tmdbMovieK1 = tmdbMovieK0;
        }
        ye1 ye1Var2 = K;
        synchronized (ye1Var2) {
            ye1Var2.put(str2, new qw2(tmdbMovieK1, new Long(System.currentTimeMillis())));
        }
        return tmdbMovieK1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0054  */
    /* JADX WARN: Code duplicated, block: B:13:0x005b  */
    /* JADX WARN: Code duplicated, block: B:17:0x007c A[Catch: all -> 0x00ea, TryCatch #0 {all -> 0x00ea, blocks: (B:14:0x005d, B:15:0x0076, B:17:0x007c, B:19:0x0089, B:20:0x008d, B:22:0x009e, B:23:0x00ae, B:36:0x00e5, B:26:0x00b6, B:28:0x00bd, B:30:0x00cb, B:32:0x00d2, B:34:0x00d8), top: B:45:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:22:0x009e A[Catch: all -> 0x00ea, LOOP:1: B:21:0x009c->B:22:0x009e, LOOP_END, TryCatch #0 {all -> 0x00ea, blocks: (B:14:0x005d, B:15:0x0076, B:17:0x007c, B:19:0x0089, B:20:0x008d, B:22:0x009e, B:23:0x00ae, B:36:0x00e5, B:26:0x00b6, B:28:0x00bd, B:30:0x00cb, B:32:0x00d2, B:34:0x00d8), top: B:45:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:25:0x00b4 A[EDGE_INSN: B:25:0x00b4->B:36:0x00e5 BREAK  A[LOOP:2: B:27:0x00bb->B:57:?]] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6 A[Catch: all -> 0x00ea, TryCatch #0 {all -> 0x00ea, blocks: (B:14:0x005d, B:15:0x0076, B:17:0x007c, B:19:0x0089, B:20:0x008d, B:22:0x009e, B:23:0x00ae, B:36:0x00e5, B:26:0x00b6, B:28:0x00bd, B:30:0x00cb, B:32:0x00d2, B:34:0x00d8), top: B:45:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd A[Catch: all -> 0x00ea, TryCatch #0 {all -> 0x00ea, blocks: (B:14:0x005d, B:15:0x0076, B:17:0x007c, B:19:0x0089, B:20:0x008d, B:22:0x009e, B:23:0x00ae, B:36:0x00e5, B:26:0x00b6, B:28:0x00bd, B:30:0x00cb, B:32:0x00d2, B:34:0x00d8), top: B:45:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4 A[SYNTHETIC] */
    public static final boolean d(TmdbMovie tmdbMovie, String str) {
        Object objA;
        Object obj;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i2;
        int size2;
        int i3;
        String str2;
        boolean z2 = true;
        if (tmdbMovie.getVoteCount() < 5) {
            String strM0 = c24.m0(10, tmdbMovie.getReleaseDate());
            if (strM0.length() == 10) {
                Calendar calendar = Calendar.getInstance();
                calendar.add(2, -9);
                if (strM0.compareTo(String.format(Locale.US, "%04d-%02d-%02d", Arrays.copyOf(new Object[]{Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5))}, 3))) <= 0) {
                    if (!c24.J(str)) {
                        fc4 fc4Var = fc4.a;
                        try {
                            List listV = jc0.v(tmdbMovie.getTitle(), tmdbMovie.getOriginalTitle());
                            arrayList = new ArrayList();
                            for (Object obj2 : listV) {
                                if (!c24.J((String) obj2)) {
                                    arrayList.add(obj2);
                                }
                            }
                            arrayList2 = new ArrayList(kc0.B(arrayList, 10));
                            size = arrayList.size();
                            i2 = 0;
                            while (i2 < size) {
                                Object obj3 = arrayList.get(i2);
                                i2++;
                                arrayList2.add(fc4.a((String) obj3));
                            }
                            if (!arrayList2.isEmpty()) {
                                z2 = false;
                                break;
                            }
                            size2 = arrayList2.size();
                            i3 = 0;
                            do {
                                if (i3 < size2) {
                                    z2 = false;
                                    break;
                                }
                                Object obj4 = arrayList2.get(i3);
                                i3++;
                                str2 = (String) obj4;
                                if (!xv1.a(str2, str) || (str.length() >= 4 && k24.u(str2, str, false))) {
                                    break;
                                }
                            } while (fc4.c(str, str2) < 0.95d);
                            objA = Boolean.valueOf(z2);
                        } catch (Throwable th) {
                            objA = o56.a(th);
                        }
                        obj = Boolean.TRUE;
                        if (objA instanceof dm3) {
                            objA = obj;
                        }
                        return ((Boolean) objA).booleanValue();
                    }
                }
            } else if (!c24.J(str)) {
                fc4 fc4Var2 = fc4.a;
                List listV2 = jc0.v(tmdbMovie.getTitle(), tmdbMovie.getOriginalTitle());
                arrayList = new ArrayList();
                while (r8.hasNext()) {
                    if (!c24.J((String) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                arrayList2 = new ArrayList(kc0.B(arrayList, 10));
                size = arrayList.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj5 = arrayList.get(i2);
                    i2++;
                    arrayList2.add(fc4.a((String) obj5));
                }
                if (!arrayList2.isEmpty()) {
                    size2 = arrayList2.size();
                    i3 = 0;
                    do {
                        if (i3 < size2) {
                            z2 = false;
                            break;
                        }
                        Object obj6 = arrayList2.get(i3);
                        i3++;
                        str2 = (String) obj6;
                        if (!xv1.a(str2, str)) {
                            break;
                            break;
                        }
                        break;
                    } while (fc4.c(str, str2) < 0.95d);
                }
                z2 = false;
                break;
                objA = Boolean.valueOf(z2);
                obj = Boolean.TRUE;
                if (objA instanceof dm3) {
                    objA = obj;
                }
                return ((Boolean) objA).booleanValue();
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object e(int i2, sj0 sj0Var, String str) {
        gd4 gd4Var;
        String string;
        me4 me4Var = a;
        if (sj0Var instanceof gd4) {
            gd4Var = (gd4) sj0Var;
            int i3 = gd4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gd4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                gd4Var = new gd4(sj0Var);
            }
        } else {
            gd4Var = new gd4(sj0Var);
        }
        gd4 gd4Var2 = gd4Var;
        Object objH = gd4Var2.U;
        tk0 tk0Var = tk0.R;
        int i4 = gd4Var2.V;
        if (i4 == 0) {
            o56.d(objH);
            String str2 = (String) v.get(new Integer(i2));
            if (str2 != null) {
                return c24.J(str2) ? str : str2;
            }
            String strL = cd2.l(i2, "/person/");
            gd4Var2.R = me4Var;
            gd4Var2.S = str;
            gd4Var2.T = i2;
            gd4Var2.V = 1;
            objH = H(me4Var, strL, "", null, 0, gd4Var2, 12);
            if (objH == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = gd4Var2.T;
            str = gd4Var2.S;
            me4Var = gd4Var2.R;
            o56.d(objH);
        }
        tw1 tw1Var = (tw1) objH;
        if (tw1Var != null) {
            rw1 rw1VarS = tw1Var.s("also_known_as");
            int i5 = 0;
            int size = rw1VarS != null ? rw1VarS.R.size() : 0;
            while (true) {
                string = "";
                if (i5 >= size) {
                    break;
                }
                xv1.c(rw1VarS);
                String strK = rw1VarS.k(i5, "");
                xv1.e(strK, "optString(...)");
                string = c24.p0(strK).toString();
                if (!c24.J(string)) {
                    me4Var.getClass();
                    if (T(string)) {
                        break;
                    }
                }
                i5++;
            }
            v.put(new Integer(i2), string);
            x = true;
            if (!c24.J(string)) {
                return string;
            }
        }
        return str;
    }

    public static String e0(int i2) {
        return g.contains(Integer.valueOf(i2)) ? "" : M();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable f(int i2, sj0 sj0Var, String str) {
        od4 od4Var;
        if (sj0Var instanceof od4) {
            od4Var = (od4) sj0Var;
            int i3 = od4Var.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                od4Var.S = i3 - Integer.MIN_VALUE;
            } else {
                od4Var = new od4(sj0Var);
            }
        } else {
            od4Var = new od4(sj0Var);
        }
        Object objB = od4Var.R;
        tk0 tk0Var = tk0.R;
        int i4 = od4Var.S;
        if (i4 == 0) {
            o56.d(objB);
            od4Var.S = 1;
            objB = e86.b(new s60(i2, str, (qj0) null), od4Var);
            if (objB == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objB);
        }
        Iterable iterable = (Iterable) objB;
        ArrayList arrayList = new ArrayList(kc0.B(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add((TmdbMovie) ((qw2) it.next()).R);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object g(String str, String str2, double d2, sj0 sj0Var) {
        sd4 sd4Var;
        fc4 fc4Var;
        Object objB;
        double d3;
        String str3 = str2;
        if (sj0Var instanceof sd4) {
            sd4Var = (sd4) sj0Var;
            int i2 = sd4Var.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sd4Var.V = i2 - Integer.MIN_VALUE;
            } else {
                sd4Var = new sd4(sj0Var);
            }
        } else {
            sd4Var = new sd4(sj0Var);
        }
        Object obj = sd4Var.U;
        tk0 tk0Var = tk0.R;
        int i3 = sd4Var.V;
        int i4 = 1;
        if (i3 == 0) {
            o56.d(obj);
            int i5 = 0;
            char c2 = ' ';
            int i6 = 6;
            List listZ = c24.Z(str3, new char[]{' '}, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listZ) {
                if (!c24.J((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.isEmpty() || arrayList.size() > 6) {
                return null;
            }
            double dMax = Math.max(d2, 0.7999d);
            fc4Var = fc4.a;
            List<String> listO = ic0.O(jc0.v(str3, cd2.r("(.)\\1{2,}", "compile(...)", str3, "$1$1", "replaceAll(...)"), fc4.d(str3)));
            a42 a42VarD = v66.d();
            for (String str4 : listO) {
                char[] cArr = new char[i4];
                cArr[i5] = c2;
                List listZ2 = c24.Z(str4, cArr, i6);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : listZ2) {
                    if (!c24.J((String) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                if (!str4.equals(str3)) {
                    a42VarD.add(str4);
                }
                if (arrayList2.size() == i4 && ((String) arrayList2.get(i5)).length() >= i6) {
                    a42VarD.add(c24.m0(Math.max(4, (((String) arrayList2.get(i5)).length() * 2) / 3), (String) arrayList2.get(i5)));
                }
                if (arrayList2.size() >= 2) {
                    Iterator it = ic0.p0(jc0.t(arrayList2), 3).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        ArrayList arrayList3 = new ArrayList();
                        int size = arrayList2.size();
                        int i7 = 0;
                        int i8 = 0;
                        while (i7 < size) {
                            Object obj4 = arrayList2.get(i7);
                            i7++;
                            int i9 = i8 + 1;
                            if (i8 < 0) {
                                jc0.A();
                                throw null;
                            }
                            if (i8 != iIntValue) {
                                arrayList3.add(obj4);
                            }
                            i8 = i9;
                        }
                        a42VarD.add(ic0.a0(arrayList3, " ", null, null, null, 62));
                        i4 = 1;
                    }
                }
                i5 = 0;
                c2 = ' ';
                i6 = 6;
            }
            j3 j3Var = new j3(ic0.p0(ic0.O(v66.a(a42VarD)), 9), (qj0) null, 27);
            sd4Var.R = str3;
            sd4Var.S = fc4Var;
            sd4Var.T = dMax;
            sd4Var.V = 1;
            objB = e86.b(j3Var, sd4Var);
            if (objB == tk0Var) {
                return tk0Var;
            }
            d3 = dMax;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d3 = sd4Var.T;
            fc4 fc4Var2 = sd4Var.S;
            String str5 = sd4Var.R;
            o56.d(obj);
            fc4Var = fc4Var2;
            str3 = str5;
            objB = obj;
        }
        dc4 dc4Var = null;
        for (TmdbMovie tmdbMovie : (List) objB) {
            String title = tmdbMovie.getTitle();
            fc4Var.getClass();
            String strA = fc4.a(title);
            if (!xv1.a(strA, str3)) {
                double dC = fc4.c(str3, strA);
                if (dC > d3) {
                    dc4Var = new dc4(tmdbMovie.getId(), tmdbMovie.getTitle(), tmdbMovie.getMediaType(), dC);
                    d3 = dC;
                }
            }
        }
        if (dc4Var != null) {
            String.format("%.2f", Arrays.copyOf(new Object[]{new Double(d3)}, 1));
        }
        return dc4Var;
    }

    public static String j0(tw1 tw1Var, String str) {
        String str2;
        String strO;
        List listR0 = r0();
        try {
            if (xv1.a(str, "tv")) {
                tw1 tw1VarT = tw1Var.t("content_ratings");
                rw1 rw1VarS = tw1VarT != null ? tw1VarT.s("results") : null;
                if (rw1VarS != null) {
                    HashMap map = new HashMap();
                    int size = rw1VarS.R.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        tw1 tw1VarF = rw1VarS.f(i2);
                        String strO2 = O(tw1VarF.w("rating", ""));
                        if (strO2 != null) {
                            String strW = tw1VarF.w("iso_3166_1", "");
                            xv1.e(strW, "optString(...)");
                            map.put(strW, strO2);
                        }
                    }
                    Iterator it = listR0.iterator();
                    while (it.hasNext()) {
                        String str3 = (String) map.get((String) it.next());
                        if (str3 != null) {
                            return str3;
                        }
                    }
                }
            } else {
                tw1 tw1VarT2 = tw1Var.t("release_dates");
                rw1 rw1VarS2 = tw1VarT2 != null ? tw1VarT2.s("results") : null;
                if (rw1VarS2 != null) {
                    HashMap map2 = new HashMap();
                    int size2 = rw1VarS2.R.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        tw1 tw1VarF2 = rw1VarS2.f(i3);
                        rw1 rw1VarS3 = tw1VarF2.s("release_dates");
                        if (rw1VarS3 == null) {
                            str2 = null;
                        } else {
                            int size3 = rw1VarS3.R.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size3) {
                                    str2 = null;
                                    strO = null;
                                    break;
                                }
                                str2 = null;
                                strO = O(rw1VarS3.f(i4).w(TMDb3.Params.Key.CERTIFICATION, ""));
                                if (strO != null) {
                                    break;
                                }
                                i4++;
                            }
                            if (strO != null) {
                                String strW2 = tw1VarF2.w("iso_3166_1", "");
                                xv1.e(strW2, "optString(...)");
                                map2.put(strW2, strO);
                            }
                        }
                        try {
                        } catch (Throwable unused) {
                            return str2;
                        }
                    }
                    str2 = null;
                    Iterator it2 = listR0.iterator();
                    while (it2.hasNext()) {
                        String str4 = (String) map2.get((String) it2.next());
                        if (str4 != null) {
                            return str4;
                        }
                    }
                    return null;
                }
            }
        } catch (Throwable unused2) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [j21] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    public static TmdbMovie k0(tw1 tw1Var, String str) {
        ?? arrayList;
        String strW = str == null ? tw1Var.w("media_type", "movie") : str;
        String str2 = null;
        if (!xv1.a(strW, "person")) {
            String strW2 = tw1Var.w("title", "");
            if (c24.J(strW2)) {
                strW2 = tw1Var.w("name", "");
            }
            String str3 = strW2;
            xv1.c(str3);
            if (!c24.J(str3)) {
                String strW3 = tw1Var.w("release_date", "");
                if (c24.J(strW3)) {
                    strW3 = tw1Var.w("first_air_date", "");
                }
                String str4 = strW3;
                rw1 rw1VarS = tw1Var.s("genre_ids");
                if (rw1VarS == null) {
                    rw1 rw1VarS2 = tw1Var.s("genres");
                    if (rw1VarS2 != null) {
                        rw1 rw1Var = new rw1();
                        int size = rw1VarS2.R.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            tw1 tw1VarJ = rw1VarS2.j(i2);
                            if (tw1VarJ != null) {
                                int iR = tw1VarJ.r(0, TranslateLanguage.INDONESIAN);
                                Integer numValueOf = Integer.valueOf(iR);
                                if (iR <= 0) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    rw1Var.put(Integer.valueOf(numValueOf.intValue()));
                                }
                            }
                        }
                        rw1VarS = rw1Var;
                    } else {
                        rw1VarS = null;
                    }
                }
                int iG = tw1Var.g(TranslateLanguage.INDONESIAN);
                String strW4 = tw1Var.w("poster_path", null);
                if (xv1.a(strW4, "null") || strW4 == null || c24.J(strW4)) {
                    strW4 = null;
                }
                String strW5 = tw1Var.w("backdrop_path", null);
                if (!xv1.a(strW5, "null") && strW5 != null && !c24.J(strW5)) {
                    str2 = strW5;
                }
                String strW6 = tw1Var.w("overview", "");
                xv1.e(strW6, "optString(...)");
                xv1.c(str4);
                double dQ = tw1Var.q("vote_average", 0.0d);
                xv1.c(strW);
                if (rw1VarS != null) {
                    mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
                    arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                    Iterator it = mv1VarH.iterator();
                    while (true) {
                        lv1 lv1Var = (lv1) it;
                        Iterator it2 = it;
                        if (!lv1Var.T) {
                            break;
                        }
                        arrayList.add(Integer.valueOf(rw1VarS.getInt(lv1Var.nextInt())));
                        it = it2;
                    }
                } else {
                    arrayList = j21.R;
                }
                String str5 = strW4;
                int iR2 = tw1Var.r(0, "vote_count");
                boolean zP = tw1Var.p("adult", false);
                String strW7 = tw1Var.w("original_language", "");
                xv1.e(strW7, "optString(...)");
                String strW8 = tw1Var.w("original_title", "");
                if (c24.J(strW8)) {
                    strW8 = tw1Var.w("original_name", "");
                }
                xv1.e(strW8, "ifBlank(...)");
                TmdbMovie tmdbMovie = new TmdbMovie(iG, str3, str5, str2, strW6, str4, dQ, strW, arrayList, iR2, zP, strW7, strW8);
                if (!V(tmdbMovie)) {
                    try {
                        ec4.a.g(tw1Var.g(TranslateLanguage.INDONESIAN), tw1Var.r(0, "vote_count"), str3, strW);
                        return tmdbMovie;
                    } catch (Throwable th) {
                        o56.a(th);
                    }
                }
                return tmdbMovie;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.Map] */
    public static qw2 l(int i2, String str) {
        xv1.f(str, "kind");
        switch (str.hashCode()) {
            case -1728112012:
                if (!str.equals("network_movies")) {
                    return null;
                }
                if (j.containsKey(Integer.valueOf(i2))) {
                    return new qw2("network_movies", "network");
                }
                return null;
            case -847672956:
                if (!str.equals("company_tv")) {
                    return null;
                }
                return new qw2("company", "company_tv");
            case 950484093:
                if (!str.equals("company")) {
                    return null;
                }
                return new qw2("company", "company_tv");
            case 1843485230:
                if (!str.equals("network")) {
                    return null;
                }
                if (j.containsKey(Integer.valueOf(i2))) {
                    return new qw2("network_movies", "network");
                }
                return null;
            default:
                return null;
        }
    }

    public static List l0(tw1 tw1Var, String str) {
        rw1 rw1VarS = tw1Var != null ? tw1Var.s("results") : null;
        if (rw1VarS == null) {
            return j21.R;
        }
        mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
        ArrayList arrayList = new ArrayList();
        Iterator it = mv1VarH.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it;
            if (!lv1Var.T) {
                return arrayList;
            }
            TmdbMovie tmdbMovieK0 = k0(rw1VarS.f(lv1Var.nextInt()), str);
            if (tmdbMovieK0 != null) {
                arrayList.add(tmdbMovieK0);
            }
        }
    }

    public static String m(int i2) {
        a0();
        return (String) q.get(Integer.valueOf(i2));
    }

    public static /* synthetic */ List m0(me4 me4Var, tw1 tw1Var) {
        me4Var.getClass();
        return l0(tw1Var, null);
    }

    public static List n(String str) {
        Object next;
        List list;
        A();
        String lowerCase = c24.p0(str).toString().toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() < 2) {
            return null;
        }
        ye1 ye1Var = I;
        synchronized (ye1Var) {
            try {
                Collection collectionEntrySet = ye1Var.entrySet();
                xv1.e(collectionEntrySet, "<get-entries>(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : collectionEntrySet) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    xv1.e(key, "<get-key>(...)");
                    if (k24.u(lowerCase, (String) key, false)) {
                        Object value = entry.getValue();
                        xv1.e(value, "<get-value>(...)");
                        if (!((Collection) value).isEmpty()) {
                            arrayList.add(obj);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int length = ((String) ((Map.Entry) next).getKey()).length();
                        do {
                            Object next2 = it.next();
                            int length2 = ((String) ((Map.Entry) next2).getKey()).length();
                            if (length < length2) {
                                next = next2;
                                length = length2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry2 = (Map.Entry) next;
                list = entry2 != null ? (List) entry2.getValue() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return list;
    }

    public static List o(String str) {
        List list;
        xv1.f(str, "query");
        A();
        ye1 ye1Var = I;
        synchronized (ye1Var) {
            String lowerCase = c24.p0(str).toString().toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            list = (List) ye1Var.get(lowerCase);
        }
        return list;
    }

    public static boolean p0(me4 me4Var) {
        long j2 = d;
        return j2 != 0 && System.currentTimeMillis() - j2 < 120000;
    }

    public static final void q(LinkedHashMap linkedHashMap, int i2) {
        if (linkedHashMap.containsKey(TMDb3.Params.Key.VOTE_COUNT_GTE)) {
            return;
        }
        linkedHashMap.put(TMDb3.Params.Key.VOTE_COUNT_GTE, String.valueOf(i2));
    }

    public static final void r(LinkedHashMap linkedHashMap, String str) {
        List listZ = c24.Z(str, new char[]{'&'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZ) {
            if (c24.x((String) obj, '=')) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            List listZ2 = c24.Z((String) obj2, new char[]{'='}, 2);
            linkedHashMap.put((String) listZ2.get(0), (String) listZ2.get(1));
        }
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, java.util.Map] */
    public static List r0() {
        String country;
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        ClipBoxApplication clipBoxApplicationC = r66.c();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            j93 j93Var = j93.a;
            String strB = j93.B(clipBoxApplicationC);
            if (!c24.J(strB) && !strB.equals("system")) {
                String country2 = Locale.forLanguageTag(strB).getCountry();
                if (country2.length() != 2) {
                    country2 = null;
                }
                if (country2 != null) {
                    String upperCase = country2.toUpperCase(Locale.ROOT);
                    xv1.e(upperCase, "toUpperCase(...)");
                    linkedHashSet.add(upperCase);
                }
                ?? r3 = N;
                String lowerCase = c24.j0(strB, '-').toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
                String str = (String) r3.get(lowerCase);
                if (str != null) {
                    linkedHashSet.add(str);
                }
            }
            Locale localeB = new j62(new k62(ig0.a(clipBoxApplicationC.getResources().getConfiguration()))).b(0);
            if (localeB != null && (country = localeB.getCountry()) != null) {
                String str2 = country.length() == 2 ? country : null;
                if (str2 != null) {
                    String upperCase2 = str2.toUpperCase(Locale.ROOT);
                    xv1.e(upperCase2, "toUpperCase(...)");
                    linkedHashSet.add(upperCase2);
                }
            }
        } catch (Throwable th) {
            o56.a(th);
        }
        return ic0.w0(cu3.g(linkedHashSet, M));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:120:0x026f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0274  */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object, java.util.Map] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v8 java.lang.Object, still in use, count: 2, list:
          (r1v8 java.lang.Object) from 0x0263: PHI (r1 I:??) = (r1v5 java.lang.Object), (r1v8 java.lang.Object) binds: [B:113:0x0262, B:110:0x025f] A[DONT_GENERATE, DONT_INLINE]
          (r1v8 java.lang.Object) from 0x0256: CHECK_CAST (java.lang.String) (r1v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static defpackage.lc4 s(int r14, java.lang.String r15) {
        /*
            Method dump skipped, instruction units count: 746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me4.s(int, java.lang.String):lc4");
    }

    public static void s0() {
        if (s) {
            s = false;
            try {
                tw1 tw1Var = new tw1();
                for (Map.Entry entry : q.entrySet()) {
                    tw1Var.y((String) entry.getValue(), String.valueOf(((Number) entry.getKey()).intValue()));
                }
                ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
                r66.c().getSharedPreferences("tmdb_cert_cache", 0).edit().putString("data", tw1Var.toString()).putInt("v", 2).apply();
            } catch (Throwable unused) {
            }
        }
    }

    public static final String t(int i2) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, i2);
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(calendar.getTime());
        xv1.e(str, "format(...)");
        return str;
    }

    public static Object t0(String str, int i2, df1 df1Var, v54 v54Var, int i3) {
        int i4 = (i3 & 2) != 0 ? 1 : i2;
        boolean z2 = (i3 & 4) == 0;
        if ((i3 & 8) != 0) {
            df1Var = null;
        }
        return e86.b(new ud4(i4, (qj0) null, df1Var, str, z2), v54Var);
    }

    public static at0 u(int i2, String str) {
        Integer numValueOf = Integer.valueOf(i2);
        ConcurrentHashMap concurrentHashMap = z;
        at0 at0Var = (at0) concurrentHashMap.get(numValueOf);
        if (at0Var != null) {
            return at0Var;
        }
        vk0 vk0Var = vk0.R;
        bt0 bt0VarA = l46.a(y, null, new rc4(i2, str, (qj0) null), 1);
        at0 at0Var2 = (at0) concurrentHashMap.putIfAbsent(Integer.valueOf(i2), bt0VarA);
        if (at0Var2 != null) {
            bt0VarA.d(null);
            return at0Var2;
        }
        bt0VarA.start();
        return bt0VarA;
    }

    public static Object v0(String str, int i2, v54 v54Var, int i3) {
        if ((i3 & 2) != 0) {
            i2 = 8;
        }
        return l46.g(jw0.a, new ae4(i2, null, str, (i3 & 4) != 0), v54Var);
    }

    public static boolean w(int i2) {
        a0();
        return q.containsKey(Integer.valueOf(i2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (defpackage.ix2.b(r0, r5) != false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean w0(java.lang.String r7, int r8, boolean r9) {
        /*
            boolean r0 = P(r8, r7)
            r1 = 0
            if (r0 == 0) goto L9
            goto L73
        L9:
            org.clipbox.player.ClipBoxApplication r0 = org.clipbox.player.ClipBoxApplication.Z
            org.clipbox.player.ClipBoxApplication r0 = defpackage.r66.c()
            r2 = 1
            j93 r3 = defpackage.j93.a     // Catch: java.lang.Throwable -> L17
            boolean r3 = defpackage.j93.h0(r0)     // Catch: java.lang.Throwable -> L17
            goto L18
        L17:
            r3 = r2
        L18:
            java.util.List r4 = defpackage.ix2.a     // Catch: java.lang.Throwable -> L1f
            boolean r4 = defpackage.ix2.h(r0)     // Catch: java.lang.Throwable -> L1f
            goto L20
        L1f:
            r4 = r1
        L20:
            if (r3 == 0) goto L25
            if (r4 != 0) goto L25
            goto L74
        L25:
            a0()
            java.util.concurrent.ConcurrentHashMap r5 = defpackage.me4.q
            java.lang.Integer r6 = java.lang.Integer.valueOf(r8)
            java.lang.Object r5 = r5.get(r6)
            java.lang.String r5 = (java.lang.String) r5
            if (r3 != 0) goto L3d
            boolean r6 = S(r5)
            if (r6 == 0) goto L3d
            goto L73
        L3d:
            if (r9 == 0) goto L53
            if (r3 != 0) goto L53
            if (r5 != 0) goto L53
            java.lang.Integer r3 = java.lang.Integer.valueOf(r8)
            qw2 r6 = new qw2
            r6.<init>(r3, r7)
            java.util.List r3 = defpackage.v66.p(r6)
            K0(r3)
        L53:
            if (r4 == 0) goto L74
            if (r5 == 0) goto L5f
            java.util.List r3 = defpackage.ix2.a
            boolean r0 = defpackage.ix2.b(r0, r5)
            if (r0 == 0) goto L74
        L5f:
            if (r9 == 0) goto L73
            if (r5 != 0) goto L73
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            qw2 r9 = new qw2
            r9.<init>(r8, r7)
            java.util.List r7 = defpackage.v66.p(r9)
            K0(r7)
        L73:
            return r1
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me4.w0(java.lang.String, int, boolean):boolean");
    }

    public static String x(int i2) {
        return h.contains(Integer.valueOf(i2)) ? "" : M();
    }

    public static boolean x0(TmdbMovie tmdbMovie, String str) {
        return (c24.J(tmdbMovie.getOriginalTitle()) || !xv1.a(tmdbMovie.getTitle(), tmdbMovie.getOriginalTitle()) || c24.J(tmdbMovie.getOriginalLanguage()) || xv1.a(tmdbMovie.getOriginalLanguage(), TranslateLanguage.ENGLISH) || xv1.a(tmdbMovie.getOriginalLanguage(), str)) ? false : true;
    }

    public static String y() {
        j93 j93Var = j93.a;
        ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
        String strB = j93.B(r66.c());
        if (strB.equals("system")) {
            strB = g62.d().getLanguage();
        }
        xv1.c(strB);
        String lowerCase = c24.j0(strB, '-').toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != 3241) {
            if (iHashCode != 3365) {
                if (iHashCode != 3374) {
                    if (iHashCode != 3391) {
                        if (iHashCode != 3518) {
                            if (iHashCode != 3588) {
                                if (iHashCode == 3886 && lowerCase.equals(TranslateLanguage.CHINESE)) {
                                    return "zh-CN";
                                }
                            } else if (lowerCase.equals(TranslateLanguage.PORTUGUESE)) {
                                return "pt-BR";
                            }
                        } else if (lowerCase.equals(TranslateLanguage.DUTCH)) {
                            return "nl-NL";
                        }
                    } else if (lowerCase.equals("ji")) {
                        return "yi";
                    }
                } else if (lowerCase.equals("iw")) {
                    return TranslateLanguage.HEBREW;
                }
            } else if (lowerCase.equals("in")) {
                return TranslateLanguage.INDONESIAN;
            }
        } else if (lowerCase.equals(TranslateLanguage.ENGLISH)) {
            return "en-US";
        }
        return lowerCase;
    }

    public static Object z(int i2, String str, qj0 qj0Var) {
        return l46.g(jw0.b, new tc4(i2, str, null), qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A0(int i2, sj0 sj0Var) {
        de4 de4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof de4) {
            de4Var = (de4) sj0Var;
            int i3 = de4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                de4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                de4Var = new de4(this, sj0Var);
            }
        } else {
            de4Var = new de4(this, sj0Var);
        }
        Object objJ = de4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = de4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            de4Var.R = this;
            de4Var.S = this;
            de4Var.V = 1;
            objJ = J(3, de4Var, "/trending/all/week", "&page=" + i2);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = de4Var.S;
        me4Var2 = de4Var.R;
        o56.d(objJ);
        List listM0 = m0(me4Var, (tw1) objJ);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        de4Var.R = null;
        de4Var.S = null;
        de4Var.V = 2;
        Object objD = me4Var2.D(arrayList, de4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B0(int i2, sj0 sj0Var) {
        ee4 ee4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof ee4) {
            ee4Var = (ee4) sj0Var;
            int i3 = ee4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ee4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                ee4Var = new ee4(this, sj0Var);
            }
        } else {
            ee4Var = new ee4(this, sj0Var);
        }
        Object objJ = ee4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = ee4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            ee4Var.R = this;
            ee4Var.S = this;
            ee4Var.V = 1;
            objJ = J(3, ee4Var, "/trending/movie/week", "&page=" + i2);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = ee4Var.S;
        me4Var2 = ee4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "movie");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        ee4Var.R = null;
        ee4Var.S = null;
        ee4Var.V = 2;
        Object objD = me4Var2.D(arrayList, ee4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object C(int i2, sj0 sj0Var, String str) {
        vc4 vc4Var;
        if (sj0Var instanceof vc4) {
            vc4Var = (vc4) sj0Var;
            int i3 = vc4Var.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vc4Var.T = i3 - Integer.MIN_VALUE;
            } else {
                vc4Var = new vc4(this, sj0Var);
            }
        } else {
            vc4Var = new vc4(this, sj0Var);
        }
        vc4 vc4Var2 = vc4Var;
        Object objH = vc4Var2.R;
        tk0 tk0Var = tk0.R;
        int i4 = vc4Var2.T;
        if (i4 == 0) {
            o56.d(objH);
            String strO = t00.o(xv1.a(str, "tv") ? "/tv/" : "/movie/", i2, "/external_ids");
            vc4Var2.T = 1;
            objH = H(this, strO, null, null, 0, vc4Var2, 14);
            if (objH == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objH);
        }
        tw1 tw1Var = (tw1) objH;
        if (tw1Var == null) {
            return null;
        }
        String strW = tw1Var.w("imdb_id", "");
        xv1.c(strW);
        if (k24.u(strW, "tt", false)) {
            return strW;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C0(int i2, sj0 sj0Var) {
        fe4 fe4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof fe4) {
            fe4Var = (fe4) sj0Var;
            int i3 = fe4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fe4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                fe4Var = new fe4(this, sj0Var);
            }
        } else {
            fe4Var = new fe4(this, sj0Var);
        }
        Object objJ = fe4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = fe4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            fe4Var.R = this;
            fe4Var.S = this;
            fe4Var.V = 1;
            objJ = J(3, fe4Var, "/trending/tv/week", "&page=" + i2);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = fe4Var.S;
        me4Var2 = fe4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "tv");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        fe4Var.R = null;
        fe4Var.S = null;
        fe4Var.V = 2;
        Object objD = me4Var2.D(arrayList, fe4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(List list, sj0 sj0Var) {
        xc4 xc4Var;
        me4 me4Var;
        if (sj0Var instanceof xc4) {
            xc4Var = (xc4) sj0Var;
            int i2 = xc4Var.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xc4Var.U = i2 - Integer.MIN_VALUE;
            } else {
                xc4Var = new xc4(this, sj0Var);
            }
        } else {
            xc4Var = new xc4(this, sj0Var);
        }
        Object objE = xc4Var.S;
        tk0 tk0Var = tk0.R;
        int i3 = xc4Var.U;
        if (i3 == 0) {
            o56.d(objE);
            xc4Var.R = this;
            xc4Var.U = 1;
            objE = E(list, xc4Var);
            if (objE != tk0Var) {
                me4Var = this;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objE);
            return objE;
        }
        me4Var = xc4Var.R;
        o56.d(objE);
        xc4Var.R = null;
        xc4Var.U = 2;
        Object objL0 = me4Var.L0((List) objE, xc4Var);
        return objL0 == tk0Var ? tk0Var : objL0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D0(int i2, int i3, sj0 sj0Var) {
        ge4 ge4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof ge4) {
            ge4Var = (ge4) sj0Var;
            int i4 = ge4Var.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ge4Var.V = i4 - Integer.MIN_VALUE;
            } else {
                ge4Var = new ge4(this, sj0Var);
            }
        } else {
            ge4Var = new ge4(this, sj0Var);
        }
        Object objJ = ge4Var.T;
        tk0 tk0Var = tk0.R;
        int i5 = ge4Var.V;
        if (i5 == 0) {
            o56.d(objJ);
            StringBuilder sbH = u95.h("&with_genres=", "&sort_by=popularity.desc", M(), "&page=", i2);
            sbH.append(i3);
            String string = sbH.toString();
            ge4Var.R = this;
            ge4Var.S = this;
            ge4Var.V = 1;
            objJ = J(3, ge4Var, "/discover/tv", string);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = ge4Var.S;
        me4Var2 = ge4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "tv");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        ge4Var.R = null;
        ge4Var.S = null;
        ge4Var.V = 2;
        Object objD = me4Var2.D(arrayList, ge4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x014c  */
    /* JADX WARN: Code duplicated, block: B:67:0x014f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0153  */
    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x015a  */
    /* JADX WARN: Code duplicated, block: B:73:0x015d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0174 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final Object E(List list, sj0 sj0Var) {
        yc4 yc4Var;
        ArrayList arrayList;
        ClipBoxApplication clipBoxApplicationC;
        ?? H0;
        ?? H2;
        int i2;
        int i3;
        ?? r10;
        ?? r9;
        ?? r20;
        ?? r21;
        ?? r22;
        Object objB;
        if (sj0Var instanceof yc4) {
            yc4Var = (yc4) sj0Var;
            int i4 = yc4Var.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                yc4Var.Y = i4 - Integer.MIN_VALUE;
            } else {
                yc4Var = new yc4(this, sj0Var);
            }
        } else {
            yc4Var = new yc4(this, sj0Var);
        }
        Object obj = yc4Var.W;
        tk0 tk0Var = tk0.R;
        int i5 = yc4Var.Y;
        if (i5 == 0) {
            o56.d(obj);
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!W((TmdbMovie) obj2)) {
                    arrayList.add(obj2);
                }
            }
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            clipBoxApplicationC = r66.c();
            try {
                j93 j93Var = j93.a;
                H0 = j93.h0(clipBoxApplicationC);
            } catch (Throwable unused) {
                H0 = 1;
            }
            try {
                List list2 = ix2.a;
                H2 = ix2.h(clipBoxApplicationC);
            } catch (Throwable unused2) {
                H2 = 0;
            }
            if ((H0 != 0 && H2 == 0) || arrayList.isEmpty()) {
                return arrayList;
            }
            a0();
            i2 = (H0 == 0 && H2 == 0) ? 1 : 0;
            if (H2 != 0) {
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj3 = arrayList.get(i6);
                    i6++;
                    if (q.get(new Integer(((TmdbMovie) obj3).getId())) == null) {
                        arrayList2.add(obj3);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                int size2 = arrayList2.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj4 = arrayList2.get(i7);
                    i7++;
                    if (hashSet.add(new Integer(((TmdbMovie) obj4).getId()))) {
                        arrayList3.add(obj4);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList(kc0.B(arrayList3, 10));
                    int size3 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        Object obj5 = arrayList3.get(i8);
                        i8++;
                        TmdbMovie tmdbMovie = (TmdbMovie) obj5;
                        arrayList4.add(u(tmdbMovie.getId(), tmdbMovie.getMediaType()));
                    }
                    i3 = 1;
                    oc4 oc4Var = new oc4(arrayList4, null, i3);
                    yc4Var.R = arrayList;
                    yc4Var.S = clipBoxApplicationC;
                    yc4Var.T = H0;
                    yc4Var.U = H2;
                    yc4Var.V = i2;
                    yc4Var.Y = 1;
                    r9 = H2;
                    r10 = H0;
                    if (d96.f(2500L, oc4Var, yc4Var) != tk0Var) {
                    }
                    return tk0Var;
                }
                i3 = 1;
                r9 = H2;
                r10 = H0;
            }
            ClipBoxApplication clipBoxApplication2 = clipBoxApplicationC;
            ArrayList arrayList5 = arrayList;
            if (i2 != 0) {
                r20 = i3;
            } else {
                r20 = 0;
            }
            if (r9 != 0) {
                r21 = i3;
            } else {
                r21 = 0;
            }
            if (r10 != 0) {
                r22 = i3;
            } else {
                r22 = 0;
            }
            ad4 ad4Var = new ad4(arrayList5, r20, r21, r22, clipBoxApplication2, null);
            yc4Var.R = null;
            yc4Var.S = null;
            yc4Var.Y = 2;
            objB = e86.b(ad4Var, yc4Var);
            if (objB == tk0Var) {
                return tk0Var;
            }
            return objB;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return obj;
        }
        i2 = yc4Var.V;
        H2 = yc4Var.U;
        H0 = yc4Var.T;
        clipBoxApplicationC = yc4Var.S;
        arrayList = yc4Var.R;
        o56.d(obj);
        i3 = 1;
        r9 = H2;
        r10 = H0;
        ClipBoxApplication clipBoxApplication3 = clipBoxApplicationC;
        ArrayList arrayList6 = arrayList;
        if (i2 != 0) {
            r20 = i3;
        } else {
            r20 = 0;
        }
        if (r9 != 0) {
            r21 = i3;
        } else {
            r21 = 0;
        }
        if (r10 != 0) {
            r22 = i3;
        } else {
            r22 = 0;
        }
        ad4 ad4Var2 = new ad4(arrayList6, r20, r21, r22, clipBoxApplication3, null);
        yc4Var.R = null;
        yc4Var.S = null;
        yc4Var.Y = 2;
        objB = e86.b(ad4Var2, yc4Var);
        if (objB == tk0Var) {
            return tk0Var;
        }
        return objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E0(int i2, int i3, sj0 sj0Var) {
        he4 he4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof he4) {
            he4Var = (he4) sj0Var;
            int i4 = he4Var.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                he4Var.V = i4 - Integer.MIN_VALUE;
            } else {
                he4Var = new he4(this, sj0Var);
            }
        } else {
            he4Var = new he4(this, sj0Var);
        }
        Object objJ = he4Var.T;
        tk0 tk0Var = tk0.R;
        int i5 = he4Var.V;
        if (i5 == 0) {
            o56.d(objJ);
            StringBuilder sbH = u95.h("&with_networks=", "&sort_by=popularity.desc", e0(i2), "&page=", i2);
            sbH.append(i3);
            String string = sbH.toString();
            he4Var.R = this;
            he4Var.S = this;
            he4Var.V = 1;
            objJ = J(3, he4Var, "/discover/tv", string);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = he4Var.S;
        me4Var2 = he4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "tv");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        he4Var.R = null;
        he4Var.S = null;
        he4Var.V = 2;
        Object objD = me4Var2.D(arrayList, he4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object F(String str, sj0 sj0Var) {
        cd4 cd4Var;
        String strY;
        String str2;
        if (sj0Var instanceof cd4) {
            cd4Var = (cd4) sj0Var;
            int i2 = cd4Var.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cd4Var.U = i2 - Integer.MIN_VALUE;
            } else {
                cd4Var = new cd4(this, sj0Var);
            }
        } else {
            cd4Var = new cd4(this, sj0Var);
        }
        cd4 cd4Var2 = cd4Var;
        Object obj = cd4Var2.S;
        tk0 tk0Var = tk0.R;
        int i3 = cd4Var2.U;
        ConcurrentHashMap concurrentHashMap = n;
        if (i3 == 0) {
            o56.d(obj);
            try {
                strY = y();
            } catch (Throwable unused) {
                strY = "en-US";
            }
            String strF = sc0.f(str, "|", strY);
            Map map = (Map) concurrentHashMap.get(strF);
            if (map != null) {
                return map;
            }
            String strP = cd2.p("/genre/", str, "/list");
            cd4Var2.R = strF;
            cd4Var2.U = 1;
            Object objH = H(this, strP, null, null, 0, cd4Var2, 14);
            if (objH == tk0Var) {
                return tk0Var;
            }
            obj = objH;
            str2 = strF;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = cd4Var2.R;
            o56.d(obj);
        }
        tw1 tw1Var = (tw1) obj;
        rw1 rw1VarS = tw1Var != null ? tw1Var.s("genres") : null;
        if (rw1VarS == null) {
            return k21.R;
        }
        ArrayList arrayList = rw1VarS.R;
        HashMap map2 = new HashMap(arrayList.size());
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            tw1 tw1VarJ = rw1VarS.j(i4);
            if (tw1VarJ != null) {
                String strW = tw1VarJ.w("name", "");
                xv1.c(strW);
                if (c24.J(strW) || strW.equals("null")) {
                    strW = null;
                }
                if (strW != null) {
                    map2.put(new Integer(tw1VarJ.r(0, TranslateLanguage.INDONESIAN)), strW);
                }
            }
        }
        if (!map2.isEmpty()) {
            concurrentHashMap.put(str2, map2);
            try {
                tw1 tw1Var2 = new tw1();
                for (Map.Entry entry : map2.entrySet()) {
                    tw1Var2.y((String) entry.getValue(), String.valueOf(((Number) entry.getKey()).intValue()));
                }
                ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
                r66.c().getSharedPreferences("tmdb_genre_names", 0).edit().putString(str2, tw1Var2.toString()).apply();
            } catch (Throwable th) {
                o56.a(th);
            }
        }
        return map2;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20801. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    public final java.lang.Object G0(int r36, int r37, defpackage.sj0 r38) {
        /*
            Method dump skipped, instruction units count: 2080
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me4.G0(int, int, sj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object J(int i2, sj0 sj0Var, String str, String str2) {
        ed4 ed4Var;
        int i3;
        String str3;
        String str4;
        me4 me4Var;
        Throwable th;
        tw1 tw1Var;
        if (sj0Var instanceof ed4) {
            ed4Var = (ed4) sj0Var;
            int i4 = ed4Var.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ed4Var.X = i4 - Integer.MIN_VALUE;
            } else {
                ed4Var = new ed4(this, sj0Var);
            }
        } else {
            ed4Var = new ed4(this, sj0Var);
        }
        ed4 ed4Var2 = ed4Var;
        Object objH = ed4Var2.V;
        tk0 tk0Var = tk0.R;
        int i5 = ed4Var2.X;
        if (i5 == 0) {
            o56.d(objH);
            ed4Var2.R = this;
            ed4Var2.S = str;
            ed4Var2.T = str2;
            ed4Var2.U = i2;
            ed4Var2.X = 1;
            i3 = i2;
            str3 = str;
            str4 = str2;
            objH = H(this, str3, str4, null, i3, ed4Var2, 4);
            if (objH != tk0Var) {
                me4Var = this;
            }
        }
        if (i5 == 1) {
            int i6 = ed4Var2.U;
            String str5 = ed4Var2.T;
            String str6 = ed4Var2.S;
            me4Var = (me4) ed4Var2.R;
            o56.d(objH);
            i3 = i6;
            str3 = str6;
            str4 = str5;
        } else {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tw1Var = (tw1) ed4Var2.R;
            try {
                o56.d(objH);
                return tw1Var;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        o56.a(th);
        return tw1Var;
        tw1 tw1Var2 = (tw1) objH;
        if (tw1Var2 == null) {
            return null;
        }
        try {
            ed4Var2.R = tw1Var2;
            ed4Var2.S = null;
            ed4Var2.T = null;
            ed4Var2.X = 2;
            return me4Var.Z(str3, str4, tw1Var2, i3, ed4Var2) == tk0Var ? tk0Var : tw1Var2;
        } catch (Throwable th3) {
            th = th3;
            tw1Var = tw1Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J0(ArrayList arrayList, sj0 sj0Var) {
        je4 je4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof je4) {
            je4Var = (je4) sj0Var;
            int i2 = je4Var.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                je4Var.V = i2 - Integer.MIN_VALUE;
            } else {
                je4Var = new je4(this, sj0Var);
            }
        } else {
            je4Var = new je4(this, sj0Var);
        }
        Object obj = je4Var.T;
        tk0 tk0Var = tk0.R;
        int i3 = je4Var.V;
        pu4 pu4Var = pu4.a;
        qj0 qj0Var = null;
        int i4 = 2;
        if (i3 == 0) {
            o56.d(obj);
            zq0 zq0Var = jw0.b;
            ki kiVar = new ki(i4, 10, qj0Var);
            je4Var.R = this;
            je4Var.S = arrayList;
            je4Var.V = 1;
            if (l46.g(zq0Var, kiVar, je4Var) != tk0Var) {
                me4Var = this;
            }
            return tk0Var;
        }
        if (i3 == 1) {
            arrayList = je4Var.S;
            me4Var = je4Var.R;
            o56.d(obj);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            me4Var2 = je4Var.R;
            o56.d(obj);
        }
        me4Var2.getClass();
        s0();
        return pu4Var;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayList.get(i5);
            i5++;
            if (q.get(((qw2) obj2).R) == null) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            return pu4Var;
        }
        j3 j3Var = new j3(arrayList2, qj0Var, 29);
        je4Var.R = me4Var;
        je4Var.S = null;
        je4Var.V = 2;
        if (e86.b(j3Var, je4Var) != tk0Var) {
            me4Var2 = me4Var;
            me4Var2.getClass();
            s0();
            return pu4Var;
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007f  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x0112  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131 A[LOOP:1: B:50:0x012f->B:51:0x0131, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x014e  */
    /* JADX WARN: Code duplicated, block: B:60:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x010c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f4 -> B:39:0x0100). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object K(java.lang.String r18, int r19, int r20, int r21, defpackage.sj0 r22) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me4.K(java.lang.String, int, int, int, sj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object L0(List list, sj0 sj0Var) {
        ke4 ke4Var;
        Object objA;
        Map map;
        boolean z2;
        List<TmdbMovie> list2 = list;
        if (sj0Var instanceof ke4) {
            ke4Var = (ke4) sj0Var;
            int i2 = ke4Var.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ke4Var.V = i2 - Integer.MIN_VALUE;
            } else {
                ke4Var = new ke4(this, sj0Var);
            }
        } else {
            ke4Var = new ke4(this, sj0Var);
        }
        Object obj = ke4Var.T;
        tk0 tk0Var = tk0.R;
        int i3 = ke4Var.V;
        if (i3 == 0) {
            o56.d(obj);
            try {
                objA = y();
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            boolean z3 = objA instanceof dm3;
            Object obj2 = objA;
            if (z3) {
                obj2 = "en-US";
            }
            String strJ0 = c24.j0((String) obj2, '-');
            if (strJ0.equals(TranslateLanguage.ENGLISH) || list2.isEmpty()) {
                return list2;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list2) {
                if (x0((TmdbMovie) obj3, strJ0)) {
                    arrayList.add(obj3);
                }
            }
            if (arrayList.isEmpty()) {
                return list2;
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i4 = 0;
            while (true) {
                z2 = false;
                if (i4 >= size) {
                    break;
                }
                Object obj4 = arrayList.get(i4);
                i4++;
                TmdbMovie tmdbMovie = (TmdbMovie) obj4;
                String str = (String) P.get(B(tmdbMovie.getId(), tmdbMovie.getMediaType()));
                qw2 qw2Var = str != null ? new qw2(new Integer(tmdbMovie.getId()), str) : null;
                if (qw2Var != null) {
                    arrayList2.add(qw2Var);
                }
            }
            Map mapK = q82.k(arrayList2);
            le4 le4Var = new le4(arrayList, mapK, z2 ? 1 : 0, 1);
            ke4Var.R = list2;
            ke4Var.S = mapK;
            ke4Var.V = 1;
            Object objB = e86.b(le4Var, ke4Var);
            if (objB == tk0Var) {
                return tk0Var;
            }
            map = mapK;
            obj = objB;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Map map2 = ke4Var.S;
            List list3 = ke4Var.R;
            o56.d(obj);
            map = map2;
            list2 = list3;
        }
        LinkedHashMap linkedHashMapH = q82.h(map, (Map) obj);
        ArrayList arrayList3 = new ArrayList(kc0.B(list2, 10));
        for (TmdbMovie tmdbMovieCopy : list2) {
            String str2 = (String) linkedHashMapH.get(new Integer(tmdbMovieCopy.getId()));
            if (str2 != null && !c24.J(str2) && !str2.equals(tmdbMovieCopy.getTitle())) {
                tmdbMovieCopy = tmdbMovieCopy.copy((8189 & 1) != 0 ? tmdbMovieCopy.id : 0, (8189 & 2) != 0 ? tmdbMovieCopy.title : str2, (8189 & 4) != 0 ? tmdbMovieCopy.posterPath : null, (8189 & 8) != 0 ? tmdbMovieCopy.backdropPath : null, (8189 & 16) != 0 ? tmdbMovieCopy.overview : null, (8189 & 32) != 0 ? tmdbMovieCopy.releaseDate : null, (8189 & 64) != 0 ? tmdbMovieCopy.voteAverage : 0.0d, (8189 & 128) != 0 ? tmdbMovieCopy.mediaType : null, (8189 & 256) != 0 ? tmdbMovieCopy.genreIds : null, (8189 & 512) != 0 ? tmdbMovieCopy.voteCount : 0, (8189 & 1024) != 0 ? tmdbMovieCopy.adult : false, (8189 & 2048) != 0 ? tmdbMovieCopy.originalLanguage : null, (8189 & 4096) != 0 ? tmdbMovieCopy.originalTitle : null);
            }
            arrayList3.add(tmdbMovieCopy);
        }
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object Z(String str, String str2, tw1 tw1Var, int i2, sj0 sj0Var) {
        hd4 hd4Var;
        Object objA;
        rw1 rw1VarS;
        String str3;
        me4 me4Var;
        String str4;
        int i3;
        rw1 rw1Var;
        String str5;
        String str6;
        if (sj0Var instanceof hd4) {
            hd4Var = (hd4) sj0Var;
            int i4 = hd4Var.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                hd4Var.V = i4 - Integer.MIN_VALUE;
            } else {
                hd4Var = new hd4(this, sj0Var);
            }
        } else {
            hd4Var = new hd4(this, sj0Var);
        }
        Object objG = hd4Var.T;
        tk0 tk0Var = tk0.R;
        int i5 = hd4Var.V;
        String str7 = "name";
        ConcurrentHashMap concurrentHashMap = P;
        if (i5 == 0) {
            o56.d(objG);
            try {
                objA = y();
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = "en-US";
            }
            String strJ0 = c24.j0((String) objA, '-');
            if (!strJ0.equals(TranslateLanguage.ENGLISH) && (rw1VarS = tw1Var.s("results")) != null) {
                String str8 = c24.w(str, "/tv", false) ? "tv" : "movie";
                int size = rw1VarS.R.size();
                int i6 = 0;
                int i7 = 0;
                while (i7 < size) {
                    int i8 = size;
                    tw1 tw1VarJ = rw1VarS.j(i7);
                    if (tw1VarJ == null) {
                        str5 = str7;
                        i3 = i7;
                        rw1Var = rw1VarS;
                    } else {
                        i3 = i7;
                        String strW = tw1VarJ.w("original_title", "");
                        if (c24.J(strW)) {
                            strW = tw1VarJ.w("original_name", "");
                        }
                        rw1Var = rw1VarS;
                        String strW2 = tw1VarJ.w("original_language", "");
                        xv1.c(strW);
                        if (c24.J(strW)) {
                            str5 = str7;
                        } else {
                            String strW3 = tw1VarJ.w("title", "");
                            if (c24.J(strW3)) {
                                strW3 = tw1VarJ.w(str7, "");
                            }
                            str5 = str7;
                            if (xv1.a(strW3, strW)) {
                                xv1.c(strW2);
                                if (!c24.J(strW2) && !strW2.equals(TranslateLanguage.ENGLISH) && !strW2.equals(strJ0)) {
                                    String strW4 = tw1VarJ.w("media_type", "");
                                    if (c24.J(strW4)) {
                                        strW4 = str8;
                                    }
                                    if (concurrentHashMap.get(B(tw1VarJ.r(0, TranslateLanguage.INDONESIAN), strW4)) == null) {
                                        i6++;
                                    }
                                }
                            }
                        }
                    }
                    i7 = i3 + 1;
                    size = i8;
                    rw1VarS = rw1Var;
                    str7 = str5;
                }
                str3 = str7;
                if (i6 >= 2) {
                    hd4Var.R = this;
                    hd4Var.S = str8;
                    hd4Var.V = 1;
                    objG = l46.g(jw0.b, new dd4(i2, "en-US", str2, str, null), hd4Var);
                    if (objG == tk0Var) {
                        return tk0Var;
                    }
                    me4Var = this;
                    str4 = str8;
                }
            }
            return pu4.a;
        }
        if (i5 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str4 = hd4Var.S;
        me4Var = hd4Var.R;
        o56.d(objG);
        str3 = "name";
        tw1 tw1Var2 = (tw1) objG;
        rw1 rw1VarS2 = tw1Var2 != null ? tw1Var2.s("results") : null;
        if (rw1VarS2 != null) {
            int size2 = rw1VarS2.R.size();
            int i9 = 0;
            while (i9 < size2) {
                tw1 tw1VarJ2 = rw1VarS2.j(i9);
                if (tw1VarJ2 == null) {
                    str6 = str3;
                } else {
                    String strW5 = tw1VarJ2.w("title", "");
                    if (c24.J(strW5)) {
                        str6 = str3;
                        strW5 = tw1VarJ2.w(str6, "");
                    } else {
                        str6 = str3;
                    }
                    xv1.c(strW5);
                    if (!c24.J(strW5)) {
                        String strW6 = tw1VarJ2.w("media_type", "");
                        if (c24.J(strW6)) {
                            strW6 = str4;
                        }
                        xv1.e(strW6, "learnEnglishTitles$typeOf(...)");
                        int iR = tw1VarJ2.r(0, TranslateLanguage.INDONESIAN);
                        me4Var.getClass();
                        concurrentHashMap.put(B(iR, strW6), strW5);
                    }
                    i9++;
                    str3 = str6;
                }
                i9++;
                str3 = str6;
            }
        }
        return pu4.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable b0(int i2, sj0 sj0Var, String str) {
        id4 id4Var;
        rw1 rw1VarS;
        tw1 tw1VarT;
        if (sj0Var instanceof id4) {
            id4Var = (id4) sj0Var;
            int i3 = id4Var.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                id4Var.T = i3 - Integer.MIN_VALUE;
            } else {
                id4Var = new id4(this, sj0Var);
            }
        } else {
            id4Var = new id4(this, sj0Var);
        }
        id4 id4Var2 = id4Var;
        Object objH = id4Var2.R;
        tk0 tk0Var = tk0.R;
        int i4 = id4Var2.T;
        if (i4 == 0) {
            o56.d(objH);
            String strO = t00.o(xv1.a(str, "tv") ? "/tv/" : "/movie/", i2, "/translations");
            id4Var2.T = 1;
            objH = H(this, strO, null, null, 0, id4Var2, 14);
            if (objH == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objH);
        }
        tw1 tw1Var = (tw1) objH;
        if (tw1Var == null || (rw1VarS = tw1Var.s("translations")) == null) {
            return k21.R;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = rw1VarS.R.size();
        for (int i5 = 0; i5 < size; i5++) {
            tw1 tw1VarJ = rw1VarS.j(i5);
            if (tw1VarJ != null) {
                String strW = tw1VarJ.w("iso_639_1", "");
                xv1.c(strW);
                if (c24.J(strW)) {
                    strW = null;
                }
                if (strW != null && (tw1VarT = tw1VarJ.t("data")) != null) {
                    String strW2 = tw1VarT.w("title", "");
                    if (c24.J(strW2)) {
                        strW2 = tw1VarT.w("name", "");
                    }
                    xv1.c(strW2);
                    if (!c24.J(strW2)) {
                        linkedHashMap.putIfAbsent(strW, strW2);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c0(int i2, int i3, sj0 sj0Var) {
        jd4 jd4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof jd4) {
            jd4Var = (jd4) sj0Var;
            int i4 = jd4Var.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jd4Var.V = i4 - Integer.MIN_VALUE;
            } else {
                jd4Var = new jd4(this, sj0Var);
            }
        } else {
            jd4Var = new jd4(this, sj0Var);
        }
        Object objJ = jd4Var.T;
        tk0 tk0Var = tk0.R;
        int i5 = jd4Var.V;
        if (i5 == 0) {
            o56.d(objJ);
            String strValueOf = (String) i.get(Integer.valueOf(i2));
            if (strValueOf == null) {
                strValueOf = String.valueOf(i2);
            }
            StringBuilder sbT = t00.t("&with_companies=", strValueOf, "&sort_by=popularity.desc", x(i2), "&page=");
            sbT.append(i3);
            String string = sbT.toString();
            jd4Var.R = this;
            jd4Var.S = this;
            jd4Var.V = 1;
            objJ = J(3, jd4Var, "/discover/movie", string);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = jd4Var.S;
        me4Var2 = jd4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "movie");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        jd4Var.R = null;
        jd4Var.S = null;
        jd4Var.V = 2;
        Object objD = me4Var2.D(arrayList, jd4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d0(int i2, int i3, sj0 sj0Var) {
        kd4 kd4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof kd4) {
            kd4Var = (kd4) sj0Var;
            int i4 = kd4Var.V;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                kd4Var.V = i4 - Integer.MIN_VALUE;
            } else {
                kd4Var = new kd4(this, sj0Var);
            }
        } else {
            kd4Var = new kd4(this, sj0Var);
        }
        Object objJ = kd4Var.T;
        tk0 tk0Var = tk0.R;
        int i5 = kd4Var.V;
        if (i5 == 0) {
            o56.d(objJ);
            StringBuilder sbH = u95.h("&with_genres=", "&sort_by=popularity.desc", M(), "&page=", i2);
            sbH.append(i3);
            String string = sbH.toString();
            kd4Var.R = this;
            kd4Var.S = this;
            kd4Var.V = 1;
            objJ = J(3, kd4Var, "/discover/movie", string);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = kd4Var.S;
        me4Var2 = kd4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "movie");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        kd4Var.R = null;
        kd4Var.S = null;
        kd4Var.V = 2;
        Object objD = me4Var2.D(arrayList, kd4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f0(int i2, sj0 sj0Var) {
        ld4 ld4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof ld4) {
            ld4Var = (ld4) sj0Var;
            int i3 = ld4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ld4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                ld4Var = new ld4(this, sj0Var);
            }
        } else {
            ld4Var = new ld4(this, sj0Var);
        }
        Object objJ = ld4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = ld4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            ld4Var.R = this;
            ld4Var.S = this;
            ld4Var.V = 1;
            objJ = J(3, ld4Var, "/movie/now_playing", "&page=" + i2);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = ld4Var.S;
        me4Var2 = ld4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "movie");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        ld4Var.R = null;
        ld4Var.S = null;
        ld4Var.V = 2;
        Object objD = me4Var2.D(arrayList, ld4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g0(int i2, sj0 sj0Var) {
        md4 md4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof md4) {
            md4Var = (md4) sj0Var;
            int i3 = md4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                md4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                md4Var = new md4(this, sj0Var);
            }
        } else {
            md4Var = new md4(this, sj0Var);
        }
        Object objJ = md4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = md4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            md4Var.R = this;
            md4Var.S = this;
            md4Var.V = 1;
            objJ = J(3, md4Var, "/tv/on_the_air", "&page=" + i2);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = md4Var.S;
        me4Var2 = md4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "tv");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        md4Var.R = null;
        md4Var.S = null;
        md4Var.V = 2;
        Object objD = me4Var2.D(arrayList, md4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    public final boolean h() {
        Object objA;
        try {
            List list = ix2.a;
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            objA = Boolean.valueOf(ix2.h(r66.c()));
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        return ((Boolean) objA).booleanValue() && !p0(this);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h0(int i2, sj0 sj0Var, String str) {
        nd4 nd4Var;
        if (sj0Var instanceof nd4) {
            nd4Var = (nd4) sj0Var;
            int i3 = nd4Var.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nd4Var.T = i3 - Integer.MIN_VALUE;
            } else {
                nd4Var = new nd4(this, sj0Var);
            }
        } else {
            nd4Var = new nd4(this, sj0Var);
        }
        nd4 nd4Var2 = nd4Var;
        Object objH = nd4Var2.R;
        tk0 tk0Var = tk0.R;
        int i4 = nd4Var2.T;
        if (i4 == 0) {
            o56.d(objH);
            String strL = cd2.l(i2, xv1.a(str, "tv") ? "/tv/" : "/movie/");
            nd4Var2.T = 1;
            objH = H(this, strL, null, null, 0, nd4Var2, 14);
            if (objH == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objH);
        }
        tw1 tw1Var = (tw1) objH;
        if (tw1Var == null) {
            return null;
        }
        String strW = tw1Var.w("original_language", "");
        if (strW.length() == 2) {
            return strW;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(int i2, sj0 sj0Var) {
        mc4 mc4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof mc4) {
            mc4Var = (mc4) sj0Var;
            int i3 = mc4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mc4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                mc4Var = new mc4(this, sj0Var);
            }
        } else {
            mc4Var = new mc4(this, sj0Var);
        }
        Object objJ = mc4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = mc4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            mc4Var.R = this;
            mc4Var.S = this;
            mc4Var.V = 1;
            objJ = J(3, mc4Var, "/discover/movie", "&with_genres=16&with_original_language=ja&vote_count.gte=150&sort_by=popularity.desc&page=" + i2);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = mc4Var.S;
        me4Var2 = mc4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "movie");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        mc4Var.R = null;
        mc4Var.S = null;
        mc4Var.V = 2;
        Object objD = me4Var2.D(arrayList, mc4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c8, code lost:
    
        if (defpackage.l46.g(r11, r2, r0) == r1) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i0(int r10, defpackage.sj0 r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me4.i0(int, sj0, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(int i2, sj0 sj0Var) {
        nc4 nc4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof nc4) {
            nc4Var = (nc4) sj0Var;
            int i3 = nc4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                nc4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                nc4Var = new nc4(this, sj0Var);
            }
        } else {
            nc4Var = new nc4(this, sj0Var);
        }
        Object objJ = nc4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = nc4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            nc4Var.R = this;
            nc4Var.S = this;
            nc4Var.V = 1;
            objJ = J(3, nc4Var, "/discover/tv", "&with_genres=16&with_original_language=ja&vote_count.gte=150&sort_by=popularity.desc&page=" + i2);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = nc4Var.S;
        me4Var2 = nc4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "tv");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        nc4Var.R = null;
        nc4Var.S = null;
        nc4Var.V = 2;
        Object objD = me4Var2.D(arrayList, nc4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(int i2, sj0 sj0Var) {
        pc4 pc4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof pc4) {
            pc4Var = (pc4) sj0Var;
            int i3 = pc4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pc4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                pc4Var = new pc4(this, sj0Var);
            }
        } else {
            pc4Var = new pc4(this, sj0Var);
        }
        Object objJ = pc4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = pc4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            String str = "&sort_by=revenue.desc" + M() + "&page=" + i2;
            pc4Var.R = this;
            pc4Var.S = this;
            pc4Var.V = 1;
            objJ = J(3, pc4Var, "/discover/movie", str);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = pc4Var.S;
        me4Var2 = pc4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "movie");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        pc4Var.R = null;
        pc4Var.S = null;
        pc4Var.V = 2;
        Object objD = me4Var2.D(arrayList, pc4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n0(int i2, sj0 sj0Var) {
        qd4 qd4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof qd4) {
            qd4Var = (qd4) sj0Var;
            int i3 = qd4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                qd4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                qd4Var = new qd4(this, sj0Var);
            }
        } else {
            qd4Var = new qd4(this, sj0Var);
        }
        Object objJ = qd4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = qd4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            String str = "&sort_by=popularity.desc" + M() + "&page=" + i2;
            qd4Var.R = this;
            qd4Var.S = this;
            qd4Var.V = 1;
            objJ = J(3, qd4Var, "/discover/movie", str);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = qd4Var.S;
        me4Var2 = qd4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "movie");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        qd4Var.R = null;
        qd4Var.S = null;
        qd4Var.V = 2;
        Object objD = me4Var2.D(arrayList, qd4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o0(int i2, sj0 sj0Var) {
        rd4 rd4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof rd4) {
            rd4Var = (rd4) sj0Var;
            int i3 = rd4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                rd4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                rd4Var = new rd4(this, sj0Var);
            }
        } else {
            rd4Var = new rd4(this, sj0Var);
        }
        Object objJ = rd4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = rd4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            String str = "&sort_by=popularity.desc" + M() + "&page=" + i2;
            rd4Var.R = this;
            rd4Var.S = this;
            rd4Var.V = 1;
            objJ = J(3, rd4Var, "/discover/tv", str);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = rd4Var.S;
        me4Var2 = rd4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "tv");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        rd4Var.R = null;
        rd4Var.S = null;
        rd4Var.V = 2;
        Object objD = me4Var2.D(arrayList, rd4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:88:0x057f  */
    public final Object p(String str, int i2, String str2, ax axVar, cx cxVar, int i3, String str3, sj0 sj0Var) {
        qc4 qc4Var;
        tk0 tk0Var;
        int i4;
        tk0 tk0Var2;
        Object obj;
        int i5;
        me4 me4Var;
        lc4 lc4Var;
        me4 me4Var2;
        boolean z2;
        Integer numK;
        Integer numK2;
        if (sj0Var instanceof qc4) {
            qc4Var = (qc4) sj0Var;
            int i6 = qc4Var.X;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                qc4Var.X = i6 - Integer.MIN_VALUE;
            } else {
                qc4Var = new qc4(this, sj0Var);
            }
        } else {
            qc4Var = new qc4(this, sj0Var);
        }
        Object obj2 = qc4Var.V;
        tk0 tk0Var3 = tk0.R;
        int i7 = qc4Var.X;
        if (i7 == 0) {
            o56.d(obj2);
            lc4 lc4VarS = s(i2, str);
            if (lc4VarS == null) {
                return j21.R;
            }
            boolean z3 = lc4VarS.a;
            Locale locale = Locale.US;
            String str4 = new SimpleDateFormat("yyyy-MM-dd", locale).format(new Date());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            r(linkedHashMap, lc4VarS.b);
            r(linkedHashMap, M0(lc4VarS, str2));
            r(linkedHashMap, lc4VarS.d);
            String str5 = z3 ? "first_air_date" : "primary_release_date";
            String str6 = z3 ? "name" : "title";
            int iOrdinal = axVar.ordinal();
            if (iOrdinal == 0) {
                tk0Var = tk0Var3;
                linkedHashMap.put(TMDb3.Params.Key.SORT_BY, lc4VarS.e);
            } else if (iOrdinal != 1) {
                tk0Var = tk0Var3;
                if (iOrdinal == 2) {
                    int i8 = 5;
                    linkedHashMap.put(TMDb3.Params.Key.SORT_BY, str5.concat(".desc"));
                    if (!linkedHashMap.containsKey(str5.concat(".lte"))) {
                        String strConcat = str5.concat(".lte");
                        xv1.c(str4);
                        linkedHashMap.put(strConcat, str4);
                    }
                    if (lc4VarS.a()) {
                        i8 = 3;
                    } else if (!z3) {
                        i8 = 10;
                    }
                    q(linkedHashMap, i8);
                    CharSequence charSequence = (CharSequence) linkedHashMap.get(TMDb3.Params.Key.WITH_ORIGINAL_LANGUAGE);
                    if ((charSequence == null || charSequence.length() == 0) && str3 == null) {
                        String strM = M();
                        linkedHashMap.put(TMDb3.Params.Key.WITH_ORIGINAL_LANGUAGE, c24.e0(strM, '=', strM));
                    }
                } else if (iOrdinal == 3) {
                    linkedHashMap.put(TMDb3.Params.Key.SORT_BY, str5.concat(".asc"));
                    q(linkedHashMap, 10);
                } else if (iOrdinal == 4) {
                    linkedHashMap.put(TMDb3.Params.Key.SORT_BY, str6.concat(".asc"));
                    q(linkedHashMap, 10);
                } else if (iOrdinal == 5) {
                    linkedHashMap.put(TMDb3.Params.Key.SORT_BY, str6.concat(".desc"));
                    q(linkedHashMap, 10);
                }
            } else {
                tk0Var = tk0Var3;
                linkedHashMap.put(TMDb3.Params.Key.SORT_BY, "vote_average.desc");
                q(linkedHashMap, lc4VarS.g != null ? 30 : z3 ? 100 : MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
            }
            if (cxVar != null) {
                linkedHashMap.put(str5.concat(".gte"), String.format(locale, "%04d-01-01", Arrays.copyOf(new Object[]{new Integer(cxVar.a)}, 1)));
                String str7 = String.format(locale, "%04d-12-31", Arrays.copyOf(new Object[]{new Integer(cxVar.b)}, 1));
                String strConcat2 = str5.concat(".lte");
                String str8 = (String) linkedHashMap.get(str5.concat(".lte"));
                if (str8 != null && str8.compareTo(str7) <= 0) {
                    str7 = str8;
                }
                linkedHashMap.put(strConcat2, str7);
            }
            if (str3 != null) {
                Pattern patternCompile = Pattern.compile("[A-Z]{2}");
                xv1.e(patternCompile, "compile(...)");
                String str9 = patternCompile.matcher(str3).matches() ? str3 : null;
                if (str9 != null) {
                    linkedHashMap.put(TMDb3.Params.Key.WITH_ORIGIN_COUNTRY, str9);
                    Object obj3 = linkedHashMap.get(TMDb3.Params.Key.WITH_ORIGINAL_LANGUAGE);
                    String strM2 = M();
                    if (xv1.a(obj3, c24.e0(strM2, '=', strM2))) {
                        linkedHashMap.remove(TMDb3.Params.Key.WITH_ORIGINAL_LANGUAGE);
                    }
                    List list = ex.a;
                    String str10 = (String) q82.e(new qw2("US", TranslateLanguage.ENGLISH), new qw2("GB", TranslateLanguage.ENGLISH), new qw2("CA", TranslateLanguage.ENGLISH), new qw2("AU", TranslateLanguage.ENGLISH), new qw2("NZ", TranslateLanguage.ENGLISH), new qw2("IE", TranslateLanguage.ENGLISH), new qw2("ZA", TranslateLanguage.ENGLISH), new qw2("NG", TranslateLanguage.ENGLISH), new qw2("GH", TranslateLanguage.ENGLISH), new qw2("JM", TranslateLanguage.ENGLISH), new qw2("TT", TranslateLanguage.ENGLISH), new qw2("PR", TranslateLanguage.SPANISH), new qw2("FR", TranslateLanguage.FRENCH), new qw2("DE", TranslateLanguage.GERMAN), new qw2("AT", TranslateLanguage.GERMAN), new qw2("NL", TranslateLanguage.DUTCH), new qw2("DK", TranslateLanguage.DANISH), new qw2("SE", TranslateLanguage.SWEDISH), new qw2("NO", TranslateLanguage.NORWEGIAN), new qw2("FI", TranslateLanguage.FINNISH), new qw2("IS", TranslateLanguage.ICELANDIC), new qw2("EE", TranslateLanguage.ESTONIAN), new qw2("LV", TranslateLanguage.LATVIAN), new qw2("LT", TranslateLanguage.LITHUANIAN), new qw2("PL", TranslateLanguage.POLISH), new qw2("CZ", TranslateLanguage.CZECH), new qw2("SK", TranslateLanguage.SLOVAK), new qw2("HU", TranslateLanguage.HUNGARIAN), new qw2("RO", TranslateLanguage.ROMANIAN), new qw2("BG", TranslateLanguage.BULGARIAN), new qw2("GR", TranslateLanguage.GREEK), new qw2("CY", TranslateLanguage.GREEK), new qw2("HR", TranslateLanguage.CROATIAN), new qw2("RS", "sr"), new qw2("BA", "bs"), new qw2("SI", TranslateLanguage.SLOVENIAN), new qw2("UA", TranslateLanguage.UKRAINIAN), new qw2("RU", TranslateLanguage.RUSSIAN), new qw2("BY", TranslateLanguage.RUSSIAN), new qw2("KZ", "kk"), new qw2("GE", TranslateLanguage.GEORGIAN), new qw2("IT", TranslateLanguage.ITALIAN), new qw2("ES", TranslateLanguage.SPANISH), new qw2("PT", TranslateLanguage.PORTUGUESE), new qw2("TR", TranslateLanguage.TURKISH), new qw2("IL", TranslateLanguage.HEBREW), new qw2("IR", TranslateLanguage.PERSIAN), new qw2("EG", TranslateLanguage.ARABIC), new qw2("SA", TranslateLanguage.ARABIC), new qw2("AE", TranslateLanguage.ARABIC), new qw2("MA", TranslateLanguage.ARABIC), new qw2("DZ", TranslateLanguage.ARABIC), new qw2("TN", TranslateLanguage.ARABIC), new qw2("LB", TranslateLanguage.ARABIC), new qw2("SY", TranslateLanguage.ARABIC), new qw2("JO", TranslateLanguage.ARABIC), new qw2("IQ", TranslateLanguage.ARABIC), new qw2("KW", TranslateLanguage.ARABIC), new qw2("QA", TranslateLanguage.ARABIC), new qw2("KE", TranslateLanguage.SWAHILI), new qw2("TZ", TranslateLanguage.SWAHILI), new qw2("UG", TranslateLanguage.ENGLISH), new qw2("ET", "am"), new qw2("SN", TranslateLanguage.FRENCH), new qw2("IN", TranslateLanguage.HINDI), new qw2("PK", TranslateLanguage.URDU), new qw2("BD", TranslateLanguage.BENGALI), new qw2("NP", "ne"), new qw2("CN", TranslateLanguage.CHINESE), new qw2("TW", TranslateLanguage.CHINESE), new qw2("HK", "cn"), new qw2("JP", TranslateLanguage.JAPANESE), new qw2("KR", TranslateLanguage.KOREAN), new qw2("TH", TranslateLanguage.THAI), new qw2("VN", TranslateLanguage.VIETNAMESE), new qw2("ID", TranslateLanguage.INDONESIAN), new qw2("MY", TranslateLanguage.MALAY), new qw2("PH", TranslateLanguage.TAGALOG), new qw2("MX", TranslateLanguage.SPANISH), new qw2("AR", TranslateLanguage.SPANISH), new qw2("CO", TranslateLanguage.SPANISH), new qw2("CL", TranslateLanguage.SPANISH), new qw2("PE", TranslateLanguage.SPANISH), new qw2("VE", TranslateLanguage.SPANISH), new qw2("CU", TranslateLanguage.SPANISH), new qw2("UY", TranslateLanguage.SPANISH), new qw2("EC", TranslateLanguage.SPANISH), new qw2("DO", TranslateLanguage.SPANISH), new qw2("BO", TranslateLanguage.SPANISH), new qw2("BR", TranslateLanguage.PORTUGUESE)).get(str9);
                    if (str10 == null || !Q(str10)) {
                        String str11 = (String) linkedHashMap.get(TMDb3.Params.Key.VOTE_COUNT_GTE);
                        i4 = 30;
                        if (((str11 == null || (numK2 = j24.k(str11)) == null) ? 0 : numK2.intValue()) < 30) {
                            linkedHashMap.put(TMDb3.Params.Key.VOTE_COUNT_GTE, "30");
                        }
                    } else {
                        i4 = 30;
                    }
                } else {
                    i4 = 30;
                }
            } else {
                i4 = 30;
            }
            String str12 = (String) linkedHashMap.get(TMDb3.Params.Key.WITH_ORIGINAL_LANGUAGE);
            if (str12 != null) {
                if (!(!c24.J(str12) && str3 == null)) {
                    str12 = null;
                }
                if (str12 != null) {
                    List listZ = c24.Z(str12, new char[]{'|', ','}, 6);
                    if (listZ.isEmpty()) {
                        z2 = true;
                        break;
                    }
                    Iterator it = listZ.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = true;
                            break;
                        }
                        if (Q(c24.p0((String) it.next()).toString())) {
                            z2 = false;
                            break;
                        }
                    }
                    if (z2) {
                        String str13 = (String) linkedHashMap.get(TMDb3.Params.Key.VOTE_COUNT_GTE);
                        if (((str13 == null || (numK = j24.k(str13)) == null) ? 0 : numK.intValue()) < 150) {
                            linkedHashMap.put(TMDb3.Params.Key.VOTE_COUNT_GTE, "150");
                        }
                    }
                }
            }
            linkedHashMap.put(TMDb3.Params.Key.PAGE, String.valueOf(i3));
            String str14 = z3 ? "/discover/tv" : "/discover/movie";
            Set setEntrySet = linkedHashMap.entrySet();
            xv1.e(setEntrySet, "<get-entries>(...)");
            String strA0 = ic0.a0(setEntrySet, "", null, null, p93.v0, 30);
            if (str3 == null) {
                i4 = 150;
            }
            qc4Var.R = lc4VarS;
            qc4Var.S = this;
            qc4Var.T = this;
            qc4Var.U = i4;
            qc4Var.X = 1;
            Object objJ = J(3, qc4Var, str14, strA0);
            tk0Var2 = tk0Var;
            if (objJ != tk0Var2) {
                int i9 = i4;
                obj = objJ;
                i5 = i9;
                me4Var = this;
                lc4Var = lc4VarS;
                me4Var2 = me4Var;
            }
        }
        if (i7 != 1) {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj2);
            return obj2;
        }
        i5 = qc4Var.U;
        me4 me4Var3 = qc4Var.T;
        me4Var = qc4Var.S;
        lc4Var = qc4Var.R;
        o56.d(obj2);
        me4Var2 = me4Var3;
        tk0Var2 = tk0Var3;
        obj = obj2;
        tw1 tw1Var = (tw1) obj;
        String str15 = lc4Var.a ? "tv" : "movie";
        me4Var2.getClass();
        List listL0 = l0(tw1Var, str15);
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : listL0) {
            if (R((TmdbMovie) obj4, i5, 2)) {
                arrayList.add(obj4);
            }
        }
        qc4Var.R = null;
        qc4Var.S = null;
        qc4Var.T = null;
        qc4Var.X = 2;
        Object objD = me4Var.D(arrayList, qc4Var);
        return objD == tk0Var2 ? tk0Var2 : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q0(int i2, int i3, sj0 sj0Var, String str) {
        td4 td4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof td4) {
            td4Var = (td4) sj0Var;
            int i4 = td4Var.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                td4Var.W = i4 - Integer.MIN_VALUE;
            } else {
                td4Var = new td4(this, sj0Var);
            }
        } else {
            td4Var = new td4(this, sj0Var);
        }
        Object objJ = td4Var.U;
        tk0 tk0Var = tk0.R;
        int i5 = td4Var.W;
        if (i5 == 0) {
            o56.d(objJ);
            String strO = t00.o(xv1.a(str, "tv") ? "/tv/" : "/movie/", i2, "/recommendations");
            String strL = cd2.l(i3, "&page=");
            td4Var.R = str;
            td4Var.S = this;
            td4Var.T = this;
            td4Var.W = 1;
            objJ = J(3, td4Var, strO, strL);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = td4Var.T;
        me4Var2 = td4Var.S;
        str = td4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 4)) {
                arrayList.add(obj);
            }
        }
        td4Var.R = null;
        td4Var.S = null;
        td4Var.T = null;
        td4Var.W = 2;
        Object objD = me4Var2.D(arrayList, td4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0205 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x016e  */
    /* JADX WARN: Code duplicated, block: B:61:0x017e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0188  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01de  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0207  */
    /* JADX WARN: Code duplicated, block: B:91:0x022e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:95:0x01a5 A[SYNTHETIC] */
    public final Object u0(String str, int i2, String str2, int i3, String str3, sj0 sj0Var) throws UnsupportedEncodingException {
        xd4 xd4Var;
        List list;
        lc4 lc4Var;
        String str4;
        me4 me4Var;
        me4 me4Var2;
        me4 me4Var3;
        me4 me4Var4;
        String str5;
        Object objD;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i4;
        ArrayList arrayList3;
        int size2;
        int i5;
        ArrayList arrayList4;
        int size3;
        int i6;
        Object objD2;
        Object obj;
        TmdbMovie tmdbMovie;
        Iterator it;
        String str6 = str3;
        if (sj0Var instanceof xd4) {
            xd4Var = (xd4) sj0Var;
            int i7 = xd4Var.Y;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                xd4Var.Y = i7 - Integer.MIN_VALUE;
            } else {
                xd4Var = new xd4(this, sj0Var);
            }
        } else {
            xd4Var = new xd4(this, sj0Var);
        }
        Object objJ = xd4Var.W;
        tk0 tk0Var = tk0.R;
        int i8 = xd4Var.Y;
        if (i8 == 0) {
            o56.d(objJ);
            lc4 lc4VarS = s(i2, str);
            if (lc4VarS == null) {
                return j21.R;
            }
            String strEncode = URLEncoder.encode(c24.p0(str2).toString(), "UTF-8");
            String str7 = lc4VarS.a ? "tv" : "movie";
            if (lc4VarS.a()) {
                String strConcat = "/discover/".concat(str7);
                StringBuilder sbU = cd2.u(lc4VarS.b, M0(lc4VarS, str6), "&with_text_query=", strEncode, "&sort_by=popularity.desc&page=");
                sbU.append(i3);
                String string = sbU.toString();
                xd4Var.R = str7;
                xd4Var.S = this;
                xd4Var.T = this;
                xd4Var.Y = 1;
                objJ = J(3, xd4Var, strConcat, string);
                if (objJ != tk0Var) {
                    me4Var3 = this;
                    me4Var4 = me4Var3;
                    str5 = str7;
                    me4Var3.getClass();
                    List listL0 = l0((tw1) objJ, str5);
                    xd4Var.R = null;
                    xd4Var.S = null;
                    xd4Var.T = null;
                    xd4Var.Y = 2;
                    objD = me4Var4.D(listL0, xd4Var);
                    if (objD == tk0Var) {
                        return objD;
                    }
                }
            } else {
                List listW = jc0.w(lc4VarS.c);
                if (str6 == null) {
                    str6 = "";
                }
                List listZ = c24.Z(str6, new char[]{','}, 6);
                ArrayList arrayList5 = new ArrayList();
                Iterator it2 = listZ.iterator();
                while (it2.hasNext()) {
                    Integer numK = j24.k(c24.p0((String) it2.next()).toString());
                    if (numK != null) {
                        arrayList5.add(numK);
                    }
                }
                ArrayList arrayListI0 = ic0.i0(arrayList5, listW);
                xd4Var.R = lc4VarS;
                xd4Var.S = str7;
                xd4Var.T = arrayListI0;
                xd4Var.U = this;
                xd4Var.V = this;
                xd4Var.Y = 3;
                Object objJ2 = J(3, xd4Var, "/search/".concat(str7), "&query=" + strEncode + "&page=" + i3);
                if (objJ2 != tk0Var) {
                    list = arrayListI0;
                    lc4Var = lc4VarS;
                    str4 = str7;
                    me4Var = this;
                    objJ = objJ2;
                    me4Var2 = me4Var;
                    me4Var2.getClass();
                    List listL1 = l0((tw1) objJ, str4);
                    arrayList = new ArrayList();
                    for (Object obj2 : listL1) {
                        tmdbMovie = (TmdbMovie) obj2;
                        if (list == null) {
                            it = list.iterator();
                            do {
                                if (!it.hasNext()) {
                                    arrayList.add(obj2);
                                    break;
                                    break;
                                }
                            } while (tmdbMovie.getGenreIds().contains(new Integer(((Number) it.next()).intValue())));
                        } else {
                            it = list.iterator();
                            do {
                                if (!it.hasNext()) {
                                    arrayList.add(obj2);
                                    break;
                                    break;
                                }
                            } while (tmdbMovie.getGenreIds().contains(new Integer(((Number) it.next()).intValue())));
                        }
                    }
                    arrayList2 = new ArrayList();
                    size = arrayList.size();
                    i4 = 0;
                    while (i4 < size) {
                        Object obj3 = arrayList.get(i4);
                        i4++;
                        TmdbMovie tmdbMovie2 = (TmdbMovie) obj3;
                        if (lc4Var.f != null) {
                        }
                        arrayList2.add(obj3);
                    }
                    arrayList3 = new ArrayList();
                    size2 = arrayList2.size();
                    i5 = 0;
                    while (i5 < size2) {
                        Object obj4 = arrayList2.get(i5);
                        i5++;
                        TmdbMovie tmdbMovie3 = (TmdbMovie) obj4;
                        if (lc4Var.g != null) {
                        }
                        arrayList3.add(obj4);
                    }
                    arrayList4 = new ArrayList();
                    size3 = arrayList3.size();
                    i6 = 0;
                    while (i6 < size3) {
                        obj = arrayList3.get(i6);
                        i6++;
                        if (R((TmdbMovie) obj, 0, 4)) {
                            arrayList4.add(obj);
                        }
                    }
                    xd4Var.R = null;
                    xd4Var.S = null;
                    xd4Var.T = null;
                    xd4Var.U = null;
                    xd4Var.V = null;
                    xd4Var.Y = 4;
                    objD2 = me4Var.D(arrayList4, xd4Var);
                    if (objD2 == tk0Var) {
                        return objD2;
                    }
                }
            }
        } else if (i8 == 1) {
            me4Var3 = (me4) xd4Var.T;
            me4Var4 = (me4) xd4Var.S;
            str5 = (String) xd4Var.R;
            o56.d(objJ);
            me4Var3.getClass();
            List listL2 = l0((tw1) objJ, str5);
            xd4Var.R = null;
            xd4Var.S = null;
            xd4Var.T = null;
            xd4Var.Y = 2;
            objD = me4Var4.D(listL2, xd4Var);
            if (objD == tk0Var) {
                return objD;
            }
        } else {
            if (i8 == 2) {
                o56.d(objJ);
                return objJ;
            }
            if (i8 != 3) {
                if (i8 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objJ);
                return objJ;
            }
            me4Var2 = xd4Var.V;
            me4Var = xd4Var.U;
            list = (List) xd4Var.T;
            str4 = (String) xd4Var.S;
            lc4Var = (lc4) xd4Var.R;
            o56.d(objJ);
            me4Var2.getClass();
            List listL3 = l0((tw1) objJ, str4);
            arrayList = new ArrayList();
            while (r1.hasNext()) {
                tmdbMovie = (TmdbMovie) obj2;
                if (list == null && list.isEmpty()) {
                    arrayList.add(obj2);
                    break;
                    break;
                }
                it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        arrayList.add(obj2);
                        break;
                    }
                } while (tmdbMovie.getGenreIds().contains(new Integer(((Number) it.next()).intValue())));
            }
            arrayList2 = new ArrayList();
            size = arrayList.size();
            i4 = 0;
            while (i4 < size) {
                Object obj5 = arrayList.get(i4);
                i4++;
                TmdbMovie tmdbMovie4 = (TmdbMovie) obj5;
                if (lc4Var.f != null || xv1.a(tmdbMovie4.getOriginalLanguage(), lc4Var.f)) {
                    arrayList2.add(obj5);
                }
            }
            arrayList3 = new ArrayList();
            size2 = arrayList2.size();
            i5 = 0;
            while (i5 < size2) {
                Object obj6 = arrayList2.get(i5);
                i5++;
                TmdbMovie tmdbMovie5 = (TmdbMovie) obj6;
                if (lc4Var.g != null || tmdbMovie5.getReleaseDate().compareTo(lc4Var.g) >= 0) {
                    arrayList3.add(obj6);
                }
            }
            arrayList4 = new ArrayList();
            size3 = arrayList3.size();
            i6 = 0;
            while (i6 < size3) {
                obj = arrayList3.get(i6);
                i6++;
                if (R((TmdbMovie) obj, 0, 4)) {
                    arrayList4.add(obj);
                }
            }
            xd4Var.R = null;
            xd4Var.S = null;
            xd4Var.T = null;
            xd4Var.U = null;
            xd4Var.V = null;
            xd4Var.Y = 4;
            objD2 = me4Var.D(arrayList4, xd4Var);
            if (objD2 == tk0Var) {
                return objD2;
            }
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:? A[LOOP:2: B:89:0x0185->B:105:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x010d A[Catch: all -> 0x01ae, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0115 A[Catch: all -> 0x01ae, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x011b A[Catch: all -> 0x01ae, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0122  */
    /* JADX WARN: Code duplicated, block: B:69:0x0126 A[Catch: all -> 0x01ae, LOOP:1: B:68:0x0124->B:69:0x0126, LOOP_END, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0139 A[Catch: all -> 0x01ae, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x013f A[Catch: all -> 0x01ae, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0145 A[Catch: all -> 0x01ae, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x014c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0150 A[Catch: all -> 0x01ae, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x015d  */
    /* JADX WARN: Code duplicated, block: B:81:0x015e A[Catch: all -> 0x01ae, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0167 A[Catch: all -> 0x01ae, LOOP:4: B:82:0x0165->B:83:0x0167, LOOP_END, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0180  */
    /* JADX WARN: Code duplicated, block: B:88:0x0181 A[Catch: all -> 0x01ae, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code duplicated, block: B:90:0x0187 A[Catch: all -> 0x01ae, TRY_LEAVE, TryCatch #0 {all -> 0x01ae, blocks: (B:38:0x0094, B:41:0x009c, B:44:0x00a3, B:48:0x00ac, B:50:0x00ba, B:53:0x00c4, B:54:0x00c8, B:56:0x00cf, B:59:0x0102, B:61:0x010d, B:63:0x0115, B:65:0x011b, B:69:0x0126, B:85:0x017a, B:88:0x0181, B:90:0x0187, B:70:0x0139, B:72:0x013f, B:74:0x0145, B:78:0x0150, B:84:0x0177, B:81:0x015e, B:83:0x0167), top: B:97:0x0094 }] */
    public final Object v(int i2, sj0 sj0Var, String str) {
        sc4 sc4Var;
        me4 me4Var;
        ArrayList arrayList;
        rw1 rw1VarS;
        int size;
        int i3;
        rw1 rw1VarS2;
        int size2;
        int i4;
        int size3;
        Set set;
        String upperCase;
        int size4;
        int i5;
        String str2 = "";
        if (sj0Var instanceof sc4) {
            sc4Var = (sc4) sj0Var;
            int i6 = sc4Var.W;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                sc4Var.W = i6 - Integer.MIN_VALUE;
            } else {
                sc4Var = new sc4(this, sj0Var);
            }
        } else {
            sc4Var = new sc4(this, sj0Var);
        }
        sc4 sc4Var2 = sc4Var;
        Object objH = sc4Var2.U;
        tk0 tk0Var = tk0.R;
        int i7 = sc4Var2.W;
        if (i7 == 0) {
            o56.d(objH);
            String str3 = (String) q.get(new Integer(i2));
            if (str3 != null) {
                return str3;
            }
            String strL = cd2.l(i2, xv1.a(str, "tv") ? "/tv/" : "/movie/");
            String str4 = xv1.a(str, "tv") ? "&append_to_response=content_ratings,keywords" : "&append_to_response=release_dates,keywords";
            sc4Var2.R = this;
            sc4Var2.S = str;
            sc4Var2.T = i2;
            sc4Var2.W = 1;
            objH = H(this, strL, str4, null, 0, sc4Var2, 12);
            if (objH == tk0Var) {
                return tk0Var;
            }
            me4Var = this;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = sc4Var2.T;
            str = sc4Var2.S;
            me4Var = sc4Var2.R;
            o56.d(objH);
        }
        tw1 tw1Var = (tw1) objH;
        if (tw1Var == null) {
            return null;
        }
        me4Var.getClass();
        String strJ0 = j0(tw1Var, str);
        if (strJ0 == null) {
            try {
                tw1 tw1VarT = tw1Var.t("keywords");
                rw1 rw1VarS3 = tw1VarT != null ? tw1VarT.s(xv1.a(str, "tv") ? "results" : "keywords") : null;
                int i8 = 0;
                if (rw1VarS3 != null) {
                    Iterable iterableH = q46.h(0, rw1VarS3.R.size());
                    if (!(iterableH instanceof Collection) || !((Collection) iterableH).isEmpty()) {
                        Iterator it = iterableH.iterator();
                        while (true) {
                            if (((lv1) it).T) {
                                int iNextInt = ((lv1) it).nextInt();
                                Set set2 = u;
                                String strW = rw1VarS3.f(iNextInt).w("name", "");
                                xv1.e(strW, "optString(...)");
                                String lowerCase = c24.p0(strW).toString().toLowerCase(Locale.ROOT);
                                xv1.e(lowerCase, "toLowerCase(...)");
                                if (set2.contains(lowerCase)) {
                                }
                            }
                            str2 = "X";
                            break;
                        }
                    }
                    arrayList = new ArrayList();
                    if (xv1.a(str, "tv")) {
                        tw1 tw1VarT2 = tw1Var.t("content_ratings");
                        rw1VarS = tw1VarT2 != null ? tw1VarT2.s("results") : null;
                        if (rw1VarS != null) {
                            size4 = rw1VarS.R.size();
                        } else {
                            size4 = 0;
                        }
                        for (i5 = 0; i5 < size4; i5++) {
                            xv1.c(rw1VarS);
                            arrayList.add(rw1VarS.f(i5).w("rating", ""));
                        }
                    } else {
                        tw1 tw1VarT3 = tw1Var.t("release_dates");
                        rw1VarS = tw1VarT3 != null ? tw1VarT3.s("results") : null;
                        if (rw1VarS != null) {
                            size = rw1VarS.R.size();
                        } else {
                            size = 0;
                        }
                        for (i3 = 0; i3 < size; i3++) {
                            xv1.c(rw1VarS);
                            rw1VarS2 = rw1VarS.f(i3).s("release_dates");
                            if (rw1VarS2 == null) {
                                size2 = rw1VarS2.R.size();
                                for (i4 = 0; i4 < size2; i4++) {
                                    arrayList.add(rw1VarS2.f(i4).w(TMDb3.Params.Key.CERTIFICATION, ""));
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        size3 = arrayList.size();
                        while (i8 < size3) {
                            Object obj = arrayList.get(i8);
                            i8++;
                            set = t;
                            upperCase = c24.p0((String) obj).toString().toUpperCase(Locale.ROOT);
                            xv1.e(upperCase, "toUpperCase(...)");
                            if (set.contains(upperCase)) {
                                str2 = "X";
                                break;
                            }
                        }
                    }
                } else {
                    arrayList = new ArrayList();
                    if (xv1.a(str, "tv")) {
                        tw1 tw1VarT4 = tw1Var.t("content_ratings");
                        if (tw1VarT4 != null) {
                        }
                        if (rw1VarS != null) {
                            size4 = rw1VarS.R.size();
                        } else {
                            size4 = 0;
                        }
                        while (i5 < size4) {
                            xv1.c(rw1VarS);
                            arrayList.add(rw1VarS.f(i5).w("rating", ""));
                        }
                    } else {
                        tw1 tw1VarT5 = tw1Var.t("release_dates");
                        if (tw1VarT5 != null) {
                        }
                        if (rw1VarS != null) {
                            size = rw1VarS.R.size();
                        } else {
                            size = 0;
                        }
                        while (i3 < size) {
                            xv1.c(rw1VarS);
                            rw1VarS2 = rw1VarS.f(i3).s("release_dates");
                            if (rw1VarS2 == null) {
                                size2 = rw1VarS2.R.size();
                                while (i4 < size2) {
                                    arrayList.add(rw1VarS2.f(i4).w(TMDb3.Params.Key.CERTIFICATION, ""));
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        size3 = arrayList.size();
                        while (i8 < size3) {
                            Object obj2 = arrayList.get(i8);
                            i8++;
                            set = t;
                            upperCase = c24.p0((String) obj2).toString().toUpperCase(Locale.ROOT);
                            xv1.e(upperCase, "toUpperCase(...)");
                            if (set.contains(upperCase)) {
                                str2 = "X";
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        } else {
            str2 = strJ0;
        }
        q.put(new Integer(i2), str2);
        s = true;
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y0(int i2, sj0 sj0Var) {
        be4 be4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof be4) {
            be4Var = (be4) sj0Var;
            int i3 = be4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                be4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                be4Var = new be4(this, sj0Var);
            }
        } else {
            be4Var = new be4(this, sj0Var);
        }
        Object objJ = be4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = be4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            be4Var.R = this;
            be4Var.S = this;
            be4Var.V = 1;
            objJ = J(3, be4Var, "/discover/movie", "&sort_by=vote_average.desc&vote_count.gte=2000&page=" + i2);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = be4Var.S;
        me4Var2 = be4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "movie");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        be4Var.R = null;
        be4Var.S = null;
        be4Var.V = 2;
        Object objD = me4Var2.D(arrayList, be4Var);
        return objD == tk0Var ? tk0Var : objD;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z0(int i2, sj0 sj0Var) {
        ce4 ce4Var;
        me4 me4Var;
        me4 me4Var2;
        if (sj0Var instanceof ce4) {
            ce4Var = (ce4) sj0Var;
            int i3 = ce4Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ce4Var.V = i3 - Integer.MIN_VALUE;
            } else {
                ce4Var = new ce4(this, sj0Var);
            }
        } else {
            ce4Var = new ce4(this, sj0Var);
        }
        Object objJ = ce4Var.T;
        tk0 tk0Var = tk0.R;
        int i4 = ce4Var.V;
        if (i4 == 0) {
            o56.d(objJ);
            ce4Var.R = this;
            ce4Var.S = this;
            ce4Var.V = 1;
            objJ = J(3, ce4Var, "/discover/tv", "&sort_by=vote_average.desc&vote_count.gte=500&page=" + i2);
            if (objJ != tk0Var) {
                me4Var = this;
                me4Var2 = me4Var;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objJ);
            return objJ;
        }
        me4Var = ce4Var.S;
        me4Var2 = ce4Var.R;
        o56.d(objJ);
        me4Var.getClass();
        List listL0 = l0((tw1) objJ, "tv");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL0) {
            if (R((TmdbMovie) obj, 0, 6)) {
                arrayList.add(obj);
            }
        }
        ce4Var.R = null;
        ce4Var.S = null;
        ce4Var.V = 2;
        Object objD = me4Var2.D(arrayList, ce4Var);
        return objD == tk0Var ? tk0Var : objD;
    }
}
