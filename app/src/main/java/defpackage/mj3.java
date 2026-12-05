package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mj3 {
    public static final nj0 a = e86.a(y76.c(new l44(), jw0.b));
    public static volatile nj3 b;
    public static volatile long c;
    public static volatile boolean d;

    public static void a(nj3 nj3Var) {
        if (c24.J(nj3Var.H)) {
            return;
        }
        me4 me4Var = me4.a;
        me4.b = nj3Var.H;
    }

    public static void b(Context context, df1 df1Var) {
        l46.c(a, null, new j3(df1Var, context, (qj0) null, 22), 3);
    }

    /* JADX WARN: Code duplicated, block: B:144:0x023d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0263  */
    /* JADX WARN: Code duplicated, block: B:154:0x0298  */
    /* JADX WARN: Code duplicated, block: B:160:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:168:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:171:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:172:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:175:0x0307  */
    /* JADX WARN: Code duplicated, block: B:176:0x030a  */
    /* JADX WARN: Code duplicated, block: B:179:0x0314  */
    /* JADX WARN: Code duplicated, block: B:180:0x0317  */
    /* JADX WARN: Code duplicated, block: B:183:0x0349  */
    /* JADX WARN: Code duplicated, block: B:184:0x034c  */
    /* JADX WARN: Code duplicated, block: B:187:0x036c  */
    /* JADX WARN: Code duplicated, block: B:188:0x036f  */
    /* JADX WARN: Code duplicated, block: B:191:0x0379  */
    /* JADX WARN: Code duplicated, block: B:192:0x037c  */
    /* JADX WARN: Code duplicated, block: B:195:0x038f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0392  */
    /* JADX WARN: Code duplicated, block: B:220:0x0270 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x025d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0292 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16, types: [dm3] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    public static nj3 c(Context context) {
        String str;
        String str2;
        boolean z;
        ?? A;
        boolean z2;
        ?? r3;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String string;
        String string2;
        String string3;
        String str3;
        String string4;
        String str4;
        String string5;
        String str5;
        String string6;
        String str6;
        String string7;
        String str7;
        String string8;
        String str8;
        String string9;
        String str9;
        String str10 = "[]";
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("remote_config_cache", 0);
        boolean z3 = sharedPreferences.getBoolean("lock_enabled", true);
        int i = sharedPreferences.getInt("lock_generation", 0);
        String string10 = sharedPreferences.getString("lock_pass_hashes", "");
        xv1.c(string10);
        List listA0 = c24.a0(string10, new String[]{","}, 0, 6);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : listA0) {
            if (((String) obj).length() > 0) {
                arrayList4.add(obj);
            }
        }
        int i2 = sharedPreferences.getInt("min_version_code", 0);
        String string11 = sharedPreferences.getString("force_update_message", "");
        if (string11 == null) {
            string11 = "";
        }
        String string12 = sharedPreferences.getString("force_update_url", "");
        if (string12 == null) {
            string12 = "";
        }
        boolean z4 = sharedPreferences.getBoolean("vast_enabled", false);
        String string13 = sharedPreferences.getString("vast_tag_url", "");
        if (string13 == null) {
            string13 = "";
        }
        String str11 = string11;
        long j = sharedPreferences.getLong("vast_skip_ms", 5000L);
        String string14 = sharedPreferences.getString("maintenance_message", "");
        if (string14 == null) {
            string14 = "";
        }
        String string15 = sharedPreferences.getString("alert_message", "");
        if (string15 == null) {
            string15 = "";
        }
        String string16 = sharedPreferences.getString("alert_title", "");
        if (string16 == null) {
            string16 = "";
        }
        String str12 = string16;
        boolean z5 = sharedPreferences.getBoolean("welcome_enabled", false);
        String string17 = sharedPreferences.getString("welcome_title", "");
        if (string17 == null) {
            string17 = "";
        }
        String string18 = sharedPreferences.getString("welcome_message", "");
        String str13 = string18 == null ? "" : string18;
        String str14 = string17;
        boolean z6 = sharedPreferences.getBoolean("alert_translatable", true);
        String string19 = sharedPreferences.getString("alert_btn_text", "");
        if (string19 == null) {
            string19 = "";
        }
        String string20 = sharedPreferences.getString("alert_btn_url", "");
        String str15 = string20 == null ? "" : string20;
        String string21 = sharedPreferences.getString("alert_btn2_text", "");
        String str16 = string21 == null ? "" : string21;
        String string22 = sharedPreferences.getString("alert_btn2_url", "");
        String str17 = string22 == null ? "" : string22;
        String string23 = sharedPreferences.getString("alert_dismiss_btn", "");
        String str18 = string23 == null ? "" : string23;
        String str19 = string19;
        boolean z7 = sharedPreferences.getBoolean("welcome_translatable", true);
        String string24 = sharedPreferences.getString("welcome_btn_text", "");
        if (string24 == null) {
            string24 = "";
        }
        String string25 = sharedPreferences.getString("welcome_btn_url", "");
        String str20 = string25 == null ? "" : string25;
        String string26 = sharedPreferences.getString("welcome_btn2_text", "");
        String str21 = string26 == null ? "" : string26;
        String string27 = sharedPreferences.getString("welcome_btn2_url", "");
        String str22 = string27 == null ? "" : string27;
        String string28 = sharedPreferences.getString("welcome_dismiss_btn", "");
        String str23 = string28 == null ? "" : string28;
        try {
            String string29 = sharedPreferences.getString("server_descriptions", "[]");
            if (string29 != null) {
                str10 = string29;
            }
            str = string24;
            try {
                ww1 ww1Var = new ww1(str10, new im0(16));
                ArrayList arrayList5 = new ArrayList();
                str2 = string15;
                try {
                    z = z3;
                    try {
                        if (ww1Var.c() != '[') {
                            throw ww1Var.f("A JSONArray text must start with '['");
                        }
                        char c2 = ww1Var.c();
                        if (c2 == 0) {
                            throw ww1Var.f("Expected a ',' or ']'");
                        }
                        if (c2 != ']') {
                            ww1Var.a();
                            while (true) {
                                if (ww1Var.c() == ',') {
                                    ww1Var.a();
                                    arrayList5.add(tw1.c);
                                } else {
                                    ww1Var.a();
                                    arrayList5.add(ww1Var.e());
                                }
                                char c3 = ww1Var.c();
                                if (c3 == 0) {
                                    throw ww1Var.f("Expected a ',' or ']'");
                                }
                                if (c3 != ',') {
                                    if (c3 == ']') {
                                        break;
                                    }
                                    throw ww1Var.f("Expected a ',' or ']'");
                                }
                                char c4 = ww1Var.c();
                                if (c4 == 0) {
                                    throw ww1Var.f("Expected a ',' or ']'");
                                }
                                if (c4 == ']' || c4 == ',') {
                                    break;
                                    break;
                                }
                                ww1Var.a();
                            }
                        }
                        mv1 mv1VarH = q46.h(0, arrayList5.size());
                        A = new ArrayList(kc0.B(mv1VarH, 10));
                        Iterator it = mv1VarH.iterator();
                        while (((lv1) it).T) {
                            int iNextInt = ((lv1) it).nextInt();
                            Object obj2 = (iNextInt < 0 || iNextInt >= arrayList5.size()) ? null : arrayList5.get(iNextInt);
                            A.add(tw1.c.equals(obj2) ? "" : obj2.toString());
                        }
                        z2 = A instanceof dm3;
                        r3 = A;
                        if (z2) {
                            r3 = j21.R;
                        }
                        List list = (List) r3;
                        String string30 = sharedPreferences.getString("server_order", "");
                        xv1.c(string30);
                        List listA1 = c24.a0(string30, new String[]{","}, 0, 6);
                        arrayList = new ArrayList();
                        for (Object obj3 : listA1) {
                            if (((String) obj3).length() > 0) {
                                arrayList.add(obj3);
                            }
                        }
                        String string31 = sharedPreferences.getString("blocked_titles", "");
                        xv1.c(string31);
                        List listA2 = c24.a0(string31, new String[]{","}, 0, 6);
                        arrayList2 = new ArrayList();
                        for (Object obj4 : listA2) {
                            if (((String) obj4).length() > 0) {
                                arrayList2.add(obj4);
                            }
                        }
                        Set setB0 = ic0.B0(arrayList2);
                        String string32 = sharedPreferences.getString("anime_server_order", "");
                        xv1.c(string32);
                        List listA3 = c24.a0(string32, new String[]{","}, 0, 6);
                        arrayList3 = new ArrayList();
                        for (Object obj5 : listA3) {
                            if (((String) obj5).length() > 0) {
                                arrayList3.add(obj5);
                            }
                        }
                        string = sharedPreferences.getString("lampac_host", "");
                        if (string == null) {
                            string = "";
                        }
                        string2 = sharedPreferences.getString("source_hosts", "");
                        if (string2 == null) {
                            string2 = "";
                        }
                        string3 = sharedPreferences.getString("social_signal_url", "");
                        if (string3 == null) {
                            str3 = "";
                        } else {
                            str3 = string3;
                        }
                        string4 = sharedPreferences.getString("social_telegram_url", "");
                        if (string4 == null) {
                            str4 = "";
                        } else {
                            str4 = string4;
                        }
                        string5 = sharedPreferences.getString("tmdb_api_key", "");
                        if (string5 == null) {
                            str5 = "";
                        } else {
                            str5 = string5;
                        }
                        String str24 = string;
                        boolean z8 = sharedPreferences.getBoolean("ad_popup_enabled", false);
                        boolean z9 = sharedPreferences.getBoolean("encdec_enabled", true);
                        boolean z10 = sharedPreferences.getBoolean("mapple_prefetch", true);
                        boolean z11 = sharedPreferences.getBoolean("sub_listen", true);
                        boolean z12 = sharedPreferences.getBoolean("settings_show_help", true);
                        boolean z13 = sharedPreferences.getBoolean("settings_show_vpn", true);
                        string6 = sharedPreferences.getString("ad_popup_url", "");
                        if (string6 == null) {
                            str6 = "";
                        } else {
                            str6 = string6;
                        }
                        int i3 = sharedPreferences.getInt("ad_popup_close_after", 0);
                        int i4 = sharedPreferences.getInt("ad_popup_auto_close", 10);
                        boolean z14 = sharedPreferences.getBoolean("banner_enabled", false);
                        string7 = sharedPreferences.getString("banner_url", "");
                        if (string7 == null) {
                            str7 = "";
                        } else {
                            str7 = string7;
                        }
                        string8 = sharedPreferences.getString("ad_web", "");
                        if (string8 == null) {
                            str8 = "";
                        } else {
                            str8 = string8;
                        }
                        boolean z15 = sharedPreferences.getBoolean("premium_enabled", false);
                        string9 = sharedPreferences.getString("vip_price_usd", "10");
                        if (string9 == null) {
                            str9 = "10";
                        } else {
                            str9 = string9;
                        }
                        return new nj3(z, i, arrayList4, i2, str11, string12, z4, string13, j, string14, str2, str12, z5, str14, str13, z6, str19, str15, str16, str17, str18, z7, str, str20, str21, str22, str23, list, arrayList, setB0, arrayList3, str24, string2, str5, str3, str4, z8, z9, z10, z11, z12, z13, str6, i3, i4, z14, str7, str8, z15, str9, sharedPreferences.getBoolean("founders_enabled", true));
                    } catch (Throwable th) {
                        th = th;
                        A = o56.a(th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = z3;
                    A = o56.a(th);
                    z2 = A instanceof dm3;
                    r3 = A;
                    if (z2) {
                        r3 = j21.R;
                    }
                    List list2 = (List) r3;
                    String string33 = sharedPreferences.getString("server_order", "");
                    xv1.c(string33);
                    List listA4 = c24.a0(string33, new String[]{","}, 0, 6);
                    arrayList = new ArrayList();
                    while (r0.hasNext()) {
                        if (((String) obj3).length() > 0) {
                            arrayList.add(obj3);
                        }
                    }
                    String string34 = sharedPreferences.getString("blocked_titles", "");
                    xv1.c(string34);
                    List listA5 = c24.a0(string34, new String[]{","}, 0, 6);
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                        if (((String) obj4).length() > 0) {
                            arrayList2.add(obj4);
                        }
                    }
                    Set setB1 = ic0.B0(arrayList2);
                    String string35 = sharedPreferences.getString("anime_server_order", "");
                    xv1.c(string35);
                    List listA6 = c24.a0(string35, new String[]{","}, 0, 6);
                    arrayList3 = new ArrayList();
                    while (r2.hasNext()) {
                        if (((String) obj5).length() > 0) {
                            arrayList3.add(obj5);
                        }
                    }
                    string = sharedPreferences.getString("lampac_host", "");
                    if (string == null) {
                        string = "";
                    }
                    string2 = sharedPreferences.getString("source_hosts", "");
                    if (string2 == null) {
                        string2 = "";
                    }
                    string3 = sharedPreferences.getString("social_signal_url", "");
                    if (string3 == null) {
                        str3 = "";
                    } else {
                        str3 = string3;
                    }
                    string4 = sharedPreferences.getString("social_telegram_url", "");
                    if (string4 == null) {
                        str4 = "";
                    } else {
                        str4 = string4;
                    }
                    string5 = sharedPreferences.getString("tmdb_api_key", "");
                    if (string5 == null) {
                        str5 = "";
                    } else {
                        str5 = string5;
                    }
                    String str25 = string;
                    boolean z16 = sharedPreferences.getBoolean("ad_popup_enabled", false);
                    boolean z17 = sharedPreferences.getBoolean("encdec_enabled", true);
                    boolean z18 = sharedPreferences.getBoolean("mapple_prefetch", true);
                    boolean z19 = sharedPreferences.getBoolean("sub_listen", true);
                    boolean z110 = sharedPreferences.getBoolean("settings_show_help", true);
                    boolean z111 = sharedPreferences.getBoolean("settings_show_vpn", true);
                    string6 = sharedPreferences.getString("ad_popup_url", "");
                    if (string6 == null) {
                        str6 = "";
                    } else {
                        str6 = string6;
                    }
                    int i5 = sharedPreferences.getInt("ad_popup_close_after", 0);
                    int i6 = sharedPreferences.getInt("ad_popup_auto_close", 10);
                    boolean z112 = sharedPreferences.getBoolean("banner_enabled", false);
                    string7 = sharedPreferences.getString("banner_url", "");
                    if (string7 == null) {
                        str7 = "";
                    } else {
                        str7 = string7;
                    }
                    string8 = sharedPreferences.getString("ad_web", "");
                    if (string8 == null) {
                        str8 = "";
                    } else {
                        str8 = string8;
                    }
                    boolean z113 = sharedPreferences.getBoolean("premium_enabled", false);
                    string9 = sharedPreferences.getString("vip_price_usd", "10");
                    if (string9 == null) {
                        str9 = "10";
                    } else {
                        str9 = string9;
                    }
                    return new nj3(z, i, arrayList4, i2, str11, string12, z4, string13, j, string14, str2, str12, z5, str14, str13, z6, str19, str15, str16, str17, str18, z7, str, str20, str21, str22, str23, list2, arrayList, setB1, arrayList3, str25, string2, str5, str3, str4, z16, z17, z18, z19, z110, z111, str6, i5, i6, z112, str7, str8, z113, str9, sharedPreferences.getBoolean("founders_enabled", true));
                }
            } catch (Throwable th3) {
                th = th3;
                str2 = string15;
                z = z3;
                A = o56.a(th);
                z2 = A instanceof dm3;
                r3 = A;
                if (z2) {
                    r3 = j21.R;
                }
                List list3 = (List) r3;
                String string36 = sharedPreferences.getString("server_order", "");
                xv1.c(string36);
                List listA7 = c24.a0(string36, new String[]{","}, 0, 6);
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (((String) obj3).length() > 0) {
                        arrayList.add(obj3);
                    }
                }
                String string37 = sharedPreferences.getString("blocked_titles", "");
                xv1.c(string37);
                List listA8 = c24.a0(string37, new String[]{","}, 0, 6);
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    if (((String) obj4).length() > 0) {
                        arrayList2.add(obj4);
                    }
                }
                Set setB2 = ic0.B0(arrayList2);
                String string38 = sharedPreferences.getString("anime_server_order", "");
                xv1.c(string38);
                List listA9 = c24.a0(string38, new String[]{","}, 0, 6);
                arrayList3 = new ArrayList();
                while (r2.hasNext()) {
                    if (((String) obj5).length() > 0) {
                        arrayList3.add(obj5);
                    }
                }
                string = sharedPreferences.getString("lampac_host", "");
                if (string == null) {
                    string = "";
                }
                string2 = sharedPreferences.getString("source_hosts", "");
                if (string2 == null) {
                    string2 = "";
                }
                string3 = sharedPreferences.getString("social_signal_url", "");
                if (string3 == null) {
                    str3 = "";
                } else {
                    str3 = string3;
                }
                string4 = sharedPreferences.getString("social_telegram_url", "");
                if (string4 == null) {
                    str4 = "";
                } else {
                    str4 = string4;
                }
                string5 = sharedPreferences.getString("tmdb_api_key", "");
                if (string5 == null) {
                    str5 = "";
                } else {
                    str5 = string5;
                }
                String str26 = string;
                boolean z114 = sharedPreferences.getBoolean("ad_popup_enabled", false);
                boolean z115 = sharedPreferences.getBoolean("encdec_enabled", true);
                boolean z116 = sharedPreferences.getBoolean("mapple_prefetch", true);
                boolean z117 = sharedPreferences.getBoolean("sub_listen", true);
                boolean z118 = sharedPreferences.getBoolean("settings_show_help", true);
                boolean z119 = sharedPreferences.getBoolean("settings_show_vpn", true);
                string6 = sharedPreferences.getString("ad_popup_url", "");
                if (string6 == null) {
                    str6 = "";
                } else {
                    str6 = string6;
                }
                int i7 = sharedPreferences.getInt("ad_popup_close_after", 0);
                int i8 = sharedPreferences.getInt("ad_popup_auto_close", 10);
                boolean z1110 = sharedPreferences.getBoolean("banner_enabled", false);
                string7 = sharedPreferences.getString("banner_url", "");
                if (string7 == null) {
                    str7 = "";
                } else {
                    str7 = string7;
                }
                string8 = sharedPreferences.getString("ad_web", "");
                if (string8 == null) {
                    str8 = "";
                } else {
                    str8 = string8;
                }
                boolean z1111 = sharedPreferences.getBoolean("premium_enabled", false);
                string9 = sharedPreferences.getString("vip_price_usd", "10");
                if (string9 == null) {
                    str9 = "10";
                } else {
                    str9 = string9;
                }
                return new nj3(z, i, arrayList4, i2, str11, string12, z4, string13, j, string14, str2, str12, z5, str14, str13, z6, str19, str15, str16, str17, str18, z7, str, str20, str21, str22, str23, list3, arrayList, setB2, arrayList3, str26, string2, str5, str3, str4, z114, z115, z116, z117, z118, z119, str6, i7, i8, z1110, str7, str8, z1111, str9, sharedPreferences.getBoolean("founders_enabled", true));
            }
        } catch (Throwable th4) {
            th = th4;
            str = string24;
        }
    }

    public static nj3 d(Context context) {
        xv1.f(context, "ctx");
        nj3 nj3Var = b;
        if (nj3Var != null) {
            return nj3Var;
        }
        nj3 nj3VarC = c(context);
        b = nj3VarC;
        a(nj3VarC);
        return nj3VarC;
    }

    public static void e(Context context, nj3 nj3Var) {
        context.getApplicationContext().getSharedPreferences("remote_config_cache", 0).edit().putBoolean("lock_enabled", nj3Var.a).putInt("lock_generation", nj3Var.b).putString("lock_pass_hashes", ic0.a0(nj3Var.c, ",", null, null, null, 62)).putInt("min_version_code", nj3Var.d).putString("force_update_message", nj3Var.e).putString("force_update_url", nj3Var.f).putBoolean("vast_enabled", nj3Var.g).putString("vast_tag_url", nj3Var.h).putLong("vast_skip_ms", nj3Var.i).putString("maintenance_message", nj3Var.j).putString("alert_message", nj3Var.k).putString("alert_title", nj3Var.l).putBoolean("welcome_enabled", nj3Var.m).putString("welcome_title", nj3Var.n).putString("welcome_message", nj3Var.o).putBoolean("alert_translatable", nj3Var.p).putString("alert_btn_text", nj3Var.q).putString("alert_btn_url", nj3Var.r).putString("alert_btn2_text", nj3Var.s).putString("alert_btn2_url", nj3Var.t).putString("alert_dismiss_btn", nj3Var.u).putBoolean("welcome_translatable", nj3Var.v).putString("welcome_btn_text", nj3Var.w).putString("welcome_btn_url", nj3Var.x).putString("welcome_btn2_text", nj3Var.y).putString("welcome_btn2_url", nj3Var.z).putString("welcome_dismiss_btn", nj3Var.A).putString("server_descriptions", new rw1((Collection) nj3Var.B).toString()).putString("server_order", ic0.a0(nj3Var.C, ",", null, null, null, 62)).putString("blocked_titles", ic0.a0(nj3Var.D, ",", null, null, null, 62)).putString("anime_server_order", ic0.a0(nj3Var.E, ",", null, null, null, 62)).putString("lampac_host", nj3Var.F).putString("source_hosts", nj3Var.G).putString("social_signal_url", nj3Var.I).putString("social_telegram_url", nj3Var.J).putString("tmdb_api_key", nj3Var.H).putBoolean("ad_popup_enabled", nj3Var.K).putBoolean("encdec_enabled", nj3Var.L).putBoolean("mapple_prefetch", nj3Var.M).putBoolean("sub_listen", nj3Var.N).putBoolean("settings_show_help", nj3Var.O).putBoolean("settings_show_vpn", nj3Var.P).putString("ad_popup_url", nj3Var.Q).putInt("ad_popup_close_after", nj3Var.R).putInt("ad_popup_auto_close", nj3Var.S).putBoolean("banner_enabled", nj3Var.T).putString("banner_url", nj3Var.U).putString("ad_web", nj3Var.V).putBoolean("premium_enabled", nj3Var.W).putString("vip_price_usd", nj3Var.X).putBoolean("founders_enabled", nj3Var.Y).apply();
    }
}
