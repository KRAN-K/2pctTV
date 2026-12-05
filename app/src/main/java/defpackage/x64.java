package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.clipbox.player.ClipBoxApplication;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x64 {
    public static volatile boolean e;
    public static volatile boolean f;
    public static volatile boolean g;
    public static volatile tz3 h;
    public static volatile boolean j;
    public static Map l;
    public static boolean m;
    public static volatile boolean o;
    public static volatile String p;
    public static volatile boolean q;
    public static final x64 a = new x64();
    public static final nj0 b = e86.a(y76.c(new l44(), jw0.b));
    public static final Set c = cu3.i(TMDb3.Params.Key.LANGUAGE, "subtitle_scale", "subtitle_bg", "subtitle_color", "autoplay_next", "resume_playback", "double_tap_seek", "gestures_enabled", "pref_subtitle_lang", "auto_enable_subtitles", "show_adult", "show_poster_meta", "auto_pip", "auto_resume", "notifications_enabled", "rotation_locked", "rotation_landscape", "subtitle_position", "subtitle_auto_sync", "audio_normalize", "autoplay_next_episode", "credits_countdown");
    public static final Set d = Collections.synchronizedSet(new HashSet());
    public static final jo2 i = new jo2();
    public static final HashMap k = new HashMap();
    public static final HashMap n = new HashMap();
    public static final jo2 r = new jo2();

    public static void A(Context context) {
        ni5.a(context);
        j93.a.m(context);
        ic3 ic3Var = ic3.a;
        ic3.f(context);
    }

    public static final void a(Context context, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            if (!k24.u(str, "wprog:", false)) {
                j93 j93Var = j93.a;
                qw2 qw2VarN = j93.N(context, str);
                Context context2 = context;
                j93.Z(context2, str, qw2VarN != null ? ((Number) qw2VarN.R).longValue() : 0L, jLongValue);
                context = context2;
            }
        }
    }

    public static final void b(Context context) {
        if (f || j) {
            return;
        }
        if (e) {
            g = true;
        } else {
            r(context);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0215  */
    /* JADX WARN: Code duplicated, block: B:78:0x0237  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0259  */
    /* JADX WARN: Code duplicated, block: B:86:0x026a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0259 -> B:83:0x0260). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x02dc -> B:100:0x02e3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(java.lang.String r26, java.util.List r27, defpackage.sj0 r28) {
        /*
            Method dump skipped, instruction units count: 810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x64.c(java.lang.String, java.util.List, sj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object d(Context context, String str, List list, tf1 tf1Var, sj0 sj0Var) throws Throwable {
        t64 t64Var;
        List list2;
        tf1 tf1Var2;
        Context context2;
        String str2;
        jo2 jo2Var;
        List list3;
        go2 go2Var;
        x64 x64Var = a;
        if (sj0Var instanceof t64) {
            t64Var = (t64) sj0Var;
            int i2 = t64Var.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t64Var.X = i2 - Integer.MIN_VALUE;
            } else {
                t64Var = new t64(sj0Var);
            }
        } else {
            t64Var = new t64(sj0Var);
        }
        Object objU = t64Var.W;
        tk0 tk0Var = tk0.R;
        int i3 = t64Var.X;
        try {
            if (i3 == 0) {
                o56.d(objU);
                t64Var.R = context;
                t64Var.S = str;
                list2 = list;
                t64Var.T = list2;
                t64Var.U = (v54) tf1Var;
                jo2 jo2Var2 = r;
                t64Var.V = jo2Var2;
                t64Var.X = 1;
                if (jo2Var2.d(t64Var) != tk0Var) {
                    tf1Var2 = tf1Var;
                    context2 = context;
                    str2 = str;
                    jo2Var = jo2Var2;
                }
                return tk0Var;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var = (go2) t64Var.R;
                try {
                    o56.d(objU);
                    Boolean bool = (Boolean) objU;
                    bool.getClass();
                    ((jo2) go2Var).e(null);
                    return bool;
                } catch (Throwable th) {
                    th = th;
                    ((jo2) go2Var).e(null);
                    throw th;
                }
            }
            jo2Var = t64Var.V;
            tf1 tf1Var3 = (tf1) t64Var.U;
            list2 = t64Var.T;
            String str3 = t64Var.S;
            Context context3 = (Context) t64Var.R;
            o56.d(objU);
            tf1Var2 = tf1Var3;
            str2 = str3;
            context2 = context3;
            List listE = q42.e(list3, q42.a(context2, str2));
            qw2 qw2Var = new qw2(list3, listE);
            u64 u64Var = new u64(tf1Var2, list3, listE, context2, str2, null);
            t64Var.R = jo2Var;
            t64Var.S = null;
            t64Var.T = null;
            t64Var.U = null;
            t64Var.V = null;
            t64Var.X = 2;
            objU = x64Var.u(str2, qw2Var, u64Var, t64Var);
            if (objU != tk0Var) {
                go2Var = jo2Var;
                Boolean bool2 = (Boolean) objU;
                bool2.getClass();
                ((jo2) go2Var).e(null);
                return bool2;
            }
            return tk0Var;
        } catch (Throwable th2) {
            th = th2;
            go2Var = jo2Var;
            ((jo2) go2Var).e(null);
            throw th;
        }
        list3 = list2;
    }

    public static final void e(tw1 tw1Var) {
        Iterator itN = tw1Var.n();
        boolean z = false;
        while (itN.hasNext()) {
            if (d.remove(itN.next())) {
                z = true;
            }
        }
        if (z) {
            try {
                ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
                y(r66.c());
            } catch (Throwable th) {
                o56.a(th);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    public static void g(Context context, String str, long j2, long j3) {
        long jMax = j2;
        boolean z = false;
        if (k24.u(str, "wprog:", false)) {
            Integer numK = j24.k(c24.S(str, "wprog:"));
            if (numK != null) {
                int iIntValue = numK.intValue();
                j93 j93Var = j93.a;
                if (j93.u0(context, iIntValue) <= 0.0f) {
                    d35 d35Var = d35.a;
                    List<b35> listB = d35.b(context);
                    if (!listB.isEmpty()) {
                        for (b35 b35Var : listB) {
                            if (b35Var.a == iIntValue && xv1.a(b35Var.b, "tv")) {
                                z = true;
                                break;
                            }
                        }
                    }
                    j93 j93Var2 = j93.a;
                    j93.f0(context, iIntValue, jMax / 1000.0f, z);
                    return;
                }
                return;
            }
            return;
        }
        j93 j93Var3 = j93.a;
        long jW = j93.w(context, str);
        qw2 qw2VarN = j93.N(context, str);
        boolean z2 = j93.v(context).getBoolean("sync_positions_pending", false);
        if (j3 <= 0 || qw2VarN == null) {
            jMax = Math.max(jW, jMax);
        } else {
            Object obj = qw2VarN.S;
            if (z2) {
                jMax = Math.max(jW, jMax);
            } else if (j3 <= ((Number) qw2VarN.R).longValue()) {
                jMax = jW;
            } else {
                Number number = (Number) obj;
                if (jMax == number.longValue()) {
                    jMax = jW;
                } else if (Math.abs(jW - number.longValue()) >= 30000) {
                    jMax = Math.max(jW, jMax);
                }
            }
        }
        if (jMax != jW) {
            j93.a0(context, str, jMax);
        }
        if (j3 > 0) {
            j93.Z(context, str, Math.max(j3, qw2VarN != null ? ((Number) qw2VarN.R).longValue() : 0L), jMax);
        }
    }

    public static tw1 h(Context context) {
        tw1 tw1Var = new tw1();
        j93 j93Var = j93.a;
        Map<String, ?> all = j93.v(context).getAll();
        xv1.e(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                xv1.c(key);
                if (n(key)) {
                    if (value instanceof Boolean) {
                        tw1Var.z(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        tw1Var.y(Integer.valueOf(((Number) value).intValue()), key);
                    } else if (value instanceof Long) {
                        tw1Var.y(Long.valueOf(((Number) value).longValue()), key);
                    } else if (value instanceof Float) {
                        tw1Var.y(Double.valueOf(((Number) value).floatValue()), key);
                    } else if (value instanceof String) {
                        tw1Var.y(value, key);
                    }
                }
            }
        }
        return tw1Var;
    }

    public static void k(Context context) {
        tz3 tz3Var = h;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        Context applicationContext = context.getApplicationContext();
        xv1.e(applicationContext, "getApplicationContext(...)");
        A(applicationContext);
    }

    public static void m(Context context, fo foVar) {
        String strD;
        xv1.f(context, "ctx");
        Context applicationContext = context.getApplicationContext();
        long j2 = foVar.b;
        long j3 = foVar.c;
        int i2 = foVar.d;
        cr crVar = cr.a;
        if (i2 == cr.m && j2 > 0) {
            j93 j93Var = j93.a;
            xv1.c(applicationContext);
            if (j2 > j93.v(applicationContext).getLong("last_lib_version", 0L) && (strD = j93Var.d(applicationContext)) != null) {
                o(applicationContext, strD, new e63(applicationContext, j2, 2));
            }
        }
        Set set = d;
        xv1.e(set, "locallyDirty");
        if (!set.isEmpty()) {
            xv1.c(applicationContext);
            String strD2 = j93.a.d(applicationContext);
            if (strD2 != null) {
                l46.c(b, null, new n3(applicationContext, strD2, (qj0) null), 3);
            }
        }
        j93 j93Var2 = j93.a;
        xv1.c(applicationContext);
        if (j93.v(applicationContext).getBoolean("sync_positions_pending", false)) {
            r(applicationContext);
        }
        if (j3 <= 0 || j3 <= j93.v(applicationContext).getLong("last_cfg_version", 0L)) {
            return;
        }
        mj3.b(applicationContext, new x81(applicationContext, j3));
    }

    public static boolean n(String str) {
        return c.contains(str) || str.equals("user_lists") || k24.u(str, "last_se_", false) || k24.u(str, "wprog_", false) || k24.u(str, "ep_watched_", false);
    }

    public static void o(Context context, String str, e63 e63Var) {
        xv1.f(context, "ctx");
        xv1.f(str, "token");
        l46.c(b, null, new h3(null, e63Var, context, str), 3);
    }

    public static void r(Context context) {
        xv1.f(context, "ctx");
        String strD = j93.a.d(context);
        if (strD == null) {
            return;
        }
        tz3 tz3Var = h;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        h = l46.c(b, null, new r3(context, strD, null), 3);
    }

    public static void v(PlayerActivity playerActivity, String str) {
        xv1.f(str, "key");
        String strD = j93.a.d(playerActivity);
        if (strD == null) {
            return;
        }
        l46.c(b, null, new s43(playerActivity.getApplicationContext(), strD, str, null), 3);
    }

    public static void w(zc zcVar, bf1 bf1Var) {
        Context applicationContext = zcVar.getApplicationContext();
        j93 j93Var = j93.a;
        xv1.c(applicationContext);
        String strD = j93Var.d(applicationContext);
        if (strD == null) {
            return;
        }
        l46.c(b, null, new j3((qj0) null, bf1Var, applicationContext, strD), 3);
    }

    public static LinkedHashMap x(Context context) {
        j93 j93Var = j93.a;
        Map<String, ?> all = j93.v(context).getAll();
        xv1.c(all);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it.next();
            String key = next.getKey();
            Object value = next.getValue();
            xv1.c(key);
            if (k24.u(key, "resume_", false) && !key.equals("resume_playback")) {
                Long l2 = value instanceof Long ? (Long) value : null;
                if ((l2 != null ? l2.longValue() : 0L) > 0) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(q82.c(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            xv1.c(str);
            linkedHashMap2.put(c24.S(str, "resume_"), entry.getValue());
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(q82.c(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object key2 = entry2.getKey();
            Object value2 = entry2.getValue();
            xv1.d(value2, "null cannot be cast to non-null type kotlin.Long");
            linkedHashMap3.put(key2, (Long) value2);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Map.Entry<String, ?> entry3 : all.entrySet()) {
            String key3 = entry3.getKey();
            Object value3 = entry3.getValue();
            xv1.c(key3);
            if (k24.u(key3, "wprog_", false)) {
                Float f2 = value3 instanceof Float ? (Float) value3 : null;
                if ((f2 != null ? f2.floatValue() : 0.0f) > 0.0f) {
                    linkedHashMap4.put(entry3.getKey(), entry3.getValue());
                }
            }
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(q82.c(linkedHashMap4.size()));
        for (Map.Entry entry4 : linkedHashMap4.entrySet()) {
            String str2 = (String) entry4.getKey();
            xv1.c(str2);
            linkedHashMap5.put("wprog:".concat(c24.S(str2, "wprog_")), entry4.getValue());
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap(q82.c(linkedHashMap5.size()));
        for (Map.Entry entry5 : linkedHashMap5.entrySet()) {
            Object key4 = entry5.getKey();
            Object value4 = entry5.getValue();
            xv1.d(value4, "null cannot be cast to non-null type kotlin.Float");
            linkedHashMap6.put(key4, Long.valueOf(q46.e((long) (((Float) value4).floatValue() * 1000.0f), 1L, 1000L)));
        }
        return q82.h(linkedHashMap3, linkedHashMap6);
    }

    public static void y(ClipBoxApplication clipBoxApplication) {
        HashSet hashSet;
        Set set = d;
        xv1.e(set, "locallyDirty");
        synchronized (set) {
            hashSet = new HashSet(set);
        }
        j93 j93Var = j93.a;
        j93.v(clipBoxApplication).edit().putStringSet("sync_dirty_keys", hashSet).apply();
    }

    public static void z(Context context, df1 df1Var) {
        Context applicationContext = context.getApplicationContext();
        j93 j93Var = j93.a;
        xv1.c(applicationContext);
        String strD = j93Var.d(applicationContext);
        if (strD == null) {
            ni5.a(applicationContext);
            j93Var.m(applicationContext);
            ic3 ic3Var = ic3.a;
            ic3.f(applicationContext);
            if (df1Var != null) {
                df1Var.invoke(e64.R);
                return;
            }
            return;
        }
        tz3 tz3Var = h;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        Set setA = q42.a(applicationContext, "watchlist");
        Set setA2 = q42.a(applicationContext, "favourites");
        j93Var.m(applicationContext);
        l46.c(b, null, new w64(applicationContext, strD, setA, setA2, df1Var, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [f64, java.lang.Object, qj0, sj0] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v3, types: [df1] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, jo2] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object i(gc3 gc3Var, sj0 sj0Var) throws Throwable {
        ?? f64Var;
        ?? r12;
        ?? r11;
        ?? r13;
        kk0 kk0VarC;
        li liVar;
        kk0 kk0VarC2;
        li liVar2;
        ?? r0;
        Object obj;
        if (sj0Var instanceof f64) {
            f64 f64Var2 = (f64) sj0Var;
            int i2 = f64Var2.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f64Var2.V = i2 - Integer.MIN_VALUE;
                f64Var = f64Var2;
            } else {
                f64Var = new f64(this, sj0Var);
            }
        } else {
            f64Var = new f64(this, sj0Var);
        }
        Object obj2 = f64Var.T;
        tk0 tk0Var = tk0.R;
        int i3 = f64Var.V;
        int i4 = 6;
        int i5 = 2;
        qj0 qj0Var = null;
        try {
            try {
                try {
                    if (i3 == 0) {
                        o56.d(obj2);
                        tz3 tz3Var = h;
                        if (tz3Var != null) {
                            tz3Var.d(null);
                        }
                        ?? r14 = i;
                        f64Var.R = gc3Var;
                        f64Var.S = r14;
                        f64Var.V = 1;
                        Object objD = r14.d(f64Var);
                        r11 = gc3Var;
                        r12 = r14;
                        if (objD != tk0Var) {
                        }
                        return tk0Var;
                    }
                    if (i3 != 1) {
                        if (i3 == 2) {
                            go2 go2Var = (go2) f64Var.R;
                            try {
                                o56.d(obj2);
                                r13 = go2Var;
                                try {
                                    vq2 vq2Var = vq2.S;
                                    yr0 yr0Var = jw0.a;
                                    vj1 vj1Var = r72.a;
                                    vq2Var.getClass();
                                    kk0VarC2 = y76.c(vq2Var, vj1Var);
                                    liVar2 = new li(i5, i4, qj0Var);
                                    f64Var.R = r13;
                                    f64Var.S = obj2;
                                    f64Var.V = 3;
                                    if (l46.g(kk0VarC2, liVar2, f64Var) != tk0Var) {
                                        r0 = r13;
                                        obj = obj2;
                                    }
                                    return tk0Var;
                                } catch (Throwable th) {
                                    f64Var = r13;
                                    th = th;
                                    ((jo2) f64Var).e(null);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                r12 = go2Var;
                                th = th2;
                                vq2 vq2Var2 = vq2.S;
                                yr0 yr0Var2 = jw0.a;
                                vj1 vj1Var2 = r72.a;
                                vq2Var2.getClass();
                                kk0VarC = y76.c(vq2Var2, vj1Var2);
                                liVar = new li(i5, i4, qj0Var);
                                f64Var.R = r12;
                                f64Var.S = th;
                                f64Var.V = 4;
                                if (l46.g(kk0VarC, liVar, f64Var) != tk0Var) {
                                    throw th;
                                }
                            }
                        } else {
                            if (i3 != 3) {
                                if (i3 != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                th = (Throwable) f64Var.S;
                                o56.d(obj2);
                                throw th;
                            }
                            obj = f64Var.S;
                            go2 go2Var2 = (go2) f64Var.R;
                            o56.d(obj2);
                            r0 = go2Var2;
                        }
                        ((jo2) r0).e(null);
                        return obj;
                    }
                    go2 go2Var3 = (go2) f64Var.S;
                    df1 df1Var = (df1) f64Var.R;
                    o56.d(obj2);
                    r12 = go2Var3;
                    r11 = df1Var;
                    f64Var.R = r12;
                    f64Var.S = null;
                    f64Var.V = 2;
                    Object objInvoke = r11.invoke(f64Var);
                    if (objInvoke != tk0Var) {
                        ?? r9 = r12;
                        obj2 = objInvoke;
                        r13 = r9;
                        vq2 vq2Var3 = vq2.S;
                        yr0 yr0Var3 = jw0.a;
                        vj1 vj1Var3 = r72.a;
                        vq2Var3.getClass();
                        kk0VarC2 = y76.c(vq2Var3, vj1Var3);
                        liVar2 = new li(i5, i4, qj0Var);
                        f64Var.R = r13;
                        f64Var.S = obj2;
                        f64Var.V = 3;
                        if (l46.g(kk0VarC2, liVar2, f64Var) != tk0Var) {
                            r0 = r13;
                            obj = obj2;
                            ((jo2) r0).e(null);
                            return obj;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    vq2 vq2Var4 = vq2.S;
                    yr0 yr0Var4 = jw0.a;
                    vj1 vj1Var4 = r72.a;
                    vq2Var4.getClass();
                    kk0VarC = y76.c(vq2Var4, vj1Var4);
                    liVar = new li(i5, i4, qj0Var);
                    f64Var.R = r12;
                    f64Var.S = th;
                    f64Var.V = 4;
                    if (l46.g(kk0VarC, liVar, f64Var) != tk0Var) {
                        throw th;
                    }
                }
                j = true;
                return tk0Var;
            } catch (Throwable th4) {
                th = th4;
                f64Var = r12;
                ((jo2) f64Var).e(null);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object j(Context context, sj0 sj0Var) {
        g64 g64Var;
        String strD;
        x64 x64Var;
        Object objQ;
        Context context2;
        String str;
        x64 x64Var2;
        Object objS;
        if (sj0Var instanceof g64) {
            g64Var = (g64) sj0Var;
            int i2 = g64Var.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g64Var.W = i2 - Integer.MIN_VALUE;
            } else {
                g64Var = new g64(this, sj0Var);
            }
        } else {
            g64Var = new g64(this, sj0Var);
        }
        g64 g64Var2 = g64Var;
        Object obj = g64Var2.U;
        tk0 tk0Var = tk0.R;
        int i3 = g64Var2.W;
        if (i3 == 0) {
            o56.d(obj);
            strD = j93.a.d(context);
            if (strD == null) {
                return Boolean.TRUE;
            }
            if (q && xv1.a(p, strD)) {
                context2 = context;
                str = strD;
                x64Var2 = this;
                if (!q) {
                    return Boolean.FALSE;
                }
                g64Var2.R = null;
                g64Var2.S = null;
                g64Var2.T = null;
                g64Var2.W = 2;
                objS = x64Var2.s(context2, str, q42.a(context2, "watchlist"), q42.a(context2, "favourites"), g64Var2);
                if (objS != tk0Var) {
                    return objS;
                }
            } else {
                try {
                    g64Var2.R = this;
                    g64Var2.S = context;
                    g64Var2.T = strD;
                    g64Var2.W = 1;
                    objQ = q(context, strD, g64Var2);
                    if (objQ != tk0Var) {
                        x64Var = this;
                        ((Boolean) objQ).getClass();
                        context2 = context;
                        x64Var2 = x64Var;
                        str = strD;
                        if (!q) {
                            return Boolean.FALSE;
                        }
                        g64Var2.R = null;
                        g64Var2.S = null;
                        g64Var2.T = null;
                        g64Var2.W = 2;
                        objS = x64Var2.s(context2, str, q42.a(context2, "watchlist"), q42.a(context2, "favourites"), g64Var2);
                        if (objS != tk0Var) {
                            return objS;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    x64Var = this;
                    o56.a(th);
                    context2 = context;
                    x64Var2 = x64Var;
                    str = strD;
                    if (!q) {
                        return Boolean.FALSE;
                    }
                    g64Var2.R = null;
                    g64Var2.S = null;
                    g64Var2.T = null;
                    g64Var2.W = 2;
                    objS = x64Var2.s(context2, str, q42.a(context2, "watchlist"), q42.a(context2, "favourites"), g64Var2);
                    if (objS != tk0Var) {
                        return tk0Var;
                    }
                    return objS;
                }
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                return obj;
            }
            String str2 = g64Var2.T;
            Context context3 = g64Var2.S;
            x64Var = g64Var2.R;
            try {
                o56.d(obj);
                objQ = obj;
                strD = str2;
                context = context3;
                try {
                    ((Boolean) objQ).getClass();
                } catch (Throwable th2) {
                    th = th2;
                    o56.a(th);
                }
            } catch (Throwable th3) {
                th = th3;
                strD = str2;
                context = context3;
                o56.a(th);
                context2 = context;
                x64Var2 = x64Var;
                str = strD;
                if (!q) {
                    return Boolean.FALSE;
                }
                g64Var2.R = null;
                g64Var2.S = null;
                g64Var2.T = null;
                g64Var2.W = 2;
                objS = x64Var2.s(context2, str, q42.a(context2, "watchlist"), q42.a(context2, "favourites"), g64Var2);
                if (objS != tk0Var) {
                    return tk0Var;
                }
                return objS;
            }
            context2 = context;
            x64Var2 = x64Var;
            str = strD;
            if (!q) {
                return Boolean.FALSE;
            }
            g64Var2.R = null;
            g64Var2.S = null;
            g64Var2.T = null;
            g64Var2.W = 2;
            objS = x64Var2.s(context2, str, q42.a(context2, "watchlist"), q42.a(context2, "favourites"), g64Var2);
            if (objS != tk0Var) {
                return objS;
            }
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(Object obj, String str, List list, Map map, sj0 sj0Var) {
        h64 h64Var;
        if (sj0Var instanceof h64) {
            h64Var = (h64) sj0Var;
            int i2 = h64Var.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h64Var.U = i2 - Integer.MIN_VALUE;
            } else {
                h64Var = new h64(this, sj0Var);
            }
        } else {
            h64Var = new h64(this, sj0Var);
        }
        Object objU = h64Var.S;
        Object obj2 = tk0.R;
        int i3 = h64Var.U;
        if (i3 == 0) {
            o56.d(objU);
            Throwable thA = em3.a(obj);
            if (thA == null) {
                return Boolean.TRUE;
            }
            qj0 qj0Var = null;
            pn pnVar = thA instanceof pn ? (pn) thA : null;
            Integer num = pnVar != null ? new Integer(pnVar.R) : null;
            if ((num != null && num.intValue() == 404) || (num != null && num.intValue() == 501)) {
                m = true;
                if (q) {
                    df1 i64Var = new i64(0, list, str, qj0Var);
                    h64Var.R = map;
                    h64Var.U = 1;
                    objU = u("history", list, i64Var, h64Var);
                    if (objU == obj2) {
                        return obj2;
                    }
                }
            }
            return Boolean.FALSE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        map = h64Var.R;
        o56.d(objU);
        if (((Boolean) objU).booleanValue()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(q82.c(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), new Long(((b35) entry.getValue()).g));
            }
            l = linkedHashMap;
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e0 A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #0 {all -> 0x0046, blocks: (B:14:0x0040, B:37:0x00cc, B:39:0x00e0), top: B:64:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0112  */
    /* JADX WARN: Code duplicated, block: B:52:0x011e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0138 A[Catch: all -> 0x0118, LOOP:0: B:54:0x0136->B:55:0x0138, LOOP_END, TryCatch #1 {all -> 0x0118, blocks: (B:53:0x0122, B:55:0x0138, B:56:0x014e, B:58:0x0159, B:59:0x016c, B:43:0x00fd), top: B:66:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0159 A[Catch: all -> 0x0118, TryCatch #1 {all -> 0x0118, blocks: (B:53:0x0122, B:55:0x0138, B:56:0x014e, B:58:0x0159, B:59:0x016c, B:43:0x00fd), top: B:66:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r19v0, types: [df1] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3, types: [jo2] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final Object p(Context context, String str, df1 df1Var, df1 df1Var2, rf1 rf1Var, sj0 sj0Var) throws Throwable {
        j64 j64Var;
        ?? r10;
        ?? r4;
        df1 df1Var3;
        Context context2;
        String str2;
        rf1 rf1Var2;
        ao aoVar;
        String str3;
        df1 df1Var4;
        rf1 rf1Var3;
        ?? r5;
        Context context3;
        o42 o42VarD;
        Object obj;
        o42 o42Var;
        vj1 vj1Var;
        pp ppVar;
        o42 o42Var2;
        ao aoVar2;
        o42 o42Var3;
        Context context4;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i2;
        Object obj2;
        if (sj0Var instanceof j64) {
            j64Var = (j64) sj0Var;
            int i3 = j64Var.Z;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                j64Var.Z = i3 - Integer.MIN_VALUE;
            } else {
                j64Var = new j64(this, sj0Var);
            }
        } else {
            j64Var = new j64(this, sj0Var);
        }
        Object obj3 = j64Var.X;
        tk0 tk0Var = tk0.R;
        ?? r6 = j64Var.Z;
        ?? r8 = 0;
        r8 = 0;
        try {
            if (r6 == 0) {
                o56.d(obj3);
                j64Var.R = context;
                j64Var.S = str;
                df1Var3 = df1Var2;
                j64Var.T = df1Var3;
                j64Var.U = rf1Var;
                j64Var.Z = 1;
                Object objInvoke = df1Var.invoke(j64Var);
                if (objInvoke != tk0Var) {
                    context2 = context;
                    obj3 = objInvoke;
                    str2 = str;
                    rf1Var2 = rf1Var;
                }
                return tk0Var;
            }
            if (r6 == 1) {
                rf1Var2 = (rf1) j64Var.U;
                df1Var3 = (df1) j64Var.T;
                str2 = j64Var.S;
                context2 = j64Var.R;
                o56.d(obj3);
            } else {
                if (r6 == 2) {
                    jo2 jo2Var = j64Var.W;
                    ao aoVar3 = (ao) j64Var.V;
                    rf1Var3 = (rf1) j64Var.U;
                    df1Var4 = (df1) j64Var.T;
                    String str4 = j64Var.S;
                    context3 = j64Var.R;
                    o56.d(obj3);
                    aoVar = aoVar3;
                    str3 = str4;
                    r5 = jo2Var;
                    CopyOnWriteArraySet copyOnWriteArraySet = q42.a;
                    o42VarD = q42.d((List) df1Var4.invoke(context3), aoVar, q42.a(context3, str3));
                    if (o42VarD.b) {
                        obj = null;
                        o42Var = o42VarD;
                        r5 = r5;
                        CopyOnWriteArraySet copyOnWriteArraySet2 = q42.a;
                        arrayList = aoVar.a;
                        arrayList2 = new ArrayList(kc0.B(arrayList, 10));
                        size = arrayList.size();
                        i2 = 0;
                        while (i2 < size) {
                            Object obj4 = arrayList.get(i2);
                            i2++;
                            mo2 mo2Var = (mo2) obj4;
                            CopyOnWriteArraySet copyOnWriteArraySet3 = q42.a;
                            arrayList2.add(q42.b(mo2Var.a, mo2Var.b));
                        }
                        q42.f(context3, str3, ic0.B0(arrayList2));
                        if (!o42Var.c) {
                            n.put(str3, new Integer((o42Var.a.hashCode() * 31) + 1));
                        }
                        Boolean boolValueOf = Boolean.valueOf(o42Var.c);
                        ((jo2) r5).e(obj);
                        return boolValueOf;
                    }
                    yr0 yr0Var = jw0.a;
                    vj1Var = r72.a;
                    try {
                        ppVar = new pp(rf1Var3, context3, o42VarD, r8, 8);
                        o42Var2 = o42VarD;
                        obj = null;
                        try {
                            j64Var.R = context3;
                            j64Var.S = str3;
                            j64Var.T = aoVar;
                            j64Var.U = r5;
                            j64Var.V = o42Var2;
                            j64Var.W = null;
                            j64Var.Z = 3;
                            if (l46.g(vj1Var, ppVar, j64Var) != tk0Var) {
                                aoVar2 = aoVar;
                                o42Var3 = o42Var2;
                                context4 = context3;
                                r6 = r5;
                                r8 = o42Var2;
                                obj2 = obj;
                            }
                            return tk0Var;
                        } catch (Throwable th) {
                            th = th;
                            r4 = r5;
                            r10 = obj;
                            ((jo2) r4).e(r10);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r10 = 0;
                        r4 = r5;
                        ((jo2) r4).e(r10);
                        throw th;
                    }
                }
                if (r6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o42 o42Var4 = (o42) j64Var.V;
                go2 go2Var = (go2) j64Var.U;
                aoVar2 = (ao) j64Var.T;
                str3 = j64Var.S;
                context4 = j64Var.R;
                o56.d(obj3);
                obj2 = null;
                o42Var3 = o42Var4;
                r6 = go2Var;
            }
            context3 = context4;
            aoVar = aoVar2;
            o42Var = o42Var3;
            r5 = r6;
            obj = obj2;
            CopyOnWriteArraySet copyOnWriteArraySet4 = q42.a;
            arrayList = aoVar.a;
            arrayList2 = new ArrayList(kc0.B(arrayList, 10));
            size = arrayList.size();
            i2 = 0;
            while (i2 < size) {
                Object obj5 = arrayList.get(i2);
                i2++;
                mo2 mo2Var2 = (mo2) obj5;
                CopyOnWriteArraySet copyOnWriteArraySet5 = q42.a;
                arrayList2.add(q42.b(mo2Var2.a, mo2Var2.b));
            }
            q42.f(context3, str3, ic0.B0(arrayList2));
            if (!o42Var.c) {
                n.put(str3, new Integer((o42Var.a.hashCode() * 31) + 1));
            }
            Boolean boolValueOf2 = Boolean.valueOf(o42Var.c);
            ((jo2) r5).e(obj);
            return boolValueOf2;
            Object obj6 = ((em3) obj3).R;
            if (obj6 instanceof dm3) {
                obj6 = null;
            }
            aoVar = (ao) obj6;
            if (aoVar == null) {
                return Boolean.FALSE;
            }
            j64Var.R = context2;
            j64Var.S = str2;
            j64Var.T = df1Var3;
            j64Var.U = rf1Var2;
            j64Var.V = aoVar;
            jo2 jo2Var2 = r;
            j64Var.W = jo2Var2;
            j64Var.Z = 2;
            if (jo2Var2.d(j64Var) != tk0Var) {
                str3 = str2;
                df1Var4 = df1Var3;
                rf1Var3 = rf1Var2;
                r5 = jo2Var2;
                context3 = context2;
                CopyOnWriteArraySet copyOnWriteArraySet6 = q42.a;
                o42VarD = q42.d((List) df1Var4.invoke(context3), aoVar, q42.a(context3, str3));
                if (o42VarD.b) {
                    obj = null;
                    o42Var = o42VarD;
                    r5 = r5;
                    CopyOnWriteArraySet copyOnWriteArraySet7 = q42.a;
                    arrayList = aoVar.a;
                    arrayList2 = new ArrayList(kc0.B(arrayList, 10));
                    size = arrayList.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj7 = arrayList.get(i2);
                        i2++;
                        mo2 mo2Var3 = (mo2) obj7;
                        CopyOnWriteArraySet copyOnWriteArraySet8 = q42.a;
                        arrayList2.add(q42.b(mo2Var3.a, mo2Var3.b));
                    }
                    q42.f(context3, str3, ic0.B0(arrayList2));
                    if (!o42Var.c) {
                        n.put(str3, new Integer((o42Var.a.hashCode() * 31) + 1));
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(o42Var.c);
                    ((jo2) r5).e(obj);
                    return boolValueOf3;
                }
                yr0 yr0Var2 = jw0.a;
                vj1Var = r72.a;
                ppVar = new pp(rf1Var3, context3, o42VarD, r8, 8);
                o42Var2 = o42VarD;
                obj = null;
                j64Var.R = context3;
                j64Var.S = str3;
                j64Var.T = aoVar;
                j64Var.U = r5;
                j64Var.V = o42Var2;
                j64Var.W = null;
                j64Var.Z = 3;
                if (l46.g(vj1Var, ppVar, j64Var) != tk0Var) {
                    aoVar2 = aoVar;
                    o42Var3 = o42Var2;
                    context4 = context3;
                    r6 = r5;
                    r8 = o42Var2;
                    obj2 = obj;
                    context3 = context4;
                    aoVar = aoVar2;
                    o42Var = o42Var3;
                    r5 = r6;
                    obj = obj2;
                    CopyOnWriteArraySet copyOnWriteArraySet9 = q42.a;
                    arrayList = aoVar.a;
                    arrayList2 = new ArrayList(kc0.B(arrayList, 10));
                    size = arrayList.size();
                    i2 = 0;
                    while (i2 < size) {
                        Object obj8 = arrayList.get(i2);
                        i2++;
                        mo2 mo2Var4 = (mo2) obj8;
                        CopyOnWriteArraySet copyOnWriteArraySet10 = q42.a;
                        arrayList2.add(q42.b(mo2Var4.a, mo2Var4.b));
                    }
                    q42.f(context3, str3, ic0.B0(arrayList2));
                    if (!o42Var.c) {
                        n.put(str3, new Integer((o42Var.a.hashCode() * 31) + 1));
                    }
                    Boolean boolValueOf4 = Boolean.valueOf(o42Var.c);
                    ((jo2) r5).e(obj);
                    return boolValueOf4;
                }
            }
            return tk0Var;
        } catch (Throwable th3) {
            th = th3;
            r10 = r8;
            r4 = r6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x029a A[Catch: all -> 0x021e, LOOP:5: B:101:0x0294->B:103:0x029a, LOOP_END, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:107:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:111:0x02e1 A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0307 A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x030f A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0312  */
    /* JADX WARN: Code duplicated, block: B:118:0x0317 A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0322 A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0338 A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x033e  */
    /* JADX WARN: Code duplicated, block: B:127:0x033f A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0347 A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0355 A[Catch: all -> 0x021e, TRY_LEAVE, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0363  */
    /* JADX WARN: Code duplicated, block: B:141:0x0376 A[Catch: all -> 0x021e, LOOP:7: B:139:0x0370->B:141:0x0376, LOOP_END, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:145:0x03a3 A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x03ad A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x03d4 A[LOOP:10: B:146:0x03a7->B:151:0x03d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x03db A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x03e9 A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x040d A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0414  */
    /* JADX WARN: Code duplicated, block: B:166:0x0432 A[Catch: all -> 0x021e, LOOP:9: B:164:0x042c->B:166:0x0432, LOOP_END, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0452  */
    /* JADX WARN: Code duplicated, block: B:169:0x0456  */
    /* JADX WARN: Code duplicated, block: B:172:0x0464  */
    /* JADX WARN: Code duplicated, block: B:176:0x046c  */
    /* JADX WARN: Code duplicated, block: B:179:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:182:0x04c5 A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:186:0x04de  */
    /* JADX WARN: Code duplicated, block: B:189:0x04e9 A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x050d  */
    /* JADX WARN: Code duplicated, block: B:192:0x050e  */
    /* JADX WARN: Code duplicated, block: B:194:0x0512  */
    /* JADX WARN: Code duplicated, block: B:197:0x0520 A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0539  */
    /* JADX WARN: Code duplicated, block: B:201:0x053b  */
    /* JADX WARN: Code duplicated, block: B:204:0x0549 A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x0562 A[Catch: all -> 0x0469, TRY_ENTER, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0585 A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x0593 A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:217:0x05ab A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x05bd A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x05df  */
    /* JADX WARN: Code duplicated, block: B:224:0x05f0 A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:226:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:227:0x05f9 A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0600 A[Catch: all -> 0x0469, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0610 A[Catch: all -> 0x0469, TRY_LEAVE, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x0620  */
    /* JADX WARN: Code duplicated, block: B:240:0x062a A[Catch: all -> 0x0469, TRY_LEAVE, TryCatch #5 {all -> 0x0469, blocks: (B:202:0x0545, B:204:0x0549, B:205:0x055a, B:208:0x0562, B:210:0x056e, B:212:0x0585, B:214:0x059a, B:213:0x0593, B:215:0x05a0, B:217:0x05ab, B:219:0x05bd, B:222:0x05e2, B:224:0x05f0, B:238:0x0624, B:240:0x062a, B:227:0x05f9, B:229:0x0600, B:231:0x0610, B:233:0x0617, B:235:0x061c, B:236:0x061f, B:195:0x0514, B:197:0x0520, B:198:0x0522, B:187:0x04e5, B:189:0x04e9, B:180:0x04bd, B:182:0x04c5, B:183:0x04c7, B:173:0x0466, B:177:0x046e, B:232:0x0612), top: B:276:0x0466, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x064e  */
    /* JADX WARN: Code duplicated, block: B:247:0x0650  */
    /* JADX WARN: Code duplicated, block: B:258:0x0664  */
    /* JADX WARN: Code duplicated, block: B:270:0x01b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:283:0x056e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x05a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x055a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x0624 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x0610 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:? A[LOOP:2: B:228:0x05fe->B:293:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x0237 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x03cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0367 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x0355 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:? A[LOOP:11: B:128:0x0345->B:312:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0194 A[Catch: all -> 0x007a, TryCatch #6 {all -> 0x007a, blocks: (B:20:0x0066, B:25:0x0090, B:28:0x00af, B:31:0x00d5, B:34:0x00f4, B:54:0x01af, B:37:0x010e, B:47:0x018c, B:49:0x0194, B:50:0x0196, B:43:0x013b), top: B:277:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c2 A[Catch: all -> 0x0242, TryCatch #2 {all -> 0x0242, blocks: (B:56:0x01b3, B:58:0x01c2, B:59:0x01d1, B:61:0x01d7), top: B:270:0x01b3 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01d7 A[Catch: all -> 0x0242, TRY_LEAVE, TryCatch #2 {all -> 0x0242, blocks: (B:56:0x01b3, B:58:0x01c2, B:59:0x01d1, B:61:0x01d7), top: B:270:0x01b3 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01e6 A[PHI: r1 r2 r11
  0x01e6: PHI (r1v33 java.util.List) = (r1v19 java.util.List), (r1v22 java.util.List) binds: [B:64:0x01e4, B:297:0x01e6] A[DONT_GENERATE, DONT_INLINE]
  0x01e6: PHI (r2v23 java.lang.Object) = (r2v16 java.lang.Object), (r2v18 java.lang.Object) binds: [B:64:0x01e4, B:297:0x01e6] A[DONT_GENERATE, DONT_INLINE]
  0x01e6: PHI (r11v25 boolean) = (r11v19 boolean), (r11v20 boolean) binds: [B:64:0x01e4, B:297:0x01e6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ed A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01f7 A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x020b A[Catch: all -> 0x021e, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0258 A[Catch: all -> 0x021e, TRY_LEAVE, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0266  */
    /* JADX WARN: Code duplicated, block: B:97:0x0276 A[Catch: all -> 0x021e, TRY_ENTER, TryCatch #8 {all -> 0x021e, blocks: (B:63:0x01dd, B:82:0x023e, B:66:0x01ed, B:67:0x01f1, B:69:0x01f7, B:71:0x020b, B:73:0x0215, B:78:0x0223, B:85:0x0246, B:87:0x0258, B:89:0x025f, B:91:0x0263, B:92:0x0265, B:94:0x026e, B:97:0x0276, B:100:0x028b, B:101:0x0294, B:103:0x029a, B:104:0x02bf, B:108:0x02d7, B:109:0x02db, B:111:0x02e1, B:113:0x0307, B:115:0x030f, B:118:0x0317, B:120:0x0322, B:122:0x032c, B:124:0x0338, B:138:0x0367, B:139:0x0370, B:141:0x0376, B:142:0x0396, B:152:0x03d7, B:154:0x03db, B:155:0x03e3, B:157:0x03e9, B:159:0x040d, B:162:0x0417, B:163:0x0428, B:164:0x042c, B:166:0x0432, B:168:0x0453, B:170:0x045e, B:145:0x03a3, B:146:0x03a7, B:148:0x03ad, B:150:0x03cf, B:127:0x033f, B:129:0x0347, B:131:0x0355, B:133:0x035c, B:135:0x0360, B:136:0x0362, B:88:0x025a, B:132:0x0357), top: B:280:0x01dd, inners: #1, #9 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x028a  */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x029a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:111:0x02e1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:141:0x0376, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:148:0x03ad, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x03e9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:166:0x0432, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Iterable, java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v8, types: [qj0] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final Object q(Context context, String str, sj0 sj0Var) throws Throwable {
        k64 k64Var;
        boolean z;
        k64 k64Var2;
        th3 th3Var;
        x64 x64Var;
        Context context2;
        th3 th3Var2;
        Object objL;
        String str2;
        x64 x64Var2;
        th3 th3Var3;
        boolean z2;
        List list;
        ?? r14;
        List<b35> list2;
        Object obj;
        boolean z3;
        pu4 pu4Var;
        tk0 tk0Var;
        HashSet hashSet;
        List<b35> listB;
        Map map;
        LinkedHashMap linkedHashMapN;
        Iterator it;
        Long l2;
        long jLongValue;
        List listB2;
        int iC;
        LinkedHashMap linkedHashMap;
        ArrayList arrayListY0;
        Set<String> set;
        Set<String> stringSet;
        Iterator it2;
        int size;
        int i2;
        Object obj2;
        b35 b35Var;
        String str3;
        b35 b35Var2;
        List listB3;
        ArrayList arrayList;
        b35 b35Var3;
        Iterator it3;
        boolean z4;
        zn znVar;
        List list3;
        Object obj3;
        x64 x64Var3;
        boolean z5;
        Context context3;
        int i3;
        Object obj4;
        tk0 tk0Var2;
        Object objP;
        Object objO;
        th3 th3Var4;
        Object obj5;
        String str4;
        th3 th3Var5;
        th3 th3Var6;
        Object objG;
        th3 th3Var7;
        Context context4;
        Object objN;
        Object obj6;
        th3 th3Var8;
        Context context5;
        x64 x64Var4;
        boolean z6;
        th3 th3Var9;
        th3 th3Var10;
        Object objB;
        Object obj7;
        mo moVar;
        Set setM0;
        Iterator it4;
        String str5;
        ArrayList arrayList2;
        int size2;
        int i4;
        Set set2;
        mo moVar2;
        String str6;
        ArrayList arrayList3;
        int size3;
        int i5;
        Object obj8;
        lo loVar;
        String str7;
        SharedPreferences.Editor editorEdit;
        th3 th3Var11;
        vj1 vj1Var;
        ki kiVar;
        String str8 = str;
        pu4 pu4Var2 = pu4.a;
        if (sj0Var instanceof k64) {
            k64Var = (k64) sj0Var;
            int i6 = k64Var.Z;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                k64Var.Z = i6 - Integer.MIN_VALUE;
            } else {
                k64Var = new k64(this, sj0Var);
            }
        } else {
            k64Var = new k64(this, sj0Var);
        }
        k64 k64Var3 = k64Var;
        Object obj9 = k64Var3.X;
        tk0 tk0Var3 = tk0.R;
        boolean z7 = true;
        qj0 qj0Var = null;
        boolean z8 = false;
        z8 = false;
        try {
            switch (k64Var3.Z) {
                case 0:
                    o56.d(obj9);
                    if (!xv1.a(p, str8)) {
                        n.clear();
                        l = null;
                        p = str8;
                        q = false;
                    }
                    e = true;
                    th3 th3Var12 = new th3();
                    th3 th3Var13 = new th3();
                    th3Var13.R = true;
                    l64 l64Var = new l64(str8, qj0Var, z8 ? 1 : 0);
                    oo2 oo2Var = oo2.a;
                    n nVar = new n(1, oo2Var, oo2.class, "all", "all(Landroid/content/Context;)Ljava/util/List;", 0, 23);
                    my1 my1Var = new my1(2, oo2Var, oo2.class, "replaceFromSync", "replaceFromSync(Landroid/content/Context;Ljava/util/List;)V", 0, 1);
                    k64Var3.R = this;
                    k64Var3.S = context;
                    k64Var3.T = str8;
                    k64Var3.U = th3Var12;
                    k64Var3.V = th3Var13;
                    k64Var3.Z = 1;
                    k64Var2 = k64Var3;
                    th3Var = th3Var13;
                    Object objP2 = p(context, "watchlist", l64Var, nVar, my1Var, k64Var2);
                    if (objP2 != tk0Var3) {
                        x64Var = this;
                        context2 = context;
                        obj9 = objP2;
                        th3Var2 = th3Var12;
                        if (((Boolean) obj9).booleanValue()) {
                            th3Var2.R = true;
                        }
                        cr crVar = cr.a;
                        k64Var2.R = x64Var;
                        k64Var2.S = context2;
                        k64Var2.T = str8;
                        k64Var2.U = th3Var2;
                        k64Var2.V = th3Var;
                        k64Var2.Z = 2;
                        objL = crVar.L(str8, k64Var2);
                        if (objL != tk0Var3) {
                            str2 = str8;
                            x64Var2 = x64Var;
                            th3Var3 = th3Var;
                            if (objL instanceof dm3) {
                                obj = objL;
                                pu4Var = pu4Var2;
                                tk0Var = tk0Var3;
                                z2 = false;
                            } else {
                                try {
                                    list = (List) objL;
                                    q = true;
                                    cr crVar2 = cr.a;
                                    r14 = cr.l;
                                    if (r14.isEmpty()) {
                                        list2 = list;
                                        obj = objL;
                                        z3 = true;
                                        z2 = false;
                                    } else {
                                        d35 d35Var = d35.a;
                                        listB3 = d35.b(context2);
                                        arrayList = new ArrayList();
                                        for (Object obj10 : listB3) {
                                            z2 = z8 ? 1 : 0;
                                            try {
                                                b35Var3 = (b35) obj10;
                                                if (r14.isEmpty()) {
                                                    list3 = list;
                                                    obj3 = objL;
                                                    z4 = z7;
                                                    arrayList.add(obj10);
                                                } else {
                                                    it3 = r14.iterator();
                                                    while (true) {
                                                        if (it3.hasNext()) {
                                                            z4 = z7;
                                                            znVar = (zn) it3.next();
                                                            list3 = list;
                                                            obj3 = objL;
                                                            if (znVar.a != b35Var3.a && (znVar.b.equals(b35Var3.b) || c24.J(b35Var3.b))) {
                                                                if (b35Var3.g <= znVar.c) {
                                                                }
                                                            }
                                                            list = list3;
                                                            objL = obj3;
                                                            z7 = z4;
                                                        } else {
                                                            list3 = list;
                                                            obj3 = objL;
                                                            z4 = z7;
                                                            arrayList.add(obj10);
                                                        }
                                                    }
                                                }
                                                list = list3;
                                                z8 = z2 ? 1 : 0;
                                                objL = obj3;
                                                z7 = z4;
                                            } catch (Throwable th) {
                                                th = th;
                                                z = z2;
                                                e = z;
                                                throw th;
                                            }
                                        }
                                        list2 = list;
                                        obj = objL;
                                        z3 = z7;
                                        z2 = z8 ? 1 : 0;
                                        if (arrayList.size() != listB3.size()) {
                                            f = z3;
                                            try {
                                                d35 d35Var2 = d35.a;
                                                d35.i(context2, arrayList);
                                                f = z2;
                                            } catch (Throwable th2) {
                                                f = z2;
                                                throw th2;
                                            }
                                        }
                                    }
                                    if (!list2.isEmpty()) {
                                        d35 d35Var3 = d35.a;
                                        listB2 = d35.b(context2);
                                        iC = q82.c(kc0.B(listB2, 10));
                                        if (iC < 16) {
                                            iC = 16;
                                        }
                                        linkedHashMap = new LinkedHashMap(iC);
                                        for (Object obj11 : listB2) {
                                            b35 b35Var4 = (b35) obj11;
                                            linkedHashMap.put(b35Var4.a + "_" + b35Var4.b, obj11);
                                            pu4Var2 = pu4Var2;
                                        }
                                        pu4Var = pu4Var2;
                                        arrayListY0 = ic0.y0(listB2);
                                        j93 j93Var = j93.a;
                                        SharedPreferences sharedPreferencesV = j93.v(context2);
                                        set = n21.R;
                                        stringSet = sharedPreferencesV.getStringSet("sync_removed_history", set);
                                        if (stringSet != null) {
                                            set = stringSet;
                                        }
                                        it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            b35Var = (b35) it2.next();
                                            tk0 tk0Var4 = tk0Var3;
                                            it2 = it2;
                                            str3 = b35Var.a + "_" + b35Var.b;
                                            if (!set.contains(str3)) {
                                                b35Var2 = (b35) linkedHashMap.get(str3);
                                                if (b35Var2 == null) {
                                                    arrayListY0.add(b35Var);
                                                } else {
                                                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                                                    if (b35Var.g > b35Var2.g) {
                                                        arrayListY0.remove(b35Var2);
                                                        arrayListY0.add(b35Var);
                                                    }
                                                    linkedHashMap = linkedHashMap2;
                                                }
                                            }
                                            tk0Var3 = tk0Var4;
                                        }
                                        tk0Var = tk0Var3;
                                        if (arrayListY0.size() != listB2.size()) {
                                            f = z3;
                                            try {
                                                d35 d35Var4 = d35.a;
                                                d35.i(context2, arrayListY0);
                                                f = z2;
                                            } catch (Throwable th3) {
                                                f = z2;
                                                throw th3;
                                            }
                                        } else if (!arrayListY0.isEmpty()) {
                                            size = arrayListY0.size();
                                            i2 = z2 ? 1 : 0;
                                            while (true) {
                                                if (i2 < size) {
                                                    obj2 = arrayListY0.get(i2);
                                                    i2++;
                                                    if (!listB2.contains((b35) obj2)) {
                                                        f = z3;
                                                        d35 d35Var5 = d35.a;
                                                        d35.i(context2, arrayListY0);
                                                        f = z2;
                                                    }
                                                }
                                            }
                                        }
                                        return Boolean.valueOf(th3Var11.R);
                                    }
                                    pu4Var = pu4Var2;
                                    tk0Var = tk0Var3;
                                    hashSet = new HashSet();
                                    for (b35 b35Var5 : list2) {
                                        hashSet.add(b35Var5.a + "_" + b35Var5.b);
                                    }
                                    d35 d35Var6 = d35.a;
                                    listB = d35.b(context2);
                                    if (!listB.isEmpty()) {
                                        for (b35 b35Var6 : listB) {
                                            if (hashSet.contains(b35Var6.a + "_" + b35Var6.b)) {
                                                z3 = true;
                                            } else {
                                                th3Var2.R = z3;
                                            }
                                        }
                                    }
                                    map = l;
                                    if (map != null) {
                                        linkedHashMapN = q82.n(map);
                                        it = list2.iterator();
                                        while (it.hasNext()) {
                                            b35 b35Var7 = (b35) it.next();
                                            String str9 = b35Var7.a + "_" + b35Var7.b;
                                            l2 = (Long) linkedHashMapN.get(str9);
                                            if (l2 != null) {
                                                jLongValue = l2.longValue();
                                            } else {
                                                jLongValue = 0;
                                            }
                                            Iterator it5 = it;
                                            linkedHashMapN.put(str9, new Long(Math.max(jLongValue, b35Var7.g)));
                                            it = it5;
                                        }
                                        for (zn znVar2 : r14) {
                                            linkedHashMapN.remove(znVar2.a + "_" + znVar2.b);
                                        }
                                    } else {
                                        linkedHashMapN = null;
                                    }
                                    l = linkedHashMapN;
                                } catch (Throwable th4) {
                                    th = th4;
                                    z2 = z8;
                                }
                            }
                            if (em3.a(obj) != null) {
                                z = z2;
                                try {
                                    th3Var3.R = z;
                                } catch (Throwable th5) {
                                    th = th5;
                                    e = z;
                                    throw th;
                                }
                            } else {
                                z = z2;
                            }
                            l64 l64Var2 = new l64(str2, null, 1);
                            f91 f91Var = f91.a;
                            n nVar2 = new n(1, f91Var, f91.class, "all", "all(Landroid/content/Context;)Ljava/util/List;", 0, 24);
                            my1 my1Var2 = new my1(2, f91Var, f91.class, "replaceFromSync", "replaceFromSync(Landroid/content/Context;Ljava/util/List;)V", 0, 2);
                            k64Var2.R = x64Var2;
                            k64Var2.S = context2;
                            k64Var2.T = str2;
                            k64Var2.U = th3Var2;
                            k64Var2.V = th3Var3;
                            k64Var2.Z = 3;
                            x64Var3 = x64Var2;
                            z5 = true;
                            context3 = context2;
                            k64Var3 = k64Var2;
                            i3 = 5;
                            obj4 = null;
                            tk0Var2 = tk0Var;
                            objP = x64Var3.p(context3, "favourites", l64Var2, nVar2, my1Var2, k64Var3);
                            if (objP == tk0Var2) {
                                return tk0Var2;
                            }
                            if (((Boolean) objP).booleanValue()) {
                                th3Var2.R = z5;
                            }
                            cr crVar3 = cr.a;
                            k64Var3.R = x64Var3;
                            k64Var3.S = context3;
                            k64Var3.T = str2;
                            k64Var3.U = th3Var2;
                            k64Var3.V = th3Var3;
                            k64Var3.Z = 4;
                            objO = crVar3.O(str2, k64Var3);
                            if (objO == tk0Var2) {
                                return tk0Var2;
                            }
                            th3 th3Var14 = th3Var2;
                            th3Var4 = th3Var3;
                            obj5 = objO;
                            str4 = str2;
                            th3Var5 = th3Var14;
                            th3Var6 = obj4;
                            if (!(obj5 instanceof dm3)) {
                                k64Var3.R = x64Var3;
                                k64Var3.S = context3;
                                k64Var3.T = str4;
                                k64Var3.U = th3Var5;
                                k64Var3.V = th3Var4;
                                k64Var3.W = obj5;
                                k64Var3.Z = i3;
                                yr0 yr0Var = jw0.a;
                                objG = l46.g(r72.a, new zm(context3, (tw1) obj5, th3Var6, 17), k64Var3);
                                if (objG != tk0.R) {
                                    objG = pu4Var;
                                }
                                if (objG == tk0Var2) {
                                    return tk0Var2;
                                }
                            }
                            String str10 = str4;
                            th3Var7 = th3Var5;
                            context4 = context3;
                            if (em3.a(obj5) != null) {
                                th3Var4.R = z;
                            }
                            cr crVar4 = cr.a;
                            k64Var3.R = x64Var3;
                            k64Var3.S = context4;
                            k64Var3.T = th3Var7;
                            k64Var3.U = th3Var4;
                            k64Var3.V = th3Var6;
                            k64Var3.W = th3Var6;
                            k64Var3.Z = 6;
                            objN = crVar4.N(str10, k64Var3);
                            if (objN == tk0Var2) {
                                return tk0Var2;
                            }
                            th3 th3Var15 = th3Var4;
                            obj6 = objN;
                            th3Var8 = th3Var15;
                            x64 x64Var5 = x64Var3;
                            context5 = context4;
                            x64Var4 = x64Var5;
                            try {
                                try {
                                    if (obj6 instanceof dm3) {
                                        z6 = z5;
                                        th3Var9 = th3Var7;
                                    } else {
                                        moVar = (mo) obj6;
                                        j93 j93Var2 = j93.a;
                                        setM0 = j93.m0(context5);
                                        it4 = moVar.a().iterator();
                                        while (true) {
                                            str5 = "wprog:";
                                            if (!it4.hasNext()) {
                                                z6 = z5;
                                                arrayList2 = moVar.a;
                                                size2 = arrayList2.size();
                                                i4 = z ? 1 : 0;
                                                set2 = setM0;
                                                while (i4 < size2) {
                                                    i4++;
                                                    loVar = (lo) arrayList2.get(i4);
                                                    if (!set2.contains(loVar.a)) {
                                                        g(context5, loVar.a, loVar.b, loVar.c);
                                                        moVar = moVar;
                                                        str5 = str5;
                                                        set2 = set2;
                                                        size2 = size2;
                                                        th3Var7 = th3Var7;
                                                    }
                                                    set2 = set2;
                                                }
                                                th3Var9 = th3Var7;
                                                moVar2 = moVar;
                                                str6 = str5;
                                                if (moVar2.a().isEmpty()) {
                                                    arrayList3 = moVar2.a;
                                                    if (!arrayList3.isEmpty()) {
                                                        size3 = arrayList3.size();
                                                        i5 = z ? 1 : 0;
                                                        while (true) {
                                                            if (i5 < size3) {
                                                                obj8 = arrayList3.get(i5);
                                                                i5++;
                                                                if (k24.u(((lo) obj8).a, str6, z)) {
                                                                    f = z6;
                                                                    try {
                                                                        d35 d35Var7 = d35.a;
                                                                        d35.f();
                                                                        f = z;
                                                                    } catch (Throwable th6) {
                                                                        f = z;
                                                                        throw th6;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    f = z6;
                                                    d35 d35Var8 = d35.a;
                                                    d35.f();
                                                    f = z;
                                                }
                                                return Boolean.valueOf(th3Var11.R);
                                            }
                                            str7 = (String) it4.next();
                                            if (!setM0.contains(str7)) {
                                                j93 j93Var3 = j93.a;
                                                boolean z9 = z5;
                                                xv1.f(str7, "key");
                                                editorEdit = j93.v(context5).edit();
                                                if (k24.u(str7, "wprog:", z)) {
                                                    editorEdit.remove("wprog_".concat(c24.S(str7, "wprog:")));
                                                } else {
                                                    editorEdit.remove(j93.M(str7));
                                                }
                                                editorEdit.apply();
                                                z5 = z9;
                                            }
                                        }
                                    }
                                    k64Var3.S = th3Var10;
                                    k64Var3.T = null;
                                    k64Var3.U = null;
                                    k64Var3.Z = 7;
                                    objB = e86.b(new q3(context5, (qj0) null, 5), k64Var3);
                                    if (objB == tk0.R) {
                                        obj7 = objB;
                                    } else {
                                        obj7 = pu4Var;
                                    }
                                    if (obj7 == tk0Var2) {
                                        return tk0Var2;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    o56.a(th);
                                }
                                k64Var3.R = x64Var4;
                                th3Var10 = th3Var9;
                            } catch (Throwable th8) {
                                th = th8;
                                th3Var10 = th3Var9;
                            }
                            if (em3.a(obj6) != null) {
                                th3Var8.R = z;
                            }
                            e = z;
                            o = th3Var8.R;
                            th3Var11 = th3Var10;
                            if (g) {
                                g = z;
                                th3Var11.R = z6;
                            }
                            boolean z10 = th3Var11.R;
                            vj1Var = r72.a;
                            kiVar = new ki();
                            k64Var3.R = th3Var11;
                            k64Var3.S = null;
                            k64Var3.T = null;
                            k64Var3.U = null;
                            k64Var3.Z = 8;
                            if (l46.g(vj1Var, kiVar, k64Var3) == tk0Var2) {
                                return tk0Var2;
                            }
                            return Boolean.valueOf(th3Var11.R);
                        }
                    }
                    return tk0Var3;
                case 1:
                    th3 th3Var16 = k64Var3.V;
                    th3Var2 = k64Var3.U;
                    String str11 = (String) k64Var3.T;
                    context2 = (Context) k64Var3.S;
                    x64 x64Var6 = (x64) k64Var3.R;
                    o56.d(obj9);
                    x64Var = x64Var6;
                    k64Var2 = k64Var3;
                    th3Var = th3Var16;
                    str8 = str11;
                    if (((Boolean) obj9).booleanValue()) {
                        th3Var2.R = true;
                    }
                    cr crVar5 = cr.a;
                    k64Var2.R = x64Var;
                    k64Var2.S = context2;
                    k64Var2.T = str8;
                    k64Var2.U = th3Var2;
                    k64Var2.V = th3Var;
                    k64Var2.Z = 2;
                    objL = crVar5.L(str8, k64Var2);
                    if (objL != tk0Var3) {
                        return tk0Var3;
                    }
                    str2 = str8;
                    x64Var2 = x64Var;
                    th3Var3 = th3Var;
                    if (objL instanceof dm3) {
                        list = (List) objL;
                        q = true;
                        cr crVar6 = cr.a;
                        r14 = cr.l;
                        if (r14.isEmpty()) {
                            d35 d35Var9 = d35.a;
                            listB3 = d35.b(context2);
                            arrayList = new ArrayList();
                            while (r16.hasNext()) {
                                z2 = z8 ? 1 : 0;
                                b35Var3 = (b35) obj10;
                                if (r14.isEmpty()) {
                                    list3 = list;
                                    obj3 = objL;
                                    z4 = z7;
                                    arrayList.add(obj10);
                                } else {
                                    it3 = r14.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            z4 = z7;
                                            znVar = (zn) it3.next();
                                            list3 = list;
                                            obj3 = objL;
                                            if (znVar.a != b35Var3.a) {
                                            }
                                            list = list3;
                                            objL = obj3;
                                            z7 = z4;
                                        } else {
                                            list3 = list;
                                            obj3 = objL;
                                            z4 = z7;
                                            arrayList.add(obj10);
                                        }
                                    }
                                }
                                list = list3;
                                z8 = z2 ? 1 : 0;
                                objL = obj3;
                                z7 = z4;
                            }
                            list2 = list;
                            obj = objL;
                            z3 = z7;
                            z2 = z8 ? 1 : 0;
                            if (arrayList.size() != listB3.size()) {
                                f = z3;
                                d35 d35Var10 = d35.a;
                                d35.i(context2, arrayList);
                                f = z2;
                            }
                        } else {
                            list2 = list;
                            obj = objL;
                            z3 = true;
                            z2 = false;
                        }
                        if (!list2.isEmpty()) {
                            d35 d35Var11 = d35.a;
                            listB2 = d35.b(context2);
                            iC = q82.c(kc0.B(listB2, 10));
                            if (iC < 16) {
                                iC = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iC);
                            while (r10.hasNext()) {
                                b35 b35Var8 = (b35) obj11;
                                linkedHashMap.put(b35Var8.a + "_" + b35Var8.b, obj11);
                                pu4Var2 = pu4Var2;
                            }
                            pu4Var = pu4Var2;
                            arrayListY0 = ic0.y0(listB2);
                            j93 j93Var4 = j93.a;
                            SharedPreferences sharedPreferencesV2 = j93.v(context2);
                            set = n21.R;
                            stringSet = sharedPreferencesV2.getStringSet("sync_removed_history", set);
                            if (stringSet != null) {
                                set = stringSet;
                            }
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                b35Var = (b35) it2.next();
                                tk0 tk0Var5 = tk0Var3;
                                it2 = it2;
                                str3 = b35Var.a + "_" + b35Var.b;
                                if (!set.contains(str3)) {
                                    b35Var2 = (b35) linkedHashMap.get(str3);
                                    if (b35Var2 == null) {
                                        arrayListY0.add(b35Var);
                                    } else {
                                        LinkedHashMap linkedHashMap3 = linkedHashMap;
                                        if (b35Var.g > b35Var2.g) {
                                            arrayListY0.remove(b35Var2);
                                            arrayListY0.add(b35Var);
                                        }
                                        linkedHashMap = linkedHashMap3;
                                    }
                                }
                                tk0Var3 = tk0Var5;
                            }
                            tk0Var = tk0Var3;
                            if (arrayListY0.size() != listB2.size()) {
                                f = z3;
                                d35 d35Var12 = d35.a;
                                d35.i(context2, arrayListY0);
                                f = z2;
                            } else if (!arrayListY0.isEmpty()) {
                                size = arrayListY0.size();
                                i2 = z2 ? 1 : 0;
                                while (true) {
                                    if (i2 < size) {
                                        obj2 = arrayListY0.get(i2);
                                        i2++;
                                        if (!listB2.contains((b35) obj2)) {
                                            f = z3;
                                            d35 d35Var13 = d35.a;
                                            d35.i(context2, arrayListY0);
                                            f = z2;
                                        }
                                    }
                                }
                            }
                            return Boolean.valueOf(th3Var11.R);
                        }
                        pu4Var = pu4Var2;
                        tk0Var = tk0Var3;
                        hashSet = new HashSet();
                        while (r8.hasNext()) {
                            hashSet.add(b35Var5.a + "_" + b35Var5.b);
                        }
                        d35 d35Var14 = d35.a;
                        listB = d35.b(context2);
                        if (!listB.isEmpty()) {
                            while (r8.hasNext()) {
                                if (hashSet.contains(b35Var6.a + "_" + b35Var6.b)) {
                                    th3Var2.R = z3;
                                } else {
                                    z3 = true;
                                }
                            }
                        }
                        map = l;
                        if (map != null) {
                            linkedHashMapN = q82.n(map);
                            it = list2.iterator();
                            while (it.hasNext()) {
                                b35 b35Var9 = (b35) it.next();
                                String str12 = b35Var9.a + "_" + b35Var9.b;
                                l2 = (Long) linkedHashMapN.get(str12);
                                if (l2 != null) {
                                    jLongValue = l2.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                Iterator it6 = it;
                                linkedHashMapN.put(str12, new Long(Math.max(jLongValue, b35Var9.g)));
                                it = it6;
                            }
                            while (r8.hasNext()) {
                                linkedHashMapN.remove(znVar2.a + "_" + znVar2.b);
                            }
                        } else {
                            linkedHashMapN = null;
                        }
                        l = linkedHashMapN;
                    } else {
                        obj = objL;
                        pu4Var = pu4Var2;
                        tk0Var = tk0Var3;
                        z2 = false;
                    }
                    if (em3.a(obj) != null) {
                        z = z2;
                        th3Var3.R = z;
                    } else {
                        z = z2;
                    }
                    l64 l64Var3 = new l64(str2, null, 1);
                    f91 f91Var2 = f91.a;
                    n nVar3 = new n(1, f91Var2, f91.class, "all", "all(Landroid/content/Context;)Ljava/util/List;", 0, 24);
                    my1 my1Var3 = new my1(2, f91Var2, f91.class, "replaceFromSync", "replaceFromSync(Landroid/content/Context;Ljava/util/List;)V", 0, 2);
                    k64Var2.R = x64Var2;
                    k64Var2.S = context2;
                    k64Var2.T = str2;
                    k64Var2.U = th3Var2;
                    k64Var2.V = th3Var3;
                    k64Var2.Z = 3;
                    x64Var3 = x64Var2;
                    z5 = true;
                    context3 = context2;
                    k64Var3 = k64Var2;
                    i3 = 5;
                    obj4 = null;
                    tk0Var2 = tk0Var;
                    objP = x64Var3.p(context3, "favourites", l64Var3, nVar3, my1Var3, k64Var3);
                    if (objP == tk0Var2) {
                        return tk0Var2;
                    }
                    if (((Boolean) objP).booleanValue()) {
                        th3Var2.R = z5;
                    }
                    cr crVar7 = cr.a;
                    k64Var3.R = x64Var3;
                    k64Var3.S = context3;
                    k64Var3.T = str2;
                    k64Var3.U = th3Var2;
                    k64Var3.V = th3Var3;
                    k64Var3.Z = 4;
                    objO = crVar7.O(str2, k64Var3);
                    if (objO == tk0Var2) {
                        return tk0Var2;
                    }
                    th3 th3Var17 = th3Var2;
                    th3Var4 = th3Var3;
                    obj5 = objO;
                    str4 = str2;
                    th3Var5 = th3Var17;
                    th3Var6 = obj4;
                    if (!(obj5 instanceof dm3)) {
                        k64Var3.R = x64Var3;
                        k64Var3.S = context3;
                        k64Var3.T = str4;
                        k64Var3.U = th3Var5;
                        k64Var3.V = th3Var4;
                        k64Var3.W = obj5;
                        k64Var3.Z = i3;
                        yr0 yr0Var2 = jw0.a;
                        objG = l46.g(r72.a, new zm(context3, (tw1) obj5, th3Var6, 17), k64Var3);
                        if (objG != tk0.R) {
                            objG = pu4Var;
                        }
                        if (objG == tk0Var2) {
                            return tk0Var2;
                        }
                    }
                    String str13 = str4;
                    th3Var7 = th3Var5;
                    context4 = context3;
                    if (em3.a(obj5) != null) {
                        th3Var4.R = z;
                    }
                    cr crVar8 = cr.a;
                    k64Var3.R = x64Var3;
                    k64Var3.S = context4;
                    k64Var3.T = th3Var7;
                    k64Var3.U = th3Var4;
                    k64Var3.V = th3Var6;
                    k64Var3.W = th3Var6;
                    k64Var3.Z = 6;
                    objN = crVar8.N(str13, k64Var3);
                    if (objN == tk0Var2) {
                        return tk0Var2;
                    }
                    th3 th3Var18 = th3Var4;
                    obj6 = objN;
                    th3Var8 = th3Var18;
                    x64 x64Var7 = x64Var3;
                    context5 = context4;
                    x64Var4 = x64Var7;
                    if (obj6 instanceof dm3) {
                        moVar = (mo) obj6;
                        j93 j93Var5 = j93.a;
                        setM0 = j93.m0(context5);
                        it4 = moVar.a().iterator();
                        while (true) {
                            str5 = "wprog:";
                            if (!it4.hasNext()) {
                                z6 = z5;
                                arrayList2 = moVar.a;
                                size2 = arrayList2.size();
                                i4 = z ? 1 : 0;
                                set2 = setM0;
                                while (i4 < size2) {
                                    i4++;
                                    loVar = (lo) arrayList2.get(i4);
                                    if (!set2.contains(loVar.a)) {
                                        g(context5, loVar.a, loVar.b, loVar.c);
                                        moVar = moVar;
                                        str5 = str5;
                                        set2 = set2;
                                        size2 = size2;
                                        th3Var7 = th3Var7;
                                    }
                                    set2 = set2;
                                }
                                th3Var9 = th3Var7;
                                moVar2 = moVar;
                                str6 = str5;
                                if (moVar2.a().isEmpty()) {
                                    arrayList3 = moVar2.a;
                                    if (!arrayList3.isEmpty()) {
                                        size3 = arrayList3.size();
                                        i5 = z ? 1 : 0;
                                        while (true) {
                                            if (i5 < size3) {
                                                obj8 = arrayList3.get(i5);
                                                i5++;
                                                if (k24.u(((lo) obj8).a, str6, z)) {
                                                    f = z6;
                                                    d35 d35Var15 = d35.a;
                                                    d35.f();
                                                    f = z;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    f = z6;
                                    d35 d35Var16 = d35.a;
                                    d35.f();
                                    f = z;
                                }
                                return Boolean.valueOf(th3Var11.R);
                            }
                            str7 = (String) it4.next();
                            if (!setM0.contains(str7)) {
                                j93 j93Var6 = j93.a;
                                boolean z11 = z5;
                                xv1.f(str7, "key");
                                editorEdit = j93.v(context5).edit();
                                if (k24.u(str7, "wprog:", z)) {
                                    editorEdit.remove("wprog_".concat(c24.S(str7, "wprog:")));
                                } else {
                                    editorEdit.remove(j93.M(str7));
                                }
                                editorEdit.apply();
                                z5 = z11;
                            }
                        }
                    } else {
                        z6 = z5;
                        th3Var9 = th3Var7;
                    }
                    if (em3.a(obj6) != null) {
                        th3Var8.R = z;
                    }
                    e = z;
                    o = th3Var8.R;
                    k64Var3.R = x64Var4;
                    th3Var10 = th3Var9;
                    k64Var3.S = th3Var10;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 7;
                    objB = e86.b(new q3(context5, (qj0) null, 5), k64Var3);
                    if (objB == tk0.R) {
                        obj7 = objB;
                    } else {
                        obj7 = pu4Var;
                    }
                    if (obj7 == tk0Var2) {
                        return tk0Var2;
                    }
                    th3Var11 = th3Var10;
                    if (g) {
                        g = z;
                        th3Var11.R = z6;
                    }
                    boolean z12 = th3Var11.R;
                    vj1Var = r72.a;
                    kiVar = new ki();
                    k64Var3.R = th3Var11;
                    k64Var3.S = null;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 8;
                    if (l46.g(vj1Var, kiVar, k64Var3) == tk0Var2) {
                        return tk0Var2;
                    }
                    return Boolean.valueOf(th3Var11.R);
                case 2:
                    th3Var3 = k64Var3.V;
                    th3Var2 = k64Var3.U;
                    str2 = (String) k64Var3.T;
                    context2 = (Context) k64Var3.S;
                    x64Var2 = (x64) k64Var3.R;
                    o56.d(obj9);
                    objL = ((em3) obj9).R;
                    k64Var2 = k64Var3;
                    if (objL instanceof dm3) {
                        list = (List) objL;
                        q = true;
                        cr crVar9 = cr.a;
                        r14 = cr.l;
                        if (r14.isEmpty()) {
                            d35 d35Var17 = d35.a;
                            listB3 = d35.b(context2);
                            arrayList = new ArrayList();
                            while (r16.hasNext()) {
                                z2 = z8 ? 1 : 0;
                                b35Var3 = (b35) obj10;
                                if (r14.isEmpty()) {
                                    list3 = list;
                                    obj3 = objL;
                                    z4 = z7;
                                    arrayList.add(obj10);
                                } else {
                                    it3 = r14.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            z4 = z7;
                                            znVar = (zn) it3.next();
                                            list3 = list;
                                            obj3 = objL;
                                            if (znVar.a != b35Var3.a) {
                                            }
                                            list = list3;
                                            objL = obj3;
                                            z7 = z4;
                                        } else {
                                            list3 = list;
                                            obj3 = objL;
                                            z4 = z7;
                                            arrayList.add(obj10);
                                        }
                                    }
                                }
                                list = list3;
                                z8 = z2 ? 1 : 0;
                                objL = obj3;
                                z7 = z4;
                            }
                            list2 = list;
                            obj = objL;
                            z3 = z7;
                            z2 = z8 ? 1 : 0;
                            if (arrayList.size() != listB3.size()) {
                                f = z3;
                                d35 d35Var18 = d35.a;
                                d35.i(context2, arrayList);
                                f = z2;
                            }
                        } else {
                            list2 = list;
                            obj = objL;
                            z3 = true;
                            z2 = false;
                        }
                        if (!list2.isEmpty()) {
                            d35 d35Var19 = d35.a;
                            listB2 = d35.b(context2);
                            iC = q82.c(kc0.B(listB2, 10));
                            if (iC < 16) {
                                iC = 16;
                            }
                            linkedHashMap = new LinkedHashMap(iC);
                            while (r10.hasNext()) {
                                b35 b35Var10 = (b35) obj11;
                                linkedHashMap.put(b35Var10.a + "_" + b35Var10.b, obj11);
                                pu4Var2 = pu4Var2;
                            }
                            pu4Var = pu4Var2;
                            arrayListY0 = ic0.y0(listB2);
                            j93 j93Var7 = j93.a;
                            SharedPreferences sharedPreferencesV3 = j93.v(context2);
                            set = n21.R;
                            stringSet = sharedPreferencesV3.getStringSet("sync_removed_history", set);
                            if (stringSet != null) {
                                set = stringSet;
                            }
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                b35Var = (b35) it2.next();
                                tk0 tk0Var6 = tk0Var3;
                                it2 = it2;
                                str3 = b35Var.a + "_" + b35Var.b;
                                if (!set.contains(str3)) {
                                    b35Var2 = (b35) linkedHashMap.get(str3);
                                    if (b35Var2 == null) {
                                        arrayListY0.add(b35Var);
                                    } else {
                                        LinkedHashMap linkedHashMap4 = linkedHashMap;
                                        if (b35Var.g > b35Var2.g) {
                                            arrayListY0.remove(b35Var2);
                                            arrayListY0.add(b35Var);
                                        }
                                        linkedHashMap = linkedHashMap4;
                                    }
                                }
                                tk0Var3 = tk0Var6;
                            }
                            tk0Var = tk0Var3;
                            if (arrayListY0.size() != listB2.size()) {
                                f = z3;
                                d35 d35Var110 = d35.a;
                                d35.i(context2, arrayListY0);
                                f = z2;
                            } else if (!arrayListY0.isEmpty()) {
                                size = arrayListY0.size();
                                i2 = z2 ? 1 : 0;
                                while (true) {
                                    if (i2 < size) {
                                        obj2 = arrayListY0.get(i2);
                                        i2++;
                                        if (!listB2.contains((b35) obj2)) {
                                            f = z3;
                                            d35 d35Var111 = d35.a;
                                            d35.i(context2, arrayListY0);
                                            f = z2;
                                        }
                                    }
                                }
                            }
                            return Boolean.valueOf(th3Var11.R);
                        }
                        pu4Var = pu4Var2;
                        tk0Var = tk0Var3;
                        hashSet = new HashSet();
                        while (r8.hasNext()) {
                            hashSet.add(b35Var5.a + "_" + b35Var5.b);
                        }
                        d35 d35Var112 = d35.a;
                        listB = d35.b(context2);
                        if (!listB.isEmpty()) {
                            while (r8.hasNext()) {
                                if (hashSet.contains(b35Var6.a + "_" + b35Var6.b)) {
                                    th3Var2.R = z3;
                                } else {
                                    z3 = true;
                                }
                            }
                        }
                        map = l;
                        if (map != null) {
                            linkedHashMapN = q82.n(map);
                            it = list2.iterator();
                            while (it.hasNext()) {
                                b35 b35Var11 = (b35) it.next();
                                String str14 = b35Var11.a + "_" + b35Var11.b;
                                l2 = (Long) linkedHashMapN.get(str14);
                                if (l2 != null) {
                                    jLongValue = l2.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                Iterator it7 = it;
                                linkedHashMapN.put(str14, new Long(Math.max(jLongValue, b35Var11.g)));
                                it = it7;
                            }
                            while (r8.hasNext()) {
                                linkedHashMapN.remove(znVar2.a + "_" + znVar2.b);
                            }
                        } else {
                            linkedHashMapN = null;
                        }
                        l = linkedHashMapN;
                    } else {
                        obj = objL;
                        pu4Var = pu4Var2;
                        tk0Var = tk0Var3;
                        z2 = false;
                    }
                    if (em3.a(obj) != null) {
                        z = z2;
                        th3Var3.R = z;
                    } else {
                        z = z2;
                    }
                    l64 l64Var4 = new l64(str2, null, 1);
                    f91 f91Var3 = f91.a;
                    n nVar4 = new n(1, f91Var3, f91.class, "all", "all(Landroid/content/Context;)Ljava/util/List;", 0, 24);
                    my1 my1Var4 = new my1(2, f91Var3, f91.class, "replaceFromSync", "replaceFromSync(Landroid/content/Context;Ljava/util/List;)V", 0, 2);
                    k64Var2.R = x64Var2;
                    k64Var2.S = context2;
                    k64Var2.T = str2;
                    k64Var2.U = th3Var2;
                    k64Var2.V = th3Var3;
                    k64Var2.Z = 3;
                    x64Var3 = x64Var2;
                    z5 = true;
                    context3 = context2;
                    k64Var3 = k64Var2;
                    i3 = 5;
                    obj4 = null;
                    tk0Var2 = tk0Var;
                    objP = x64Var3.p(context3, "favourites", l64Var4, nVar4, my1Var4, k64Var3);
                    if (objP == tk0Var2) {
                        return tk0Var2;
                    }
                    if (((Boolean) objP).booleanValue()) {
                        th3Var2.R = z5;
                    }
                    cr crVar10 = cr.a;
                    k64Var3.R = x64Var3;
                    k64Var3.S = context3;
                    k64Var3.T = str2;
                    k64Var3.U = th3Var2;
                    k64Var3.V = th3Var3;
                    k64Var3.Z = 4;
                    objO = crVar10.O(str2, k64Var3);
                    if (objO == tk0Var2) {
                        return tk0Var2;
                    }
                    th3 th3Var19 = th3Var2;
                    th3Var4 = th3Var3;
                    obj5 = objO;
                    str4 = str2;
                    th3Var5 = th3Var19;
                    th3Var6 = obj4;
                    if (!(obj5 instanceof dm3)) {
                        k64Var3.R = x64Var3;
                        k64Var3.S = context3;
                        k64Var3.T = str4;
                        k64Var3.U = th3Var5;
                        k64Var3.V = th3Var4;
                        k64Var3.W = obj5;
                        k64Var3.Z = i3;
                        yr0 yr0Var3 = jw0.a;
                        objG = l46.g(r72.a, new zm(context3, (tw1) obj5, th3Var6, 17), k64Var3);
                        if (objG != tk0.R) {
                            objG = pu4Var;
                        }
                        if (objG == tk0Var2) {
                            return tk0Var2;
                        }
                    }
                    String str15 = str4;
                    th3Var7 = th3Var5;
                    context4 = context3;
                    if (em3.a(obj5) != null) {
                        th3Var4.R = z;
                    }
                    cr crVar11 = cr.a;
                    k64Var3.R = x64Var3;
                    k64Var3.S = context4;
                    k64Var3.T = th3Var7;
                    k64Var3.U = th3Var4;
                    k64Var3.V = th3Var6;
                    k64Var3.W = th3Var6;
                    k64Var3.Z = 6;
                    objN = crVar11.N(str15, k64Var3);
                    if (objN == tk0Var2) {
                        return tk0Var2;
                    }
                    th3 th3Var110 = th3Var4;
                    obj6 = objN;
                    th3Var8 = th3Var110;
                    x64 x64Var8 = x64Var3;
                    context5 = context4;
                    x64Var4 = x64Var8;
                    if (obj6 instanceof dm3) {
                        moVar = (mo) obj6;
                        j93 j93Var8 = j93.a;
                        setM0 = j93.m0(context5);
                        it4 = moVar.a().iterator();
                        while (true) {
                            str5 = "wprog:";
                            if (!it4.hasNext()) {
                                z6 = z5;
                                arrayList2 = moVar.a;
                                size2 = arrayList2.size();
                                i4 = z ? 1 : 0;
                                set2 = setM0;
                                while (i4 < size2) {
                                    i4++;
                                    loVar = (lo) arrayList2.get(i4);
                                    if (!set2.contains(loVar.a)) {
                                        g(context5, loVar.a, loVar.b, loVar.c);
                                        moVar = moVar;
                                        str5 = str5;
                                        set2 = set2;
                                        size2 = size2;
                                        th3Var7 = th3Var7;
                                    }
                                    set2 = set2;
                                }
                                th3Var9 = th3Var7;
                                moVar2 = moVar;
                                str6 = str5;
                                if (moVar2.a().isEmpty()) {
                                    arrayList3 = moVar2.a;
                                    if (!arrayList3.isEmpty()) {
                                        size3 = arrayList3.size();
                                        i5 = z ? 1 : 0;
                                        while (true) {
                                            if (i5 < size3) {
                                                obj8 = arrayList3.get(i5);
                                                i5++;
                                                if (k24.u(((lo) obj8).a, str6, z)) {
                                                    f = z6;
                                                    d35 d35Var113 = d35.a;
                                                    d35.f();
                                                    f = z;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    f = z6;
                                    d35 d35Var114 = d35.a;
                                    d35.f();
                                    f = z;
                                }
                                return Boolean.valueOf(th3Var11.R);
                            }
                            str7 = (String) it4.next();
                            if (!setM0.contains(str7)) {
                                j93 j93Var9 = j93.a;
                                boolean z13 = z5;
                                xv1.f(str7, "key");
                                editorEdit = j93.v(context5).edit();
                                if (k24.u(str7, "wprog:", z)) {
                                    editorEdit.remove("wprog_".concat(c24.S(str7, "wprog:")));
                                } else {
                                    editorEdit.remove(j93.M(str7));
                                }
                                editorEdit.apply();
                                z5 = z13;
                            }
                        }
                    } else {
                        z6 = z5;
                        th3Var9 = th3Var7;
                    }
                    if (em3.a(obj6) != null) {
                        th3Var8.R = z;
                    }
                    e = z;
                    o = th3Var8.R;
                    k64Var3.R = x64Var4;
                    th3Var10 = th3Var9;
                    k64Var3.S = th3Var10;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 7;
                    objB = e86.b(new q3(context5, (qj0) null, 5), k64Var3);
                    if (objB == tk0.R) {
                        obj7 = objB;
                    } else {
                        obj7 = pu4Var;
                    }
                    if (obj7 == tk0Var2) {
                        return tk0Var2;
                    }
                    th3Var11 = th3Var10;
                    if (g) {
                        g = z;
                        th3Var11.R = z6;
                    }
                    boolean z14 = th3Var11.R;
                    vj1Var = r72.a;
                    kiVar = new ki();
                    k64Var3.R = th3Var11;
                    k64Var3.S = null;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 8;
                    if (l46.g(vj1Var, kiVar, k64Var3) == tk0Var2) {
                        return tk0Var2;
                    }
                    return Boolean.valueOf(th3Var11.R);
                case 3:
                    th3Var3 = k64Var3.V;
                    th3Var2 = k64Var3.U;
                    str2 = (String) k64Var3.T;
                    Context context6 = (Context) k64Var3.S;
                    x64 x64Var9 = (x64) k64Var3.R;
                    o56.d(obj9);
                    context3 = context6;
                    pu4Var = pu4Var2;
                    obj4 = null;
                    z = false;
                    i3 = 5;
                    objP = obj9;
                    tk0Var2 = tk0Var3;
                    x64Var3 = x64Var9;
                    z5 = true;
                    if (((Boolean) objP).booleanValue()) {
                        th3Var2.R = z5;
                    }
                    cr crVar12 = cr.a;
                    k64Var3.R = x64Var3;
                    k64Var3.S = context3;
                    k64Var3.T = str2;
                    k64Var3.U = th3Var2;
                    k64Var3.V = th3Var3;
                    k64Var3.Z = 4;
                    objO = crVar12.O(str2, k64Var3);
                    if (objO == tk0Var2) {
                        return tk0Var2;
                    }
                    th3 th3Var111 = th3Var2;
                    th3Var4 = th3Var3;
                    obj5 = objO;
                    str4 = str2;
                    th3Var5 = th3Var111;
                    th3Var6 = obj4;
                    if (!(obj5 instanceof dm3)) {
                        k64Var3.R = x64Var3;
                        k64Var3.S = context3;
                        k64Var3.T = str4;
                        k64Var3.U = th3Var5;
                        k64Var3.V = th3Var4;
                        k64Var3.W = obj5;
                        k64Var3.Z = i3;
                        yr0 yr0Var4 = jw0.a;
                        objG = l46.g(r72.a, new zm(context3, (tw1) obj5, th3Var6, 17), k64Var3);
                        if (objG != tk0.R) {
                            objG = pu4Var;
                        }
                        if (objG == tk0Var2) {
                            return tk0Var2;
                        }
                    }
                    String str16 = str4;
                    th3Var7 = th3Var5;
                    context4 = context3;
                    if (em3.a(obj5) != null) {
                        th3Var4.R = z;
                    }
                    cr crVar13 = cr.a;
                    k64Var3.R = x64Var3;
                    k64Var3.S = context4;
                    k64Var3.T = th3Var7;
                    k64Var3.U = th3Var4;
                    k64Var3.V = th3Var6;
                    k64Var3.W = th3Var6;
                    k64Var3.Z = 6;
                    objN = crVar13.N(str16, k64Var3);
                    if (objN == tk0Var2) {
                        return tk0Var2;
                    }
                    th3 th3Var112 = th3Var4;
                    obj6 = objN;
                    th3Var8 = th3Var112;
                    x64 x64Var10 = x64Var3;
                    context5 = context4;
                    x64Var4 = x64Var10;
                    if (obj6 instanceof dm3) {
                        moVar = (mo) obj6;
                        j93 j93Var10 = j93.a;
                        setM0 = j93.m0(context5);
                        it4 = moVar.a().iterator();
                        while (true) {
                            str5 = "wprog:";
                            if (!it4.hasNext()) {
                                z6 = z5;
                                arrayList2 = moVar.a;
                                size2 = arrayList2.size();
                                i4 = z ? 1 : 0;
                                set2 = setM0;
                                while (i4 < size2) {
                                    i4++;
                                    loVar = (lo) arrayList2.get(i4);
                                    if (!set2.contains(loVar.a)) {
                                        g(context5, loVar.a, loVar.b, loVar.c);
                                        moVar = moVar;
                                        str5 = str5;
                                        set2 = set2;
                                        size2 = size2;
                                        th3Var7 = th3Var7;
                                    }
                                    set2 = set2;
                                }
                                th3Var9 = th3Var7;
                                moVar2 = moVar;
                                str6 = str5;
                                if (moVar2.a().isEmpty()) {
                                    arrayList3 = moVar2.a;
                                    if (!arrayList3.isEmpty()) {
                                        size3 = arrayList3.size();
                                        i5 = z ? 1 : 0;
                                        while (true) {
                                            if (i5 < size3) {
                                                obj8 = arrayList3.get(i5);
                                                i5++;
                                                if (k24.u(((lo) obj8).a, str6, z)) {
                                                    f = z6;
                                                    d35 d35Var115 = d35.a;
                                                    d35.f();
                                                    f = z;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    f = z6;
                                    d35 d35Var116 = d35.a;
                                    d35.f();
                                    f = z;
                                }
                                return Boolean.valueOf(th3Var11.R);
                            }
                            str7 = (String) it4.next();
                            if (!setM0.contains(str7)) {
                                j93 j93Var11 = j93.a;
                                boolean z15 = z5;
                                xv1.f(str7, "key");
                                editorEdit = j93.v(context5).edit();
                                if (k24.u(str7, "wprog:", z)) {
                                    editorEdit.remove("wprog_".concat(c24.S(str7, "wprog:")));
                                } else {
                                    editorEdit.remove(j93.M(str7));
                                }
                                editorEdit.apply();
                                z5 = z15;
                            }
                        }
                    } else {
                        z6 = z5;
                        th3Var9 = th3Var7;
                    }
                    if (em3.a(obj6) != null) {
                        th3Var8.R = z;
                    }
                    e = z;
                    o = th3Var8.R;
                    k64Var3.R = x64Var4;
                    th3Var10 = th3Var9;
                    k64Var3.S = th3Var10;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 7;
                    objB = e86.b(new q3(context5, (qj0) null, 5), k64Var3);
                    if (objB == tk0.R) {
                        obj7 = objB;
                    } else {
                        obj7 = pu4Var;
                    }
                    if (obj7 == tk0Var2) {
                        return tk0Var2;
                    }
                    th3Var11 = th3Var10;
                    if (g) {
                        g = z;
                        th3Var11.R = z6;
                    }
                    boolean z16 = th3Var11.R;
                    vj1Var = r72.a;
                    kiVar = new ki();
                    k64Var3.R = th3Var11;
                    k64Var3.S = null;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 8;
                    if (l46.g(vj1Var, kiVar, k64Var3) == tk0Var2) {
                        return tk0Var2;
                    }
                    return Boolean.valueOf(th3Var11.R);
                case 4:
                    th3 th3Var20 = k64Var3.V;
                    th3 th3Var21 = k64Var3.U;
                    String str17 = (String) k64Var3.T;
                    Context context7 = (Context) k64Var3.S;
                    x64 x64Var11 = (x64) k64Var3.R;
                    o56.d(obj9);
                    context3 = context7;
                    pu4Var = pu4Var2;
                    th3Var6 = 0;
                    z = false;
                    i3 = 5;
                    str4 = str17;
                    th3Var5 = th3Var21;
                    th3Var4 = th3Var20;
                    obj5 = ((em3) obj9).R;
                    tk0Var2 = tk0Var3;
                    x64Var3 = x64Var11;
                    z5 = true;
                    if (!(obj5 instanceof dm3)) {
                        k64Var3.R = x64Var3;
                        k64Var3.S = context3;
                        k64Var3.T = str4;
                        k64Var3.U = th3Var5;
                        k64Var3.V = th3Var4;
                        k64Var3.W = obj5;
                        k64Var3.Z = i3;
                        yr0 yr0Var5 = jw0.a;
                        objG = l46.g(r72.a, new zm(context3, (tw1) obj5, th3Var6, 17), k64Var3);
                        if (objG != tk0.R) {
                            objG = pu4Var;
                        }
                        if (objG == tk0Var2) {
                            return tk0Var2;
                        }
                    }
                    String str18 = str4;
                    th3Var7 = th3Var5;
                    context4 = context3;
                    if (em3.a(obj5) != null) {
                        th3Var4.R = z;
                    }
                    cr crVar14 = cr.a;
                    k64Var3.R = x64Var3;
                    k64Var3.S = context4;
                    k64Var3.T = th3Var7;
                    k64Var3.U = th3Var4;
                    k64Var3.V = th3Var6;
                    k64Var3.W = th3Var6;
                    k64Var3.Z = 6;
                    objN = crVar14.N(str18, k64Var3);
                    if (objN == tk0Var2) {
                        return tk0Var2;
                    }
                    th3 th3Var113 = th3Var4;
                    obj6 = objN;
                    th3Var8 = th3Var113;
                    x64 x64Var12 = x64Var3;
                    context5 = context4;
                    x64Var4 = x64Var12;
                    if (obj6 instanceof dm3) {
                        moVar = (mo) obj6;
                        j93 j93Var12 = j93.a;
                        setM0 = j93.m0(context5);
                        it4 = moVar.a().iterator();
                        while (true) {
                            str5 = "wprog:";
                            if (!it4.hasNext()) {
                                z6 = z5;
                                arrayList2 = moVar.a;
                                size2 = arrayList2.size();
                                i4 = z ? 1 : 0;
                                set2 = setM0;
                                while (i4 < size2) {
                                    i4++;
                                    loVar = (lo) arrayList2.get(i4);
                                    if (!set2.contains(loVar.a)) {
                                        g(context5, loVar.a, loVar.b, loVar.c);
                                        moVar = moVar;
                                        str5 = str5;
                                        set2 = set2;
                                        size2 = size2;
                                        th3Var7 = th3Var7;
                                    }
                                    set2 = set2;
                                }
                                th3Var9 = th3Var7;
                                moVar2 = moVar;
                                str6 = str5;
                                if (moVar2.a().isEmpty()) {
                                    arrayList3 = moVar2.a;
                                    if (!arrayList3.isEmpty()) {
                                        size3 = arrayList3.size();
                                        i5 = z ? 1 : 0;
                                        while (true) {
                                            if (i5 < size3) {
                                                obj8 = arrayList3.get(i5);
                                                i5++;
                                                if (k24.u(((lo) obj8).a, str6, z)) {
                                                    f = z6;
                                                    d35 d35Var117 = d35.a;
                                                    d35.f();
                                                    f = z;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    f = z6;
                                    d35 d35Var118 = d35.a;
                                    d35.f();
                                    f = z;
                                }
                                return Boolean.valueOf(th3Var11.R);
                            }
                            str7 = (String) it4.next();
                            if (!setM0.contains(str7)) {
                                j93 j93Var13 = j93.a;
                                boolean z17 = z5;
                                xv1.f(str7, "key");
                                editorEdit = j93.v(context5).edit();
                                if (k24.u(str7, "wprog:", z)) {
                                    editorEdit.remove("wprog_".concat(c24.S(str7, "wprog:")));
                                } else {
                                    editorEdit.remove(j93.M(str7));
                                }
                                editorEdit.apply();
                                z5 = z17;
                            }
                        }
                    } else {
                        z6 = z5;
                        th3Var9 = th3Var7;
                    }
                    if (em3.a(obj6) != null) {
                        th3Var8.R = z;
                    }
                    e = z;
                    o = th3Var8.R;
                    k64Var3.R = x64Var4;
                    th3Var10 = th3Var9;
                    k64Var3.S = th3Var10;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 7;
                    objB = e86.b(new q3(context5, (qj0) null, 5), k64Var3);
                    if (objB == tk0.R) {
                        obj7 = objB;
                    } else {
                        obj7 = pu4Var;
                    }
                    if (obj7 == tk0Var2) {
                        return tk0Var2;
                    }
                    th3Var11 = th3Var10;
                    if (g) {
                        g = z;
                        th3Var11.R = z6;
                    }
                    boolean z18 = th3Var11.R;
                    vj1Var = r72.a;
                    kiVar = new ki();
                    k64Var3.R = th3Var11;
                    k64Var3.S = null;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 8;
                    if (l46.g(vj1Var, kiVar, k64Var3) == tk0Var2) {
                        return tk0Var2;
                    }
                    return Boolean.valueOf(th3Var11.R);
                case 5:
                    obj5 = k64Var3.W;
                    th3Var4 = k64Var3.V;
                    th3Var5 = k64Var3.U;
                    String str19 = (String) k64Var3.T;
                    Context context8 = (Context) k64Var3.S;
                    x64 x64Var13 = (x64) k64Var3.R;
                    o56.d(obj9);
                    context3 = context8;
                    pu4Var = pu4Var2;
                    tk0Var2 = tk0Var3;
                    z5 = true;
                    z = false;
                    str4 = str19;
                    x64Var3 = x64Var13;
                    th3Var6 = 0;
                    String str110 = str4;
                    th3Var7 = th3Var5;
                    context4 = context3;
                    if (em3.a(obj5) != null) {
                        th3Var4.R = z;
                    }
                    cr crVar15 = cr.a;
                    k64Var3.R = x64Var3;
                    k64Var3.S = context4;
                    k64Var3.T = th3Var7;
                    k64Var3.U = th3Var4;
                    k64Var3.V = th3Var6;
                    k64Var3.W = th3Var6;
                    k64Var3.Z = 6;
                    objN = crVar15.N(str110, k64Var3);
                    if (objN == tk0Var2) {
                        return tk0Var2;
                    }
                    th3 th3Var114 = th3Var4;
                    obj6 = objN;
                    th3Var8 = th3Var114;
                    x64 x64Var14 = x64Var3;
                    context5 = context4;
                    x64Var4 = x64Var14;
                    if (obj6 instanceof dm3) {
                        moVar = (mo) obj6;
                        j93 j93Var14 = j93.a;
                        setM0 = j93.m0(context5);
                        it4 = moVar.a().iterator();
                        while (true) {
                            str5 = "wprog:";
                            if (!it4.hasNext()) {
                                z6 = z5;
                                arrayList2 = moVar.a;
                                size2 = arrayList2.size();
                                i4 = z ? 1 : 0;
                                set2 = setM0;
                                while (i4 < size2) {
                                    i4++;
                                    loVar = (lo) arrayList2.get(i4);
                                    if (!set2.contains(loVar.a)) {
                                        g(context5, loVar.a, loVar.b, loVar.c);
                                        moVar = moVar;
                                        str5 = str5;
                                        set2 = set2;
                                        size2 = size2;
                                        th3Var7 = th3Var7;
                                    }
                                    set2 = set2;
                                }
                                th3Var9 = th3Var7;
                                moVar2 = moVar;
                                str6 = str5;
                                if (moVar2.a().isEmpty()) {
                                    arrayList3 = moVar2.a;
                                    if (!arrayList3.isEmpty()) {
                                        size3 = arrayList3.size();
                                        i5 = z ? 1 : 0;
                                        while (true) {
                                            if (i5 < size3) {
                                                obj8 = arrayList3.get(i5);
                                                i5++;
                                                if (k24.u(((lo) obj8).a, str6, z)) {
                                                    f = z6;
                                                    d35 d35Var119 = d35.a;
                                                    d35.f();
                                                    f = z;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    f = z6;
                                    d35 d35Var1110 = d35.a;
                                    d35.f();
                                    f = z;
                                }
                                return Boolean.valueOf(th3Var11.R);
                            }
                            str7 = (String) it4.next();
                            if (!setM0.contains(str7)) {
                                j93 j93Var15 = j93.a;
                                boolean z19 = z5;
                                xv1.f(str7, "key");
                                editorEdit = j93.v(context5).edit();
                                if (k24.u(str7, "wprog:", z)) {
                                    editorEdit.remove("wprog_".concat(c24.S(str7, "wprog:")));
                                } else {
                                    editorEdit.remove(j93.M(str7));
                                }
                                editorEdit.apply();
                                z5 = z19;
                            }
                        }
                    } else {
                        z6 = z5;
                        th3Var9 = th3Var7;
                    }
                    if (em3.a(obj6) != null) {
                        th3Var8.R = z;
                    }
                    e = z;
                    o = th3Var8.R;
                    k64Var3.R = x64Var4;
                    th3Var10 = th3Var9;
                    k64Var3.S = th3Var10;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 7;
                    objB = e86.b(new q3(context5, (qj0) null, 5), k64Var3);
                    if (objB == tk0.R) {
                        obj7 = objB;
                    } else {
                        obj7 = pu4Var;
                    }
                    if (obj7 == tk0Var2) {
                        return tk0Var2;
                    }
                    th3Var11 = th3Var10;
                    if (g) {
                        g = z;
                        th3Var11.R = z6;
                    }
                    boolean z110 = th3Var11.R;
                    vj1Var = r72.a;
                    kiVar = new ki();
                    k64Var3.R = th3Var11;
                    k64Var3.S = null;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 8;
                    if (l46.g(vj1Var, kiVar, k64Var3) == tk0Var2) {
                        return tk0Var2;
                    }
                    return Boolean.valueOf(th3Var11.R);
                case 6:
                    th3Var8 = k64Var3.U;
                    th3 th3Var22 = (th3) k64Var3.T;
                    Context context9 = (Context) k64Var3.S;
                    x64 x64Var15 = (x64) k64Var3.R;
                    o56.d(obj9);
                    pu4Var = pu4Var2;
                    z5 = true;
                    z = false;
                    th3Var7 = th3Var22;
                    obj6 = ((em3) obj9).R;
                    tk0Var2 = tk0Var3;
                    context5 = context9;
                    x64Var4 = x64Var15;
                    if (obj6 instanceof dm3) {
                        moVar = (mo) obj6;
                        j93 j93Var16 = j93.a;
                        setM0 = j93.m0(context5);
                        it4 = moVar.a().iterator();
                        while (true) {
                            str5 = "wprog:";
                            if (!it4.hasNext()) {
                                z6 = z5;
                                arrayList2 = moVar.a;
                                size2 = arrayList2.size();
                                i4 = z ? 1 : 0;
                                set2 = setM0;
                                while (i4 < size2) {
                                    i4++;
                                    loVar = (lo) arrayList2.get(i4);
                                    if (!set2.contains(loVar.a)) {
                                        g(context5, loVar.a, loVar.b, loVar.c);
                                        moVar = moVar;
                                        str5 = str5;
                                        set2 = set2;
                                        size2 = size2;
                                        th3Var7 = th3Var7;
                                    }
                                    set2 = set2;
                                }
                                th3Var9 = th3Var7;
                                moVar2 = moVar;
                                str6 = str5;
                                if (moVar2.a().isEmpty()) {
                                    arrayList3 = moVar2.a;
                                    if (!arrayList3.isEmpty()) {
                                        size3 = arrayList3.size();
                                        i5 = z ? 1 : 0;
                                        while (true) {
                                            if (i5 < size3) {
                                                obj8 = arrayList3.get(i5);
                                                i5++;
                                                if (k24.u(((lo) obj8).a, str6, z)) {
                                                    f = z6;
                                                    d35 d35Var1111 = d35.a;
                                                    d35.f();
                                                    f = z;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    f = z6;
                                    d35 d35Var1112 = d35.a;
                                    d35.f();
                                    f = z;
                                }
                                return Boolean.valueOf(th3Var11.R);
                            }
                            str7 = (String) it4.next();
                            if (!setM0.contains(str7)) {
                                j93 j93Var17 = j93.a;
                                boolean z111 = z5;
                                xv1.f(str7, "key");
                                editorEdit = j93.v(context5).edit();
                                if (k24.u(str7, "wprog:", z)) {
                                    editorEdit.remove("wprog_".concat(c24.S(str7, "wprog:")));
                                } else {
                                    editorEdit.remove(j93.M(str7));
                                }
                                editorEdit.apply();
                                z5 = z111;
                            }
                        }
                    } else {
                        z6 = z5;
                        th3Var9 = th3Var7;
                    }
                    if (em3.a(obj6) != null) {
                        th3Var8.R = z;
                    }
                    e = z;
                    o = th3Var8.R;
                    k64Var3.R = x64Var4;
                    th3Var10 = th3Var9;
                    k64Var3.S = th3Var10;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 7;
                    objB = e86.b(new q3(context5, (qj0) null, 5), k64Var3);
                    if (objB == tk0.R) {
                        obj7 = objB;
                    } else {
                        obj7 = pu4Var;
                    }
                    if (obj7 == tk0Var2) {
                        return tk0Var2;
                    }
                    th3Var11 = th3Var10;
                    if (g) {
                        g = z;
                        th3Var11.R = z6;
                    }
                    boolean z112 = th3Var11.R;
                    vj1Var = r72.a;
                    kiVar = new ki();
                    k64Var3.R = th3Var11;
                    k64Var3.S = null;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 8;
                    if (l46.g(vj1Var, kiVar, k64Var3) == tk0Var2) {
                        return tk0Var2;
                    }
                    return Boolean.valueOf(th3Var11.R);
                case 7:
                    th3Var10 = (th3) k64Var3.S;
                    try {
                        o56.d(obj9);
                        tk0Var2 = tk0Var3;
                        z6 = true;
                        z = false;
                    } catch (Throwable th9) {
                        th = th9;
                        tk0Var2 = tk0Var3;
                        z6 = true;
                        z = false;
                        o56.a(th);
                    }
                    th3Var11 = th3Var10;
                    if (g) {
                        g = z;
                        th3Var11.R = z6;
                    }
                    boolean z113 = th3Var11.R;
                    vj1Var = r72.a;
                    kiVar = new ki();
                    k64Var3.R = th3Var11;
                    k64Var3.S = null;
                    k64Var3.T = null;
                    k64Var3.U = null;
                    k64Var3.Z = 8;
                    if (l46.g(vj1Var, kiVar, k64Var3) == tk0Var2) {
                        return tk0Var2;
                    }
                    return Boolean.valueOf(th3Var11.R);
                case 8:
                    th3Var11 = (th3) k64Var3.R;
                    o56.d(obj9);
                    return Boolean.valueOf(th3Var11.R);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th10) {
            th = th10;
            z = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x017a  */
    /* JADX WARN: Code duplicated, block: B:29:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:37:0x0203  */
    /* JADX WARN: Code duplicated, block: B:40:0x0222  */
    /* JADX WARN: Code duplicated, block: B:46:0x0245  */
    /* JADX WARN: Code duplicated, block: B:49:0x0253  */
    /* JADX WARN: Code duplicated, block: B:51:0x025a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0261  */
    /* JADX WARN: Code duplicated, block: B:57:0x026b  */
    /* JADX WARN: Code duplicated, block: B:61:0x027a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0278 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x027d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:0: B:55:0x0265->B:67:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.Serializable, java.lang.Object] */
    public final Object s(Context context, String str, Set set, Set set2, sj0 sj0Var) {
        p64 p64Var;
        List listA;
        List listA2;
        Set set3;
        Object objT;
        Context context2;
        String str2;
        em3[] em3VarArr;
        Set set4;
        int i2;
        x64 x64Var;
        ?? r3;
        Object objY;
        ?? r2;
        x64 x64Var2;
        Set set5;
        Object obj;
        int i3;
        ?? r4;
        Object objR;
        List list;
        int i4;
        Object obj2;
        ?? r1;
        ?? r5;
        Object objQ;
        ?? r6;
        x64 x64Var3;
        String str3;
        int i5;
        ?? r7;
        int i6;
        Object objX;
        ?? r8;
        ?? r9;
        List listV;
        LinkedHashMap linkedHashMapX;
        Set setM0;
        Object objW;
        Object obj3;
        Set set6;
        Context context3;
        boolean z;
        boolean z2;
        Iterator it;
        boolean z3;
        if (sj0Var instanceof p64) {
            p64Var = (p64) sj0Var;
            int i7 = p64Var.d0;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                p64Var.d0 = i7 - Integer.MIN_VALUE;
            } else {
                p64Var = new p64(this, sj0Var);
            }
        } else {
            p64Var = new p64(this, sj0Var);
        }
        Object obj4 = p64Var.b0;
        tk0 tk0Var = tk0.R;
        switch (p64Var.d0) {
            case 0:
                o56.d(obj4);
                oo2 oo2Var = oo2.a;
                listA = oo2.a(context);
                f91 f91Var = f91.a;
                listA2 = f91.a(context);
                em3[] em3VarArr2 = new em3[5];
                p64Var.R = this;
                p64Var.S = context;
                p64Var.T = str;
                p64Var.U = set;
                set3 = set2;
                p64Var.V = set3;
                p64Var.W = listA;
                p64Var.X = (Serializable) listA2;
                p64Var.Y = em3VarArr2;
                p64Var.Z = em3VarArr2;
                p64Var.a0 = 0;
                p64Var.d0 = 1;
                objT = t(context, str, p64Var);
                if (objT != tk0Var) {
                    context2 = context;
                    str2 = str;
                    em3VarArr = em3VarArr2;
                    set4 = set;
                    i2 = 0;
                    x64Var = this;
                    r3 = em3VarArr2;
                    em3VarArr[i2] = new em3(objT);
                    cr crVar = cr.a;
                    List listE = q42.e(listA, set4);
                    p64Var.R = x64Var;
                    p64Var.S = context2;
                    p64Var.T = str2;
                    p64Var.U = set3;
                    p64Var.V = listA2;
                    p64Var.W = r3;
                    p64Var.X = r3;
                    p64Var.Y = null;
                    p64Var.Z = null;
                    p64Var.a0 = 1;
                    p64Var.d0 = 2;
                    objY = crVar.Y(str2, listA, listE, p64Var);
                    if (objY != tk0Var) {
                        r2 = r3;
                        x64Var2 = x64Var;
                        set5 = set3;
                        obj = objY;
                        i3 = 1;
                        r4 = r3;
                        r2[i3] = new em3(obj);
                        cr crVar2 = cr.a;
                        d35 d35Var = d35.a;
                        List listB = d35.b(context2);
                        p64Var.R = x64Var2;
                        p64Var.S = context2;
                        p64Var.T = str2;
                        p64Var.U = set5;
                        p64Var.V = listA2;
                        p64Var.W = r4;
                        p64Var.X = r4;
                        p64Var.a0 = 2;
                        p64Var.d0 = 3;
                        objR = crVar2.R(str2, listB, p64Var);
                        if (objR != tk0Var) {
                            ?? r10 = r4;
                            list = listA2;
                            i4 = 2;
                            obj2 = objR;
                            r1 = r10;
                            r5 = r10;
                            r1[i4] = new em3(obj2);
                            cr crVar3 = cr.a;
                            List listE2 = q42.e(list, set5);
                            p64Var.R = x64Var2;
                            p64Var.S = context2;
                            p64Var.T = str2;
                            p64Var.U = r5;
                            p64Var.V = r5;
                            p64Var.W = null;
                            p64Var.X = null;
                            p64Var.a0 = 3;
                            p64Var.d0 = 4;
                            objQ = crVar3.Q(str2, list, listE2, p64Var);
                            if (objQ != tk0Var) {
                                r6 = r5;
                                x64Var3 = x64Var2;
                                str3 = str2;
                                i5 = 3;
                                r7 = r5;
                                r6[i5] = new em3(objQ);
                                cr crVar4 = cr.a;
                                x64Var3.getClass();
                                tw1 tw1VarH = h(context2);
                                p64Var.R = x64Var3;
                                p64Var.S = context2;
                                p64Var.T = str3;
                                p64Var.U = r7;
                                p64Var.V = r7;
                                i6 = 4;
                                p64Var.a0 = 4;
                                p64Var.d0 = 5;
                                objX = crVar4.X(str3, tw1VarH, p64Var);
                                if (objX != tk0Var) {
                                    r8 = r7;
                                    r9 = r7;
                                    r8[i6] = new em3(objX);
                                    listV = jc0.v(r9);
                                    x64Var3.getClass();
                                    linkedHashMapX = x(context2);
                                    j93 j93Var = j93.a;
                                    setM0 = j93.m0(context2);
                                    if (linkedHashMapX.isEmpty() || !setM0.isEmpty()) {
                                        cr crVar5 = cr.a;
                                        p64Var.R = context2;
                                        p64Var.S = listV;
                                        p64Var.T = setM0;
                                        p64Var.U = null;
                                        p64Var.V = null;
                                        p64Var.d0 = 6;
                                        objW = cr.W(str3, linkedHashMapX, setM0, p64Var, 8);
                                        if (objW != tk0Var) {
                                            obj3 = objW;
                                            set6 = setM0;
                                            context3 = context2;
                                            z2 = true;
                                            z = !(obj3 instanceof dm3);
                                            setM0 = set6;
                                            context2 = context3;
                                        }
                                    } else {
                                        z = true;
                                        z2 = true;
                                    }
                                    if (z) {
                                        j93 j93Var2 = j93.a;
                                        j93.o(context2, setM0);
                                    }
                                    if (listV != null || !listV.isEmpty()) {
                                        it = listV.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                z3 = z ? z2 : false;
                                            } else if (((em3) it.next()).R instanceof dm3) {
                                            }
                                        }
                                    } else if (z) {
                                    }
                                    return Boolean.valueOf(z3);
                                }
                            }
                        }
                    }
                }
                return tk0Var;
            case 1:
                i2 = p64Var.a0;
                em3[] em3VarArr3 = p64Var.Z;
                em3[] em3VarArr4 = p64Var.Y;
                listA2 = (List) p64Var.X;
                listA = (List) p64Var.W;
                set3 = (Set) p64Var.V;
                set4 = (Set) p64Var.U;
                str2 = (String) p64Var.T;
                context2 = (Context) p64Var.S;
                x64 x64Var4 = (x64) p64Var.R;
                o56.d(obj4);
                objT = ((em3) obj4).R;
                r3 = em3VarArr4;
                x64Var = x64Var4;
                em3VarArr = em3VarArr3;
                em3VarArr[i2] = new em3(objT);
                cr crVar6 = cr.a;
                List listE3 = q42.e(listA, set4);
                p64Var.R = x64Var;
                p64Var.S = context2;
                p64Var.T = str2;
                p64Var.U = set3;
                p64Var.V = listA2;
                p64Var.W = r3;
                p64Var.X = r3;
                p64Var.Y = null;
                p64Var.Z = null;
                p64Var.a0 = 1;
                p64Var.d0 = 2;
                objY = crVar6.Y(str2, listA, listE3, p64Var);
                if (objY != tk0Var) {
                    r2 = r3;
                    x64Var2 = x64Var;
                    set5 = set3;
                    obj = objY;
                    i3 = 1;
                    r4 = r3;
                    r2[i3] = new em3(obj);
                    cr crVar7 = cr.a;
                    d35 d35Var2 = d35.a;
                    List listB2 = d35.b(context2);
                    p64Var.R = x64Var2;
                    p64Var.S = context2;
                    p64Var.T = str2;
                    p64Var.U = set5;
                    p64Var.V = listA2;
                    p64Var.W = r4;
                    p64Var.X = r4;
                    p64Var.a0 = 2;
                    p64Var.d0 = 3;
                    objR = crVar7.R(str2, listB2, p64Var);
                    if (objR != tk0Var) {
                        ?? r11 = r4;
                        list = listA2;
                        i4 = 2;
                        obj2 = objR;
                        r1 = r11;
                        r5 = r11;
                        r1[i4] = new em3(obj2);
                        cr crVar8 = cr.a;
                        List listE4 = q42.e(list, set5);
                        p64Var.R = x64Var2;
                        p64Var.S = context2;
                        p64Var.T = str2;
                        p64Var.U = r5;
                        p64Var.V = r5;
                        p64Var.W = null;
                        p64Var.X = null;
                        p64Var.a0 = 3;
                        p64Var.d0 = 4;
                        objQ = crVar8.Q(str2, list, listE4, p64Var);
                        if (objQ != tk0Var) {
                            r6 = r5;
                            x64Var3 = x64Var2;
                            str3 = str2;
                            i5 = 3;
                            r7 = r5;
                            r6[i5] = new em3(objQ);
                            cr crVar9 = cr.a;
                            x64Var3.getClass();
                            tw1 tw1VarH2 = h(context2);
                            p64Var.R = x64Var3;
                            p64Var.S = context2;
                            p64Var.T = str3;
                            p64Var.U = r7;
                            p64Var.V = r7;
                            i6 = 4;
                            p64Var.a0 = 4;
                            p64Var.d0 = 5;
                            objX = crVar9.X(str3, tw1VarH2, p64Var);
                            if (objX != tk0Var) {
                                r8 = r7;
                                r9 = r7;
                                r8[i6] = new em3(objX);
                                listV = jc0.v(r9);
                                x64Var3.getClass();
                                linkedHashMapX = x(context2);
                                j93 j93Var3 = j93.a;
                                setM0 = j93.m0(context2);
                                if (linkedHashMapX.isEmpty()) {
                                }
                                cr crVar10 = cr.a;
                                p64Var.R = context2;
                                p64Var.S = listV;
                                p64Var.T = setM0;
                                p64Var.U = null;
                                p64Var.V = null;
                                p64Var.d0 = 6;
                                objW = cr.W(str3, linkedHashMapX, setM0, p64Var, 8);
                                if (objW != tk0Var) {
                                    obj3 = objW;
                                    set6 = setM0;
                                    context3 = context2;
                                    z2 = true;
                                    z = !(obj3 instanceof dm3);
                                    setM0 = set6;
                                    context2 = context3;
                                    if (z) {
                                        j93 j93Var4 = j93.a;
                                        j93.o(context2, setM0);
                                    }
                                    if (listV != null) {
                                        it = listV.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                if (z) {
                                                }
                                                return Boolean.valueOf(z3);
                                            }
                                            if (((em3) it.next()).R instanceof dm3) {
                                            }
                                        }
                                    } else {
                                        it = listV.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                if (z) {
                                                }
                                                return Boolean.valueOf(z3);
                                            }
                                            if (((em3) it.next()).R instanceof dm3) {
                                            }
                                        }
                                    }
                                    return Boolean.valueOf(z3);
                                }
                            }
                        }
                    }
                    break;
                }
                return tk0Var;
            case 2:
                i3 = p64Var.a0;
                em3[] em3VarArr5 = (em3[]) p64Var.X;
                em3[] em3VarArr6 = (em3[]) p64Var.W;
                listA2 = (List) p64Var.V;
                Set set7 = (Set) p64Var.U;
                String str4 = (String) p64Var.T;
                Context context4 = (Context) p64Var.S;
                x64 x64Var5 = (x64) p64Var.R;
                o56.d(obj4);
                obj = ((em3) obj4).R;
                r4 = em3VarArr6;
                context2 = context4;
                str2 = str4;
                set5 = set7;
                x64Var2 = x64Var5;
                r2 = em3VarArr5;
                r2[i3] = new em3(obj);
                cr crVar11 = cr.a;
                d35 d35Var3 = d35.a;
                List listB3 = d35.b(context2);
                p64Var.R = x64Var2;
                p64Var.S = context2;
                p64Var.T = str2;
                p64Var.U = set5;
                p64Var.V = listA2;
                p64Var.W = r4;
                p64Var.X = r4;
                p64Var.a0 = 2;
                p64Var.d0 = 3;
                objR = crVar11.R(str2, listB3, p64Var);
                if (objR != tk0Var) {
                    ?? r12 = r4;
                    list = listA2;
                    i4 = 2;
                    obj2 = objR;
                    r1 = r12;
                    r5 = r12;
                    r1[i4] = new em3(obj2);
                    cr crVar12 = cr.a;
                    List listE5 = q42.e(list, set5);
                    p64Var.R = x64Var2;
                    p64Var.S = context2;
                    p64Var.T = str2;
                    p64Var.U = r5;
                    p64Var.V = r5;
                    p64Var.W = null;
                    p64Var.X = null;
                    p64Var.a0 = 3;
                    p64Var.d0 = 4;
                    objQ = crVar12.Q(str2, list, listE5, p64Var);
                    if (objQ != tk0Var) {
                        r6 = r5;
                        x64Var3 = x64Var2;
                        str3 = str2;
                        i5 = 3;
                        r7 = r5;
                        r6[i5] = new em3(objQ);
                        cr crVar13 = cr.a;
                        x64Var3.getClass();
                        tw1 tw1VarH3 = h(context2);
                        p64Var.R = x64Var3;
                        p64Var.S = context2;
                        p64Var.T = str3;
                        p64Var.U = r7;
                        p64Var.V = r7;
                        i6 = 4;
                        p64Var.a0 = 4;
                        p64Var.d0 = 5;
                        objX = crVar13.X(str3, tw1VarH3, p64Var);
                        if (objX != tk0Var) {
                            r8 = r7;
                            r9 = r7;
                            r8[i6] = new em3(objX);
                            listV = jc0.v(r9);
                            x64Var3.getClass();
                            linkedHashMapX = x(context2);
                            j93 j93Var5 = j93.a;
                            setM0 = j93.m0(context2);
                            if (linkedHashMapX.isEmpty()) {
                            }
                            cr crVar14 = cr.a;
                            p64Var.R = context2;
                            p64Var.S = listV;
                            p64Var.T = setM0;
                            p64Var.U = null;
                            p64Var.V = null;
                            p64Var.d0 = 6;
                            objW = cr.W(str3, linkedHashMapX, setM0, p64Var, 8);
                            if (objW != tk0Var) {
                                obj3 = objW;
                                set6 = setM0;
                                context3 = context2;
                                z2 = true;
                                z = !(obj3 instanceof dm3);
                                setM0 = set6;
                                context2 = context3;
                                if (z) {
                                    j93 j93Var6 = j93.a;
                                    j93.o(context2, setM0);
                                }
                                if (listV != null) {
                                    it = listV.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            if (z) {
                                            }
                                            return Boolean.valueOf(z3);
                                        }
                                        if (((em3) it.next()).R instanceof dm3) {
                                        }
                                    }
                                } else {
                                    it = listV.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            if (z) {
                                            }
                                            return Boolean.valueOf(z3);
                                        }
                                        if (((em3) it.next()).R instanceof dm3) {
                                        }
                                    }
                                }
                                return Boolean.valueOf(z3);
                            }
                        }
                    }
                    break;
                }
                return tk0Var;
            case 3:
                i4 = p64Var.a0;
                em3[] em3VarArr7 = (em3[]) p64Var.X;
                em3[] em3VarArr8 = (em3[]) p64Var.W;
                list = (List) p64Var.V;
                set5 = (Set) p64Var.U;
                str2 = (String) p64Var.T;
                Context context5 = (Context) p64Var.S;
                x64Var2 = (x64) p64Var.R;
                o56.d(obj4);
                obj2 = ((em3) obj4).R;
                context2 = context5;
                r1 = em3VarArr7;
                r5 = em3VarArr8;
                r1[i4] = new em3(obj2);
                cr crVar15 = cr.a;
                List listE6 = q42.e(list, set5);
                p64Var.R = x64Var2;
                p64Var.S = context2;
                p64Var.T = str2;
                p64Var.U = r5;
                p64Var.V = r5;
                p64Var.W = null;
                p64Var.X = null;
                p64Var.a0 = 3;
                p64Var.d0 = 4;
                objQ = crVar15.Q(str2, list, listE6, p64Var);
                if (objQ != tk0Var) {
                    r6 = r5;
                    x64Var3 = x64Var2;
                    str3 = str2;
                    i5 = 3;
                    r7 = r5;
                    r6[i5] = new em3(objQ);
                    cr crVar16 = cr.a;
                    x64Var3.getClass();
                    tw1 tw1VarH4 = h(context2);
                    p64Var.R = x64Var3;
                    p64Var.S = context2;
                    p64Var.T = str3;
                    p64Var.U = r7;
                    p64Var.V = r7;
                    i6 = 4;
                    p64Var.a0 = 4;
                    p64Var.d0 = 5;
                    objX = crVar16.X(str3, tw1VarH4, p64Var);
                    if (objX != tk0Var) {
                        r8 = r7;
                        r9 = r7;
                        r8[i6] = new em3(objX);
                        listV = jc0.v(r9);
                        x64Var3.getClass();
                        linkedHashMapX = x(context2);
                        j93 j93Var7 = j93.a;
                        setM0 = j93.m0(context2);
                        if (linkedHashMapX.isEmpty()) {
                        }
                        cr crVar17 = cr.a;
                        p64Var.R = context2;
                        p64Var.S = listV;
                        p64Var.T = setM0;
                        p64Var.U = null;
                        p64Var.V = null;
                        p64Var.d0 = 6;
                        objW = cr.W(str3, linkedHashMapX, setM0, p64Var, 8);
                        if (objW != tk0Var) {
                            obj3 = objW;
                            set6 = setM0;
                            context3 = context2;
                            z2 = true;
                            z = !(obj3 instanceof dm3);
                            setM0 = set6;
                            context2 = context3;
                            if (z) {
                                j93 j93Var8 = j93.a;
                                j93.o(context2, setM0);
                            }
                            if (listV != null) {
                                it = listV.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        if (z) {
                                        }
                                        return Boolean.valueOf(z3);
                                    }
                                    if (((em3) it.next()).R instanceof dm3) {
                                    }
                                }
                            } else {
                                it = listV.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        if (z) {
                                        }
                                        return Boolean.valueOf(z3);
                                    }
                                    if (((em3) it.next()).R instanceof dm3) {
                                    }
                                }
                            }
                            return Boolean.valueOf(z3);
                        }
                    }
                    break;
                }
                return tk0Var;
            case 4:
                i5 = p64Var.a0;
                em3[] em3VarArr9 = (em3[]) p64Var.V;
                em3[] em3VarArr10 = (em3[]) p64Var.U;
                str3 = (String) p64Var.T;
                Context context6 = (Context) p64Var.S;
                x64 x64Var6 = (x64) p64Var.R;
                o56.d(obj4);
                objQ = ((em3) obj4).R;
                context2 = context6;
                x64Var3 = x64Var6;
                r6 = em3VarArr9;
                r7 = em3VarArr10;
                r6[i5] = new em3(objQ);
                cr crVar18 = cr.a;
                x64Var3.getClass();
                tw1 tw1VarH5 = h(context2);
                p64Var.R = x64Var3;
                p64Var.S = context2;
                p64Var.T = str3;
                p64Var.U = r7;
                p64Var.V = r7;
                i6 = 4;
                p64Var.a0 = 4;
                p64Var.d0 = 5;
                objX = crVar18.X(str3, tw1VarH5, p64Var);
                if (objX != tk0Var) {
                    r8 = r7;
                    r9 = r7;
                    r8[i6] = new em3(objX);
                    listV = jc0.v(r9);
                    x64Var3.getClass();
                    linkedHashMapX = x(context2);
                    j93 j93Var9 = j93.a;
                    setM0 = j93.m0(context2);
                    if (linkedHashMapX.isEmpty()) {
                    }
                    cr crVar19 = cr.a;
                    p64Var.R = context2;
                    p64Var.S = listV;
                    p64Var.T = setM0;
                    p64Var.U = null;
                    p64Var.V = null;
                    p64Var.d0 = 6;
                    objW = cr.W(str3, linkedHashMapX, setM0, p64Var, 8);
                    if (objW != tk0Var) {
                        obj3 = objW;
                        set6 = setM0;
                        context3 = context2;
                        z2 = true;
                        z = !(obj3 instanceof dm3);
                        setM0 = set6;
                        context2 = context3;
                        if (z) {
                            j93 j93Var10 = j93.a;
                            j93.o(context2, setM0);
                        }
                        if (listV != null) {
                            it = listV.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    if (z) {
                                    }
                                    return Boolean.valueOf(z3);
                                }
                                if (((em3) it.next()).R instanceof dm3) {
                                }
                            }
                        } else {
                            it = listV.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    if (z) {
                                    }
                                    return Boolean.valueOf(z3);
                                }
                                if (((em3) it.next()).R instanceof dm3) {
                                }
                            }
                        }
                        return Boolean.valueOf(z3);
                    }
                    break;
                }
                return tk0Var;
            case 5:
                i6 = p64Var.a0;
                em3[] em3VarArr11 = (em3[]) p64Var.V;
                em3[] em3VarArr12 = (em3[]) p64Var.U;
                str3 = (String) p64Var.T;
                Context context7 = (Context) p64Var.S;
                x64Var3 = (x64) p64Var.R;
                o56.d(obj4);
                objX = ((em3) obj4).R;
                context2 = context7;
                r8 = em3VarArr11;
                r9 = em3VarArr12;
                r8[i6] = new em3(objX);
                listV = jc0.v(r9);
                x64Var3.getClass();
                linkedHashMapX = x(context2);
                j93 j93Var11 = j93.a;
                setM0 = j93.m0(context2);
                if (linkedHashMapX.isEmpty()) {
                    break;
                }
                cr crVar110 = cr.a;
                p64Var.R = context2;
                p64Var.S = listV;
                p64Var.T = setM0;
                p64Var.U = null;
                p64Var.V = null;
                p64Var.d0 = 6;
                objW = cr.W(str3, linkedHashMapX, setM0, p64Var, 8);
                if (objW != tk0Var) {
                    obj3 = objW;
                    set6 = setM0;
                    context3 = context2;
                    z2 = true;
                    z = !(obj3 instanceof dm3);
                    setM0 = set6;
                    context2 = context3;
                    if (z) {
                        j93 j93Var12 = j93.a;
                        j93.o(context2, setM0);
                    }
                    if (listV != null) {
                        it = listV.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                if (z) {
                                }
                                return Boolean.valueOf(z3);
                            }
                            if (((em3) it.next()).R instanceof dm3) {
                            }
                        }
                    } else {
                        it = listV.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                if (z) {
                                }
                                return Boolean.valueOf(z3);
                            }
                            if (((em3) it.next()).R instanceof dm3) {
                            }
                        }
                    }
                    return Boolean.valueOf(z3);
                }
                return tk0Var;
            case 6:
                set6 = (Set) p64Var.T;
                listV = (List) p64Var.S;
                context3 = (Context) p64Var.R;
                o56.d(obj4);
                obj3 = ((em3) obj4).R;
                z2 = true;
                z = !(obj3 instanceof dm3);
                setM0 = set6;
                context2 = context3;
                if (z) {
                    j93 j93Var13 = j93.a;
                    j93.o(context2, setM0);
                }
                if (listV != null) {
                    it = listV.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            if (z) {
                            }
                            return Boolean.valueOf(z3);
                        }
                        if (((em3) it.next()).R instanceof dm3) {
                        }
                    }
                } else {
                    it = listV.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            if (z) {
                            }
                            return Boolean.valueOf(z3);
                        }
                        if (((em3) it.next()).R instanceof dm3) {
                        }
                    }
                }
                return Boolean.valueOf(z3);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(Context context, String str, sj0 sj0Var) {
        r64 r64Var;
        Set<String> stringSet;
        Object objT;
        if (sj0Var instanceof r64) {
            r64Var = (r64) sj0Var;
            int i2 = r64Var.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r64Var.V = i2 - Integer.MIN_VALUE;
            } else {
                r64Var = new r64(this, sj0Var);
            }
        } else {
            r64Var = new r64(this, sj0Var);
        }
        Object obj = r64Var.T;
        tk0 tk0Var = tk0.R;
        int i3 = r64Var.V;
        Set<String> set = n21.R;
        if (i3 == 0) {
            o56.d(obj);
            j93 j93Var = j93.a;
            xv1.f(context, "ctx");
            stringSet = j93.v(context).getStringSet("sync_removed_history", set);
            if (stringSet == null) {
                stringSet = set;
            }
            if (!stringSet.isEmpty()) {
                cr crVar = cr.a;
                r64Var.R = context;
                r64Var.S = stringSet;
                r64Var.V = 1;
                objT = crVar.T(str, stringSet, r64Var);
                if (objT == tk0Var) {
                    return tk0Var;
                }
            }
            return pu4.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Set<String> set2 = r64Var.S;
        Context context2 = r64Var.R;
        o56.d(obj);
        Object obj2 = ((em3) obj).R;
        stringSet = set2;
        context = context2;
        objT = obj2;
        Map mapG = null;
        if (objT instanceof dm3) {
            Throwable thA = em3.a(objT);
            pn pnVar = thA instanceof pn ? (pn) thA : null;
            Integer num = pnVar != null ? new Integer(pnVar.R) : null;
            if ((num == null || num.intValue() != 404) && (num == null || num.intValue() != 501)) {
                return objT;
            }
            return pu4.a;
        }
        j93 j93Var2 = j93.a;
        xv1.f(context, "ctx");
        xv1.f(stringSet, "applied");
        SharedPreferences sharedPreferencesV = j93.v(context);
        Set<String> stringSet2 = sharedPreferencesV.getStringSet("sync_removed_history", set);
        if (stringSet2 != null) {
            set = stringSet2;
        }
        sharedPreferencesV.edit().putStringSet("sync_removed_history", cu3.e(set, stringSet)).apply();
        Map map = l;
        if (map != null) {
            LinkedHashMap linkedHashMapN = q82.n(map);
            Set setKeySet = linkedHashMapN.keySet();
            xv1.f(setKeySet, "<this>");
            setKeySet.removeAll(oc0.G(stringSet));
            mapG = q82.g(linkedHashMapN);
        }
        l = mapG;
        return objT;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(String str, Object obj, df1 df1Var, sj0 sj0Var) {
        s64 s64Var;
        String str2;
        int i2;
        if (sj0Var instanceof s64) {
            s64Var = (s64) sj0Var;
            int i3 = s64Var.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                s64Var.V = i3 - Integer.MIN_VALUE;
            } else {
                s64Var = new s64(this, sj0Var);
            }
        } else {
            s64Var = new s64(this, sj0Var);
        }
        Object objInvoke = s64Var.T;
        Object obj2 = tk0.R;
        int i4 = s64Var.V;
        HashMap map = n;
        if (i4 == 0) {
            o56.d(objInvoke);
            int iHashCode = obj.hashCode();
            Integer num = (Integer) map.get(str);
            if (num != null && num.intValue() == iHashCode) {
                return Boolean.TRUE;
            }
            s64Var.R = str;
            s64Var.S = iHashCode;
            s64Var.V = 1;
            objInvoke = df1Var.invoke(s64Var);
            if (objInvoke == obj2) {
                return obj2;
            }
            str2 = str;
            i2 = iHashCode;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = s64Var.S;
            str2 = s64Var.R;
            o56.d(objInvoke);
        }
        boolean z = ((em3) objInvoke).R instanceof dm3;
        boolean z2 = !z;
        if (!z) {
            map.put(str2, new Integer(i2));
        }
        return Boolean.valueOf(z2);
    }
}
