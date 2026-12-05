package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class j93 {
    public static volatile SharedPreferences b;
    public static final j93 a = new j93();
    public static final List c = jc0.v("midnight", "sunset", "ocean");
    public static final List d = jc0.v(5, 10, 15, 20, 30, 0);
    public static final List e = jc0.v("suboff_", "suboff2_", "suboff3_", "suboff4_", "suboff5_");
    public static final ConcurrentHashMap f = new ConcurrentHashMap();

    public static String B(Context context) {
        xv1.f(context, "ctx");
        String string = v(context).getString(TMDb3.Params.Key.LANGUAGE, "system");
        return string == null ? "system" : string;
    }

    public static qw2 C(Context context, int i) {
        Integer numK;
        Integer numK2;
        int iIntValue = 1;
        xv1.f(context, "ctx");
        String string = v(context).getString("last_se_" + i, null);
        if (string == null) {
            return new qw2(1, 1);
        }
        List listZ = c24.Z(string, new char[]{':'}, 6);
        String str = (String) ic0.W(0, listZ);
        int iIntValue2 = (str == null || (numK2 = j24.k(str)) == null) ? 1 : numK2.intValue();
        String str2 = (String) ic0.W(1, listZ);
        if (str2 != null && (numK = j24.k(str2)) != null) {
            iIntValue = numK.intValue();
        }
        return new qw2(Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue));
    }

    public static int D(Context context) {
        xv1.f(context, "ctx");
        return v(context).getInt("layout_generation", 0);
    }

    public static void E(Context context) {
        xv1.f(context, "ctx");
        v(context).edit().putBoolean("long_press_discovered", true).apply();
    }

    public static void F(Context context, List list) {
        xv1.f(context, "ctx");
        if (list.isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferencesV = v(context);
        Set<String> set = n21.R;
        Set<String> stringSet = sharedPreferencesV.getStringSet("sync_removed_history", set);
        if (stringSet != null) {
            set = stringSet;
        }
        HashSet hashSet = new HashSet(set);
        hashSet.addAll(list);
        sharedPreferencesV.edit().putStringSet("sync_removed_history", hashSet).apply();
    }

    public static void G(Context context, List list) {
        if (list.isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferencesV = v(context);
        Set<String> set = n21.R;
        Set<String> stringSet = sharedPreferencesV.getStringSet("sync_removed_resume_keys", set);
        if (stringSet != null) {
            set = stringSet;
        }
        HashSet hashSet = new HashSet(set);
        hashSet.addAll(list);
        int size = hashSet.size();
        Set<String> setB0 = hashSet;
        if (size > 2000) {
            setB0 = ic0.B0(ic0.q0(2000, ic0.w0(hashSet)));
        }
        sharedPreferencesV.edit().putStringSet("sync_removed_resume_keys", setB0).apply();
    }

    public static int H(Context context) {
        int I = I(context);
        if (!v(context).getBoolean("data_saver", false)) {
            return I;
        }
        if (I == 0) {
            return 720;
        }
        return Math.min(I, 720);
    }

    public static int I(Context context) {
        xv1.f(context, "ctx");
        return v(context).getInt("preferred_resolution", 0);
    }

    public static String J(Context context) {
        xv1.f(context, "ctx");
        String string = v(context).getString("preferred_server", null);
        if (string == null || c24.J(string)) {
            return null;
        }
        return string;
    }

    public static String K(Context context) {
        xv1.f(context, "ctx");
        String string = v(context).getString("pref_subtitle_lang", "system");
        if (string == null) {
            string = "system";
        }
        if (string.equals("system")) {
            String language = Locale.getDefault().getLanguage();
            xv1.e(language, "getLanguage(...)");
            return language;
        }
        if (string.equals("English")) {
            return TranslateLanguage.ENGLISH;
        }
        return string.equals("Dutch") ? TranslateLanguage.DUTCH : string;
    }

    public static boolean L(zc zcVar, int i) {
        if (D(zcVar) == i) {
            return false;
        }
        zcVar.recreate();
        return true;
    }

    public static String M(String str) {
        return t00.z("resume_", str);
    }

    public static qw2 N(Context context, String str) {
        Long l;
        Long l2;
        xv1.f(str, "key");
        String string = v(context).getString("rsync_".concat(str), null);
        if (string == null || (l = j24.l(c24.j0(string, ':'))) == null || (l2 = j24.l(c24.e0(string, ':', string))) == null) {
            return null;
        }
        return new qw2(l, l2);
    }

    public static int R(Context context, float f2) {
        return (int) (f2 * context.getResources().getDisplayMetrics().density * (c96.c(context) ? r0(context) : 1.0f));
    }

    public static Integer S(Context context, int i, int i2, ArrayList arrayList) {
        Object objPrevious;
        int iIntValue;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((Number) obj).intValue() >= 1) {
                arrayList2.add(obj);
            }
        }
        List listN0 = ic0.n0(ic0.O(arrayList2));
        Object obj2 = null;
        if (listN0.isEmpty()) {
            return null;
        }
        if (v(context).contains("last_se_" + i)) {
            qw2 qw2VarC = C(context, i);
            int iIntValue2 = ((Number) qw2VarC.R).intValue();
            int iIntValue3 = ((Number) qw2VarC.S).intValue();
            if (iIntValue2 == i2 && listN0.contains(Integer.valueOf(iIntValue3))) {
                return Integer.valueOf(iIntValue3);
            }
        }
        ListIterator listIterator = listN0.listIterator(listN0.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            iIntValue = ((Number) objPrevious).intValue();
            if (y(context, i, i2, iIntValue)) {
                break;
            }
        } while (w(context, i + ":s" + i2 + "e" + iIntValue) <= 0);
        Integer num = (Integer) objPrevious;
        if (num == null) {
            return (Integer) ic0.U(listN0);
        }
        int iIntValue4 = num.intValue();
        if (y(context, i, i2, iIntValue4)) {
            for (Object obj3 : listN0) {
                if (((Number) obj3).intValue() > iIntValue4) {
                    obj2 = obj3;
                    break;
                }
            }
            Integer num2 = (Integer) obj2;
            if (num2 != null) {
                return num2;
            }
        }
        return num;
    }

    public static void X(Context context, int i, int i2, int i3, boolean z) {
        SharedPreferences.Editor editorEdit = v(context).edit();
        editorEdit.putBoolean(t(i, i2, i3), z);
        editorEdit.apply();
    }

    public static void Y(Context context, int i, int i2, int i3) {
        v(context).edit().putString(cd2.l(i, "last_se_"), i2 + ":" + i3).apply();
    }

    public static void Z(Context context, String str, long j, long j2) {
        xv1.f(str, "key");
        v(context).edit().putString("rsync_".concat(str), j + ":" + j2).apply();
    }

    public static void a0(Context context, String str, long j) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        v(context).edit().putLong(M(str), j).apply();
        t0(context, str);
    }

    public static void b0(Context context, int i) {
        v(context).edit().putInt("subtitle_position", q46.d(i, -8, 8)).apply();
    }

    public static void c0(Context context, boolean z) {
        v(context).edit().putBoolean("tv_nav_side", z).putInt("layout_generation", v(context).getInt("layout_generation", 0) + 1).apply();
    }

    public static void d0(Context context, float f2) {
        v(context).edit().putFloat("tv_poster_scale", q46.c(f2, 0.8f, 1.6f)).putInt("layout_generation", v(context).getInt("layout_generation", 0) + 1).apply();
    }

    public static void e0(Context context, float f2) {
        v(context).edit().putFloat("tv_ui_scale", q46.c(f2, 0.78f, 1.2f)).putInt("layout_generation", v(context).getInt("layout_generation", 0) + 1).apply();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0071  */
    public static void f0(Context context, int i, float f2, boolean z) {
        boolean z2;
        if (i <= 0) {
            return;
        }
        SharedPreferences.Editor editorEdit = v(context).edit();
        if (z) {
            editorEdit.putFloat(cd2.l(i, "wprog_"), q46.c(f2, 0.02f, 0.98f));
        } else {
            if (f2 <= 0.01f || f2 >= 0.97f) {
                if (f2 >= 0.97f) {
                    if (v(context).contains("wprog_" + i)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                editorEdit.remove("wprog_" + i);
                editorEdit.apply();
                if (z2) {
                    G(context, v66.p("wprog:" + i));
                    return;
                }
                return;
            }
            editorEdit.putFloat("wprog_" + i, f2);
        }
        editorEdit.apply();
        t0(context, "wprog:" + i);
    }

    public static boolean g(zc zcVar) {
        return Build.VERSION.SDK_INT >= 26 && zcVar.getPackageManager().hasSystemFeature("android.software.picture_in_picture") && v(zcVar).getBoolean("auto_pip", true);
    }

    public static boolean g0(Context context) {
        xv1.f(context, "ctx");
        if (c96.c(context)) {
            return false;
        }
        return !v(context).getBoolean("long_press_discovered", false);
    }

    public static boolean h(Context context) {
        Object objA;
        xv1.f(context, "ctx");
        if (v(context).getBoolean("wifi_only", false)) {
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                try {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                    if (networkCapabilities != null) {
                        objA = Boolean.valueOf(!networkCapabilities.hasCapability(11));
                        Object obj = Boolean.FALSE;
                        if (objA instanceof dm3) {
                            objA = obj;
                        }
                        return ((Boolean) objA).booleanValue();
                    }
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
            }
        }
        return false;
    }

    public static boolean h0(Context context) {
        List list = ix2.a;
        if (ix2.h(context)) {
            return false;
        }
        return v(context).getBoolean("show_adult", true);
    }

    public static int i(Context context) {
        int i = v(context).getInt("auth_rejections", 0) + 1;
        v(context).edit().putInt("auth_rejections", i).apply();
        return i;
    }

    public static void j(Context context) {
        v(context).edit().putInt("layout_generation", D(context) + 1).apply();
    }

    public static int j0(Context context) {
        xv1.f(context, "ctx");
        return v(context).getInt("subtitle_color", -1);
    }

    public static void k(Context context, boolean z) {
        SharedPreferences sharedPreferencesV = v(context);
        SharedPreferences.Editor editorEdit = sharedPreferencesV.edit();
        Set<String> setKeySet = sharedPreferencesV.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            xv1.c(str);
            if ((k24.u(str, "resume_", false) && !str.equals("resume_playback")) || k24.u(str, "wprog_", false)) {
                arrayList.add(obj);
            }
        }
        List<String> listW0 = ic0.w0(arrayList);
        Iterator it = listW0.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        if (!z) {
            editorEdit.remove("sync_removed_resume_keys");
        }
        Set<String> setKeySet2 = sharedPreferencesV.getAll().keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setKeySet2) {
            String str2 = (String) obj2;
            xv1.c(str2);
            if (k24.u(str2, "rsync_", false)) {
                arrayList2.add(obj2);
            }
        }
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            editorEdit.remove((String) obj3);
        }
        editorEdit.apply();
        if (z) {
            ArrayList arrayList3 = new ArrayList(kc0.B(listW0, 10));
            for (String str3 : listW0) {
                xv1.c(str3);
                arrayList3.add(k24.u(str3, "wprog_", false) ? "wprog:".concat(c24.S(str3, "wprog_")) : c24.S(str3, "resume_"));
            }
            G(context, arrayList3);
        }
    }

    public static int k0(Context context) {
        xv1.f(context, "ctx");
        return q46.d(v(context).getInt("subtitle_position", 0), -8, 8);
    }

    public static void l(Context context) {
        int i;
        SharedPreferences sharedPreferencesV = v(context);
        SharedPreferences.Editor editorEdit = sharedPreferencesV.edit();
        Set<String> setKeySet = sharedPreferencesV.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            xv1.c(str);
            if (k24.u(str, "wprog_", false)) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            editorEdit.remove((String) obj);
        }
        editorEdit.apply();
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            String str2 = (String) obj2;
            xv1.c(str2);
            arrayList2.add("wprog:".concat(c24.S(str2, "wprog_")));
        }
        G(context, arrayList2);
    }

    public static float l0(Context context) {
        xv1.f(context, "ctx");
        return v(context).getFloat("subtitle_scale", 1.0f);
    }

    public static Set m0(Context context) {
        xv1.f(context, "ctx");
        SharedPreferences sharedPreferencesV = v(context);
        n21 n21Var = n21.R;
        Set<String> stringSet = sharedPreferencesV.getStringSet("sync_removed_resume_keys", n21Var);
        return stringSet == null ? n21Var : stringSet;
    }

    public static void n(Context context, String str) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        v(context).edit().remove(M(str)).apply();
        G(context, v66.p(str));
    }

    public static String n0(Context context) {
        String string = v(context).getString("tv_backdrop_style", "art");
        if (string == null || (!string.equals("art") && !c.contains(string))) {
            string = null;
        }
        return string == null ? "art" : string;
    }

    public static void o(Context context, Set set) {
        xv1.f(context, "ctx");
        xv1.f(set, "applied");
        if (set.isEmpty()) {
            return;
        }
        SharedPreferences sharedPreferencesV = v(context);
        Set<String> set2 = n21.R;
        Set<String> stringSet = sharedPreferencesV.getStringSet("sync_removed_resume_keys", set2);
        if (stringSet != null) {
            set2 = stringSet;
        }
        sharedPreferencesV.edit().putStringSet("sync_removed_resume_keys", cu3.e(set2, set)).apply();
    }

    public static float o0(Context context) {
        float fC = q46.c(v(context).getFloat("tv_blur_intensity", 0.87f), 0.0f, 2.0f);
        if (fC == 1.0f) {
            return 0.87f;
        }
        return fC;
    }

    public static void p(Context context, int i) {
        xv1.f(context, "ctx");
        if (i <= 0) {
            return;
        }
        v(context).edit().remove("wprog_" + i).apply();
        G(context, v66.p("wprog:" + i));
    }

    public static boolean p0(Context context) {
        xv1.f(context, "ctx");
        return v(context).getBoolean("tv_card_wide", false);
    }

    public static int q(Context context) {
        xv1.f(context, "ctx");
        return v(context).getInt("credits_countdown", 10);
    }

    public static boolean q0(Context context) {
        xv1.f(context, "ctx");
        return v(context).getBoolean("tv_nav_side", true);
    }

    public static String r(Context context) {
        xv1.f(context, "ctx");
        SharedPreferences sharedPreferencesV = v(context);
        String string = sharedPreferencesV.getString("device_id", null);
        if (string != null && !c24.J(string)) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        sharedPreferencesV.edit().putString("device_id", string2).apply();
        return string2;
    }

    public static float r0(Context context) {
        xv1.f(context, "ctx");
        return q46.c(v(context).getFloat("tv_poster_scale", 1.0f), 0.8f, 1.6f);
    }

    public static void s(Context context) {
        int i;
        SharedPreferences sharedPreferencesV = v(context);
        Set<String> setKeySet = sharedPreferencesV.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            List<String> list = e;
            if (list == null || !list.isEmpty()) {
                for (String str2 : list) {
                    xv1.c(str);
                    if (k24.u(str, str2, false)) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesV.edit();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            editorEdit.remove((String) obj);
        }
        editorEdit.apply();
    }

    public static float s0(Context context) {
        xv1.f(context, "ctx");
        return q46.c(v(context).getFloat("tv_ui_scale", 0.85f), 0.78f, 1.2f);
    }

    public static String t(int i, int i2, int i3) {
        StringBuilder sbK = sc0.k(i, i2, "ep_watched_", "_s", "e");
        sbK.append(i3);
        return sbK.toString();
    }

    public static void t0(Context context, String str) {
        SharedPreferences sharedPreferencesV = v(context);
        Set<String> set = n21.R;
        Set<String> stringSet = sharedPreferencesV.getStringSet("sync_removed_resume_keys", set);
        if (stringSet != null) {
            set = stringSet;
        }
        if (set.contains(str)) {
            sharedPreferencesV.edit().putStringSet("sync_removed_resume_keys", cu3.d(str, set)).apply();
        }
    }

    public static float u(Context context, int i, int i2, int i3, int i4) {
        String str = i + ":s" + i2 + "e" + i3;
        long jW = w(context, str);
        if (jW <= 0) {
            return 0.0f;
        }
        long j = v(context).getLong("epdur_".concat(str), 0L);
        Long lValueOf = Long.valueOf(j);
        if (j <= 0) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : ((long) i4) * 60000;
        if (jLongValue <= 0) {
            return 0.0f;
        }
        return q46.c(jW / jLongValue, 0.01f, 0.98f);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    public static float u0(Context context, int i) {
        Object objA;
        Number number;
        float fFloatValue;
        xv1.f(context, "ctx");
        if (i <= 0) {
            return 0.0f;
        }
        String strL = cd2.l(i, "wprog_");
        SharedPreferences sharedPreferencesV = v(context);
        try {
            try {
                return sharedPreferencesV.getFloat(strL, 0.0f);
            } catch (Throwable th) {
                objA = o56.a(th);
                if (objA instanceof dm3) {
                    objA = null;
                }
                number = objA instanceof Number ? (Number) objA : null;
                if (number != null) {
                    fFloatValue = number.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                sharedPreferencesV.edit().putFloat(strL, q46.c(fFloatValue, 0.0f, 1.0f)).apply();
                return q46.c(fFloatValue, 0.0f, 1.0f);
            }
        } catch (ClassCastException unused) {
            objA = sharedPreferencesV.getAll().get(strL);
            if (objA instanceof dm3) {
                objA = null;
            }
            if (objA instanceof Number) {
            }
            if (number != null) {
                fFloatValue = number.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            sharedPreferencesV.edit().putFloat(strL, q46.c(fFloatValue, 0.0f, 1.0f)).apply();
            return q46.c(fFloatValue, 0.0f, 1.0f);
        }
    }

    public static SharedPreferences v(Context context) {
        xv1.f(context, "ctx");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("clipbox_prefs", 0);
        xv1.e(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public static long w(Context context, String str) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        return v(context).getLong(M(str), 0L);
    }

    public static boolean y(Context context, int i, int i2, int i3) {
        xv1.f(context, "ctx");
        return v(context).getBoolean(t(i, i2, i3), false);
    }

    public final boolean A(Context context) {
        xv1.f(context, "ctx");
        try {
            return x(context).getBoolean("auth_vip", false);
        } catch (Exception e2) {
            e2.getMessage();
            return false;
        }
    }

    public final void O(Context context, String str, String str2, int i) {
        xv1.f(context, "ctx");
        xv1.f(str, "token");
        xv1.f(str2, "username");
        SharedPreferences.Editor editorEdit = x(context).edit();
        String str3 = (String) f.get(str);
        if (str3 != null) {
            str = str3;
        }
        editorEdit.putString("auth_token", str).putString("auth_username", str2).putInt("auth_user_id", i).apply();
    }

    public final void P(Context context, boolean z) {
        xv1.f(context, "ctx");
        Q("", context, z, false);
    }

    public final void Q(String str, Context context, boolean z, boolean z2) {
        xv1.f(context, "ctx");
        boolean zA = A(context);
        x(context).edit().putBoolean("auth_vip", z).apply();
        if (str.length() > 0 || !z) {
            W(context, z ? str : "");
        }
        if (z2 && !zA && z) {
            new Handler(Looper.getMainLooper()).post(new y7(str, 3));
        }
    }

    public final void T(Context context, String str) {
        xv1.f(context, "ctx");
        x(context).edit().putString("auth_avatar", str).apply();
    }

    public final void U(Context context, long j) {
        xv1.f(context, "ctx");
        x(context).edit().putLong("auth_created_at", j).apply();
    }

    public final void V(Context context, String str) {
        xv1.f(context, "ctx");
        xv1.f(str, "name");
        x(context).edit().putString("auth_display_name", str).apply();
    }

    public final void W(Context context, String str) {
        xv1.f(context, "ctx");
        x(context).edit().putString("auth_tier", str).apply();
    }

    public final String a(Context context) {
        try {
            return x(context).getString("auth_avatar", null);
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public final String b(Context context) {
        xv1.f(context, "ctx");
        try {
            String string = x(context).getString("auth_display_name", "");
            return string == null ? "" : string;
        } catch (Exception e2) {
            e2.getMessage();
            return "";
        }
    }

    public final String c(Context context) {
        try {
            String string = x(context).getString("auth_tier", "");
            return string == null ? "" : string;
        } catch (Exception e2) {
            e2.getMessage();
            return "";
        }
    }

    public final String d(Context context) {
        xv1.f(context, "ctx");
        try {
            return x(context).getString("auth_token", null);
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public final int e(Context context) {
        xv1.f(context, "ctx");
        try {
            return x(context).getInt("auth_user_id", -1);
        } catch (Exception e2) {
            e2.getMessage();
            return -1;
        }
    }

    public final String f(Context context) {
        xv1.f(context, "ctx");
        try {
            return x(context).getString("auth_username", null);
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public final String i0(Context context) {
        xv1.f(context, "ctx");
        String strB = b(context);
        if (c24.J(strB)) {
            String strF = a.f(context);
            if (strF == null) {
                strF = "";
            }
            strB = strF;
        }
        if (c24.J(strB)) {
            return null;
        }
        return strB;
    }

    public final void m(Context context) {
        v(context).edit().remove("auth_rejections").apply();
        x(context).edit().remove("auth_token").remove("auth_username").remove("auth_user_id").remove("auth_vip").remove("auth_avatar").remove("auth_created_at").remove("auth_tier").remove("auth_display_name").apply();
        b = null;
    }

    public final synchronized SharedPreferences x(Context context) {
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences("clipbox_secure_prefs_plain", 0);
        if (v(context).getBoolean("secure_prefs_unavailable", false)) {
            b = sharedPreferences2;
            xv1.e(sharedPreferences2, "also(...)");
            return sharedPreferences2;
        }
        try {
            MasterKey masterKeyBuild = new MasterKey.Builder(context, MasterKey.DEFAULT_MASTER_KEY_ALIAS).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build();
            xv1.e(masterKeyBuild, "build(...)");
            sharedPreferences2 = EncryptedSharedPreferences.create(context.getApplicationContext(), "clipbox_secure_prefs", masterKeyBuild, EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
        } catch (Exception e2) {
            e2.getMessage();
            v(context).edit().putBoolean("secure_prefs_unavailable", true).apply();
        }
        b = sharedPreferences2;
        xv1.e(sharedPreferences2, "also(...)");
        return sharedPreferences2;
    }

    public final boolean z(Context context) {
        xv1.f(context, "ctx");
        return d(context) != null;
    }
}
