package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewParent;
import androidx.leanback.widget.HorizontalGridView;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.widget.TvNavBar;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class uc4 extends u02 implements df1 {
    public static final uc4 S;
    public static final uc4 T;
    public static final uc4 U;
    public static final uc4 V;
    public static final uc4 W;
    public static final uc4 X;
    public static final uc4 Y;
    public static final uc4 Z;
    public static final uc4 a0;
    public static final uc4 b0;
    public static final uc4 c0;
    public static final uc4 d0;
    public static final uc4 e0;
    public static final uc4 f0;
    public static final uc4 g0;
    public static final uc4 h0;
    public static final uc4 i0;
    public static final uc4 j0;
    public final /* synthetic */ int R;

    static {
        int i = 1;
        S = new uc4(i, 0);
        T = new uc4(i, 1);
        U = new uc4(i, 2);
        V = new uc4(i, 3);
        W = new uc4(i, 4);
        X = new uc4(i, 5);
        Y = new uc4(i, 6);
        Z = new uc4(i, 7);
        a0 = new uc4(i, 8);
        b0 = new uc4(i, 9);
        c0 = new uc4(i, 10);
        d0 = new uc4(i, 11);
        e0 = new uc4(i, 12);
        f0 = new uc4(i, 13);
        g0 = new uc4(i, 14);
        h0 = new uc4(i, 15);
        i0 = new uc4(i, 16);
        j0 = new uc4(i, 17);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uc4(int i, int i2) {
        super(i);
        this.R = i2;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:130:0x0305 A[Catch: all -> 0x0314, TRY_LEAVE, TryCatch #1 {all -> 0x0314, blocks: (B:127:0x02f3, B:128:0x02fe, B:130:0x0305), top: B:232:0x02f3 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0321  */
    /* JADX WARN: Code duplicated, block: B:143:0x0349  */
    /* JADX WARN: Code duplicated, block: B:154:0x039c A[Catch: all -> 0x03ab, TRY_LEAVE, TryCatch #9 {all -> 0x03ab, blocks: (B:151:0x038a, B:152:0x0395, B:154:0x039c), top: B:247:0x038a }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:168:0x0434  */
    /* JADX WARN: Code duplicated, block: B:169:0x0442  */
    /* JADX WARN: Code duplicated, block: B:172:0x0456  */
    /* JADX WARN: Code duplicated, block: B:203:0x0615  */
    /* JADX WARN: Code duplicated, block: B:265:0x0356 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0343 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [dm3] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r1v11, types: [dm3] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v33, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r41v4 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v37, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v4, types: [dm3] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v12, types: [dm3] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v28, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v31 */
    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        boolean z;
        ?? A;
        j21 j21Var;
        int i;
        ?? A2;
        boolean z2;
        ?? r1;
        List list;
        List list2;
        ?? A3;
        boolean z3;
        ?? r5;
        List list3;
        ArrayList arrayList;
        Set setB0;
        String strW;
        Set set;
        String str;
        List list4;
        int iD;
        ?? A4;
        boolean z4;
        ?? r4;
        Integer numK;
        int i2;
        int iD2;
        Integer numK2;
        rw1 rw1Var;
        Iterator it;
        rw1 rw1Var2;
        Iterator it2;
        Object objA;
        switch (this.R) {
            case 0:
                String str2 = (String) obj;
                xv1.f(str2, TranslateLanguage.ITALIAN);
                return c24.p0(str2).toString();
            case 1:
                String str3 = (String) obj;
                xv1.f(str3, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(str3.length() > 0 && !k24.u(str3, "#", false));
            case 2:
                String str4 = (String) obj;
                xv1.f(str4, TranslateLanguage.ITALIAN);
                return c24.p0(str4).toString();
            case 3:
                String str5 = (String) obj;
                xv1.f(str5, TranslateLanguage.ITALIAN);
                return Boolean.valueOf(str5.length() > 0 && !k24.u(str5, "#", false));
            case 4:
                xv1.f((TmdbApi$TmdbEpisode) obj, TranslateLanguage.ITALIAN);
                return pu4.a;
            case 5:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, TranslateLanguage.ITALIAN);
                return t00.l(tmdbMovie.getId(), "_", tmdbMovie.getMediaType());
            case 6:
                View view = (View) obj;
                xv1.f(view, "v");
                if (view.getId() != R.id.tvHeroPlay) {
                    int i3 = TvNavBar.C0;
                    if (ga6.a(view)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 7:
                ViewParent viewParent = (ViewParent) obj;
                xv1.f(viewParent, TranslateLanguage.ITALIAN);
                return viewParent.getParent();
            case 8:
                return Boolean.valueOf(obj instanceof HorizontalGridView);
            case 9:
                mo2 mo2Var = (mo2) obj;
                xv1.f(mo2Var, TranslateLanguage.ITALIAN);
                return mo2Var.a + mo2Var.b;
            case 10:
                bw4 bw4Var = (bw4) obj;
                xv1.f(bw4Var, "l");
                return bw4Var.a + ":" + bw4Var.b + ":" + ic0.a0(bw4Var.d, ",", null, null, b0, 30);
            case 11:
                no noVar = (no) obj;
                xv1.f(noVar, TranslateLanguage.ITALIAN);
                return noVar.a + ":" + noVar.b + ":" + noVar.c;
            case 12:
                xv1.f((TmdbMovie) obj, TranslateLanguage.ITALIAN);
                return pu4.a;
            case 13:
                xv1.f((TmdbMovie) obj, TranslateLanguage.ITALIAN);
                return pu4.a;
            case 14:
                return pu4.a;
            case 15:
                ((Number) obj).intValue();
                return pu4.a;
            case 16:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 17:
                rh0 rh0Var = (rh0) obj;
                xv1.f(rh0Var, TranslateLanguage.ITALIAN);
                return rh0Var.getClass().getSimpleName();
            case 18:
                tw1 tw1Var = (tw1) obj;
                j21 j21Var2 = j21.R;
                xv1.f(tw1Var, "json");
                String str6 = wf.a;
                long jU = tw1Var.u(0L, "server_time");
                if (jU > 0) {
                    wf.c = jU - System.currentTimeMillis();
                    Context context = wf.b;
                    if (context != null) {
                        try {
                            context.getSharedPreferences("clipbox_clock", 0).edit().putLong("server", jU).putLong("elapsed", SystemClock.elapsedRealtime()).putLong("offset", wf.c).apply();
                        } catch (Throwable th) {
                            o56.a(th);
                        }
                    }
                }
                boolean zA = xv1.a(tw1Var.w("lock_enabled", "false"), "true");
                String strW2 = tw1Var.w("lock_generation", "0");
                xv1.e(strW2, "optString(...)");
                Integer numK3 = j24.k(strW2);
                int iIntValue = numK3 != null ? numK3.intValue() : 0;
                try {
                    rw1 rw1Var3 = new rw1(tw1Var.w("lock_password_hashes", "[]"));
                    mv1 mv1VarH = q46.h(0, rw1Var3.R.size());
                    try {
                        A = new ArrayList(kc0.B(mv1VarH, 10));
                        Iterator it3 = mv1VarH.iterator();
                        while (((lv1) it3).T) {
                            A.add(rw1Var3.g(((lv1) it3).nextInt()));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        A = o56.a(th);
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                boolean z5 = A instanceof dm3;
                ?? r15 = A;
                if (z5) {
                    r15 = j21Var2;
                }
                List list5 = (List) r15;
                String strW3 = tw1Var.w("min_version_code", "0");
                xv1.e(strW3, "optString(...)");
                Integer numK4 = j24.k(strW3);
                int iIntValue2 = numK4 != null ? numK4.intValue() : 0;
                String strW4 = tw1Var.w("force_update_message", "");
                String strW5 = tw1Var.w("force_update_url", "");
                boolean zA2 = xv1.a(tw1Var.w("vast_enabled", "false"), "true");
                String strW6 = tw1Var.w("vast_tag_url", "");
                String strW7 = tw1Var.w("vast_skip_after_ms", "5000");
                xv1.e(strW7, "optString(...)");
                Long l = j24.l(strW7);
                long jLongValue = l != null ? l.longValue() : 5000L;
                String strW8 = tw1Var.w("maintenance_message", "");
                String strW9 = tw1Var.w("alert_message", "");
                String strW10 = tw1Var.w("alert_title", "");
                boolean zA3 = xv1.a(tw1Var.w("welcome_enabled", "false"), "true");
                String strW11 = tw1Var.w("welcome_title", "");
                String strW12 = tw1Var.w("welcome_message", "");
                boolean z6 = !xv1.a(tw1Var.w("alert_translatable", "true"), "false");
                String strW13 = tw1Var.w("alert_btn_text", "");
                String strW14 = tw1Var.w("alert_btn_url", "");
                String strW15 = tw1Var.w("alert_btn2_text", "");
                String strW16 = tw1Var.w("alert_btn2_url", "");
                String strW17 = tw1Var.w("alert_dismiss_btn", "");
                boolean z7 = !xv1.a(tw1Var.w("welcome_translatable", "true"), "false");
                String strW18 = tw1Var.w("welcome_btn_text", "");
                String strW19 = tw1Var.w("welcome_btn_url", "");
                String strW20 = tw1Var.w("welcome_btn2_text", "");
                String strW21 = tw1Var.w("welcome_btn2_url", "");
                String strW22 = tw1Var.w("welcome_dismiss_btn", "");
                try {
                    ww1 ww1Var = new ww1(tw1Var.w("server_descriptions", "[]"), new im0(16));
                    ArrayList arrayList2 = new ArrayList();
                    j21Var = j21Var2;
                    try {
                        i = iIntValue2;
                        try {
                            if (ww1Var.c() != '[') {
                                throw ww1Var.f("A JSONArray text must start with '['");
                            }
                            char c = ww1Var.c();
                            if (c == 0) {
                                throw ww1Var.f("Expected a ',' or ']'");
                            }
                            if (c != ']') {
                                ww1Var.a();
                                while (true) {
                                    if (ww1Var.c() == ',') {
                                        ww1Var.a();
                                        arrayList2.add(tw1.c);
                                    } else {
                                        ww1Var.a();
                                        arrayList2.add(ww1Var.e());
                                    }
                                    char c2 = ww1Var.c();
                                    if (c2 == 0) {
                                        throw ww1Var.f("Expected a ',' or ']'");
                                    }
                                    if (c2 == ',') {
                                        char c3 = ww1Var.c();
                                        if (c3 == 0) {
                                            throw ww1Var.f("Expected a ',' or ']'");
                                        }
                                        if (c3 != ']' && c3 != ',') {
                                            ww1Var.a();
                                        }
                                    } else if (c2 != ']') {
                                        throw ww1Var.f("Expected a ',' or ']'");
                                    }
                                }
                            }
                            mv1 mv1VarH2 = q46.h(0, arrayList2.size());
                            A2 = new ArrayList(kc0.B(mv1VarH2, 10));
                            Iterator it4 = mv1VarH2.iterator();
                            while (((lv1) it4).T) {
                                int iNextInt = ((lv1) it4).nextInt();
                                Object obj2 = (iNextInt < 0 || iNextInt >= arrayList2.size()) ? null : arrayList2.get(iNextInt);
                                A2.add(tw1.c.equals(obj2) ? "" : obj2.toString());
                            }
                            z2 = A2 instanceof dm3;
                            r1 = A2;
                            if (z2) {
                                r1 = j21Var;
                            }
                            list = (List) r1;
                            try {
                                rw1Var2 = new rw1(tw1Var.w("server_order", "[]"));
                                mv1 mv1VarH3 = q46.h(0, rw1Var2.R.size());
                                list2 = list;
                                try {
                                    A3 = new ArrayList(kc0.B(mv1VarH3, 10));
                                    it2 = mv1VarH3.iterator();
                                    while (((lv1) it2).T) {
                                        A3.add(rw1Var2.g(((lv1) it2).nextInt()));
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    A3 = o56.a(th);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                list2 = list;
                            }
                            z3 = A3 instanceof dm3;
                            r5 = A3;
                            if (z3) {
                                r5 = j21Var;
                            }
                            list3 = (List) r5;
                            String strW23 = tw1Var.w("blocked_titles", "");
                            xv1.e(strW23, "optString(...)");
                            List listA0 = c24.a0(strW23, new String[]{","}, 0, 6);
                            arrayList = new ArrayList();
                            for (Object obj3 : listA0) {
                                if (((String) obj3).length() > 0) {
                                    arrayList.add(obj3);
                                }
                            }
                            setB0 = ic0.B0(arrayList);
                            strW = tw1Var.w("lampac_host", "");
                            String strW24 = tw1Var.w("source_hosts", "");
                            try {
                                set = setB0;
                                try {
                                    rw1Var = new rw1(tw1Var.w("anime_server_order", "[]"));
                                    mv1 mv1VarH4 = q46.h(0, rw1Var.R.size());
                                    str = strW;
                                    list4 = list3;
                                    iD = 10;
                                    try {
                                        A4 = new ArrayList(kc0.B(mv1VarH4, 10));
                                        it = mv1VarH4.iterator();
                                        while (((lv1) it).T) {
                                            A4.add(rw1Var.g(((lv1) it).nextInt()));
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        A4 = o56.a(th);
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    str = strW;
                                    list4 = list3;
                                    iD = 10;
                                    A4 = o56.a(th);
                                    z4 = A4 instanceof dm3;
                                    r4 = A4;
                                    if (z4) {
                                        r4 = j21Var;
                                    }
                                    List list6 = (List) r4;
                                    String strW25 = tw1Var.w("tmdb_api_key", "");
                                    String strW26 = tw1Var.w("social_signal_url", "");
                                    String strW27 = tw1Var.w("social_telegram_url", "");
                                    boolean zA4 = xv1.a(tw1Var.w("ad_popup_enabled", "false"), "true");
                                    boolean z8 = !xv1.a(tw1Var.w("encdec_enabled", "true"), "false");
                                    boolean z9 = !xv1.a(tw1Var.w("mapple_prefetch", "true"), "false");
                                    boolean z10 = !xv1.a(tw1Var.w("sub_listen", "true"), "false");
                                    boolean z11 = !xv1.a(tw1Var.w("settings_show_help", "true"), "false");
                                    boolean z12 = !xv1.a(tw1Var.w("settings_show_vpn", "true"), "false");
                                    String strW28 = tw1Var.w("ad_popup_url", "");
                                    String strW29 = tw1Var.w("ad_popup_close_after", "0");
                                    xv1.e(strW29, "optString(...)");
                                    numK = j24.k(strW29);
                                    if (numK != null) {
                                        i2 = 0;
                                        iD2 = q46.d(numK.intValue(), 0, 30);
                                    } else {
                                        i2 = 0;
                                        iD2 = 0;
                                    }
                                    String strW30 = tw1Var.w("ad_popup_auto_close", "10");
                                    xv1.e(strW30, "optString(...)");
                                    numK2 = j24.k(strW30);
                                    if (numK2 != null) {
                                        iD = q46.d(numK2.intValue(), i2, 60);
                                    }
                                    int i4 = iD;
                                    boolean zA5 = xv1.a(tw1Var.w("banner_enabled", "false"), "true");
                                    String strW31 = tw1Var.w("banner_url", "");
                                    String strW32 = tw1Var.w("ad_web", "");
                                    xv1.e(strW32, "optString(...)");
                                    String strM0 = c24.m0(8000, strW32);
                                    boolean zA6 = xv1.a(tw1Var.w("premium_enabled", "false"), "true");
                                    String strW33 = tw1Var.w("vip_price_usd", "10");
                                    boolean z13 = !xv1.a(tw1Var.w("founders_enabled", "true"), "false");
                                    xv1.c(strW4);
                                    xv1.c(strW5);
                                    xv1.c(strW6);
                                    xv1.c(strW8);
                                    xv1.c(strW9);
                                    xv1.c(strW10);
                                    xv1.c(strW11);
                                    xv1.c(strW12);
                                    xv1.c(strW13);
                                    xv1.c(strW14);
                                    xv1.c(strW15);
                                    xv1.c(strW16);
                                    xv1.c(strW17);
                                    xv1.c(strW18);
                                    xv1.c(strW19);
                                    xv1.c(strW20);
                                    xv1.c(strW21);
                                    xv1.c(strW22);
                                    xv1.c(str);
                                    xv1.c(strW24);
                                    xv1.c(strW25);
                                    xv1.c(strW26);
                                    xv1.c(strW27);
                                    xv1.c(strW28);
                                    xv1.c(strW31);
                                    xv1.c(strW33);
                                    return new nj3(zA, iIntValue, list5, i, strW4, strW5, zA2, strW6, jLongValue, strW8, strW9, strW10, zA3, strW11, strW12, z6, strW13, strW14, strW15, strW16, strW17, z7, strW18, strW19, strW20, strW21, strW22, list2, list4, set, list6, str, strW24, strW25, strW26, strW27, zA4, z8, z9, z10, z11, z12, strW28, iD2, i4, zA5, strW31, strM0, zA6, strW33, z13);
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                set = setB0;
                            }
                            z4 = A4 instanceof dm3;
                            r4 = A4;
                            if (z4) {
                                r4 = j21Var;
                            }
                            List list7 = (List) r4;
                            String strW210 = tw1Var.w("tmdb_api_key", "");
                            String strW211 = tw1Var.w("social_signal_url", "");
                            String strW212 = tw1Var.w("social_telegram_url", "");
                            boolean zA7 = xv1.a(tw1Var.w("ad_popup_enabled", "false"), "true");
                            boolean z14 = !xv1.a(tw1Var.w("encdec_enabled", "true"), "false");
                            boolean z15 = !xv1.a(tw1Var.w("mapple_prefetch", "true"), "false");
                            boolean z16 = !xv1.a(tw1Var.w("sub_listen", "true"), "false");
                            boolean z17 = !xv1.a(tw1Var.w("settings_show_help", "true"), "false");
                            boolean z18 = !xv1.a(tw1Var.w("settings_show_vpn", "true"), "false");
                            String strW213 = tw1Var.w("ad_popup_url", "");
                            String strW214 = tw1Var.w("ad_popup_close_after", "0");
                            xv1.e(strW214, "optString(...)");
                            numK = j24.k(strW214);
                            if (numK != null) {
                                i2 = 0;
                                iD2 = q46.d(numK.intValue(), 0, 30);
                            } else {
                                i2 = 0;
                                iD2 = 0;
                            }
                            String strW34 = tw1Var.w("ad_popup_auto_close", "10");
                            xv1.e(strW34, "optString(...)");
                            numK2 = j24.k(strW34);
                            if (numK2 != null) {
                                iD = q46.d(numK2.intValue(), i2, 60);
                            }
                            int i5 = iD;
                            boolean zA8 = xv1.a(tw1Var.w("banner_enabled", "false"), "true");
                            String strW35 = tw1Var.w("banner_url", "");
                            String strW36 = tw1Var.w("ad_web", "");
                            xv1.e(strW36, "optString(...)");
                            String strM1 = c24.m0(8000, strW36);
                            boolean zA9 = xv1.a(tw1Var.w("premium_enabled", "false"), "true");
                            String strW37 = tw1Var.w("vip_price_usd", "10");
                            boolean z19 = !xv1.a(tw1Var.w("founders_enabled", "true"), "false");
                            xv1.c(strW4);
                            xv1.c(strW5);
                            xv1.c(strW6);
                            xv1.c(strW8);
                            xv1.c(strW9);
                            xv1.c(strW10);
                            xv1.c(strW11);
                            xv1.c(strW12);
                            xv1.c(strW13);
                            xv1.c(strW14);
                            xv1.c(strW15);
                            xv1.c(strW16);
                            xv1.c(strW17);
                            xv1.c(strW18);
                            xv1.c(strW19);
                            xv1.c(strW20);
                            xv1.c(strW21);
                            xv1.c(strW22);
                            xv1.c(str);
                            xv1.c(strW24);
                            xv1.c(strW210);
                            xv1.c(strW211);
                            xv1.c(strW212);
                            xv1.c(strW213);
                            xv1.c(strW35);
                            xv1.c(strW37);
                            return new nj3(zA, iIntValue, list5, i, strW4, strW5, zA2, strW6, jLongValue, strW8, strW9, strW10, zA3, strW11, strW12, z6, strW13, strW14, strW15, strW16, strW17, z7, strW18, strW19, strW20, strW21, strW22, list2, list4, set, list7, str, strW24, strW210, strW211, strW212, zA7, z14, z15, z16, z17, z18, strW213, iD2, i5, zA8, strW35, strM1, zA9, strW37, z19);
                        } catch (Throwable th9) {
                            th = th9;
                            A2 = o56.a(th);
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        i = iIntValue2;
                        A2 = o56.a(th);
                        z2 = A2 instanceof dm3;
                        r1 = A2;
                        if (z2) {
                            r1 = j21Var;
                        }
                        list = (List) r1;
                        rw1Var2 = new rw1(tw1Var.w("server_order", "[]"));
                        mv1 mv1VarH5 = q46.h(0, rw1Var2.R.size());
                        list2 = list;
                        A3 = new ArrayList(kc0.B(mv1VarH5, 10));
                        it2 = mv1VarH5.iterator();
                        while (((lv1) it2).T) {
                            A3.add(rw1Var2.g(((lv1) it2).nextInt()));
                        }
                        z3 = A3 instanceof dm3;
                        r5 = A3;
                        if (z3) {
                            r5 = j21Var;
                        }
                        list3 = (List) r5;
                        String strW215 = tw1Var.w("blocked_titles", "");
                        xv1.e(strW215, "optString(...)");
                        List listA1 = c24.a0(strW215, new String[]{","}, 0, 6);
                        arrayList = new ArrayList();
                        while (r0.hasNext()) {
                            if (((String) obj3).length() > 0) {
                                arrayList.add(obj3);
                            }
                        }
                        setB0 = ic0.B0(arrayList);
                        strW = tw1Var.w("lampac_host", "");
                        String strW216 = tw1Var.w("source_hosts", "");
                        set = setB0;
                        rw1Var = new rw1(tw1Var.w("anime_server_order", "[]"));
                        mv1 mv1VarH6 = q46.h(0, rw1Var.R.size());
                        str = strW;
                        list4 = list3;
                        iD = 10;
                        A4 = new ArrayList(kc0.B(mv1VarH6, 10));
                        it = mv1VarH6.iterator();
                        while (((lv1) it).T) {
                            A4.add(rw1Var.g(((lv1) it).nextInt()));
                        }
                        z4 = A4 instanceof dm3;
                        r4 = A4;
                        if (z4) {
                            r4 = j21Var;
                        }
                        List list8 = (List) r4;
                        String strW217 = tw1Var.w("tmdb_api_key", "");
                        String strW218 = tw1Var.w("social_signal_url", "");
                        String strW219 = tw1Var.w("social_telegram_url", "");
                        boolean zA10 = xv1.a(tw1Var.w("ad_popup_enabled", "false"), "true");
                        boolean z110 = !xv1.a(tw1Var.w("encdec_enabled", "true"), "false");
                        boolean z111 = !xv1.a(tw1Var.w("mapple_prefetch", "true"), "false");
                        boolean z112 = !xv1.a(tw1Var.w("sub_listen", "true"), "false");
                        boolean z113 = !xv1.a(tw1Var.w("settings_show_help", "true"), "false");
                        boolean z114 = !xv1.a(tw1Var.w("settings_show_vpn", "true"), "false");
                        String strW2110 = tw1Var.w("ad_popup_url", "");
                        String strW2111 = tw1Var.w("ad_popup_close_after", "0");
                        xv1.e(strW2111, "optString(...)");
                        numK = j24.k(strW2111);
                        if (numK != null) {
                            i2 = 0;
                            iD2 = q46.d(numK.intValue(), 0, 30);
                        } else {
                            i2 = 0;
                            iD2 = 0;
                        }
                        String strW38 = tw1Var.w("ad_popup_auto_close", "10");
                        xv1.e(strW38, "optString(...)");
                        numK2 = j24.k(strW38);
                        if (numK2 != null) {
                            iD = q46.d(numK2.intValue(), i2, 60);
                        }
                        int i6 = iD;
                        boolean zA11 = xv1.a(tw1Var.w("banner_enabled", "false"), "true");
                        String strW39 = tw1Var.w("banner_url", "");
                        String strW310 = tw1Var.w("ad_web", "");
                        xv1.e(strW310, "optString(...)");
                        String strM2 = c24.m0(8000, strW310);
                        boolean zA12 = xv1.a(tw1Var.w("premium_enabled", "false"), "true");
                        String strW311 = tw1Var.w("vip_price_usd", "10");
                        boolean z115 = !xv1.a(tw1Var.w("founders_enabled", "true"), "false");
                        xv1.c(strW4);
                        xv1.c(strW5);
                        xv1.c(strW6);
                        xv1.c(strW8);
                        xv1.c(strW9);
                        xv1.c(strW10);
                        xv1.c(strW11);
                        xv1.c(strW12);
                        xv1.c(strW13);
                        xv1.c(strW14);
                        xv1.c(strW15);
                        xv1.c(strW16);
                        xv1.c(strW17);
                        xv1.c(strW18);
                        xv1.c(strW19);
                        xv1.c(strW20);
                        xv1.c(strW21);
                        xv1.c(strW22);
                        xv1.c(str);
                        xv1.c(strW216);
                        xv1.c(strW217);
                        xv1.c(strW218);
                        xv1.c(strW219);
                        xv1.c(strW2110);
                        xv1.c(strW39);
                        xv1.c(strW311);
                        return new nj3(zA, iIntValue, list5, i, strW4, strW5, zA2, strW6, jLongValue, strW8, strW9, strW10, zA3, strW11, strW12, z6, strW13, strW14, strW15, strW16, strW17, z7, strW18, strW19, strW20, strW21, strW22, list2, list4, set, list8, str, strW216, strW217, strW218, strW219, zA10, z110, z111, z112, z113, z114, strW2110, iD2, i6, zA11, strW39, strM2, zA12, strW311, z115);
                    }
                } catch (Throwable th11) {
                    th = th11;
                    j21Var = j21Var2;
                }
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                xv1.f((ya0) obj, "$this$buildSerialDescriptor");
                return pu4.a;
            case 20:
                String str7 = (String) obj;
                xv1.f(str7, "t");
                try {
                    objA = u34.a(str7);
                    break;
                } catch (Throwable th12) {
                    objA = o56.a(th12);
                }
                Object obj4 = str7;
                if (!(objA instanceof dm3)) {
                    obj4 = objA;
                }
                String str8 = (String) obj4;
                return Integer.valueOf(str8.hashCode() + (str8.length() * 31));
            case 21:
                w90 w90Var = (w90) obj;
                xv1.f(w90Var, TranslateLanguage.ITALIAN);
                return PlayerActivity.s1(w90Var.a);
            default:
                xv1.f(obj, TranslateLanguage.ITALIAN);
                return Integer.valueOf(of3.R.c(2147418112) + 65536);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uc4(Object obj, int i) {
        super(1);
        this.R = i;
    }
}
