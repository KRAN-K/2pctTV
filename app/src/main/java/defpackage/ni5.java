package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ni5 {
    public static final hl0 a = new hl0(3);
    public static az5 b;

    public static void a(Context context) {
        oo2 oo2Var = oo2.a;
        j21 j21Var = j21.R;
        oo2.h(context, j21Var);
        f91 f91Var = f91.a;
        f91.e(context, j21Var);
        d35 d35Var = d35.a;
        int i = 0;
        d35.d(context, false);
        j93 j93Var = j93.a;
        j93.v(context).edit().remove("sync_removed_history").apply();
        j93.k(context, false);
        SharedPreferences sharedPreferencesV = j93.v(context);
        SharedPreferences.Editor editorEdit = sharedPreferencesV.edit();
        Set<String> setKeySet = sharedPreferencesV.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            xv1.c(str);
            if (k24.u(str, "last_se_", false)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            editorEdit.remove((String) obj2);
        }
        editorEdit.apply();
        CopyOnWriteArraySet copyOnWriteArraySet = q42.a;
        context.getSharedPreferences("clipbox_list_sync", 0).edit().clear().apply();
        CopyOnWriteArrayList copyOnWriteArrayList = cw4.a;
        j93 j93Var2 = j93.a;
        j93.v(context).edit().remove("user_lists").apply();
        Iterator it = cw4.a.iterator();
        while (it.hasNext()) {
            try {
                ((bf1) it.next()).invoke();
            } catch (Throwable th) {
                o56.a(th);
            }
        }
        SharedPreferences sharedPreferencesV2 = j93.v(context);
        SharedPreferences.Editor editorEdit2 = sharedPreferencesV2.edit();
        Set<String> setKeySet2 = sharedPreferencesV2.getAll().keySet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : setKeySet2) {
            String str2 = (String) obj3;
            xv1.c(str2);
            if (k24.u(str2, "ep_watched_", false)) {
                arrayList2.add(obj3);
            }
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            editorEdit2.remove((String) obj4);
        }
        editorEdit2.apply();
        j93 j93Var3 = j93.a;
        j93.v(context).edit().putLong("last_lib_version", 0L).apply();
        x64.d.clear();
        j93.v(context).edit().remove("sync_dirty_keys").remove("sync_positions_pending").apply();
    }

    public static final int b(es3 es3Var, qx1 qx1Var, String str) {
        xv1.f(es3Var, "<this>");
        xv1.f(qx1Var, "json");
        xv1.f(str, "name");
        c(es3Var, qx1Var);
        int iD = es3Var.d(str);
        if (iD != -3 || !qx1Var.a.f) {
            return iD;
        }
        xv1.f(qx1Var, "<this>");
        xv1.f(es3Var, "descriptor");
        wt0 wt0Var = qx1Var.c;
        s sVar = new s(es3Var, qx1Var, 12);
        wt0Var.getClass();
        wt0Var.getClass();
        xv1.f(es3Var, "descriptor");
        Map map = (Map) wt0Var.R.get(es3Var);
        Object obj = map != null ? map.get(a) : null;
        Object objInvoke = obj != null ? obj : null;
        if (objInvoke == null) {
            objInvoke = sVar.invoke();
            ConcurrentHashMap concurrentHashMap = wt0Var.R;
            Object concurrentHashMap2 = concurrentHashMap.get(es3Var);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(es3Var, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(a, objInvoke);
        }
        Integer num = (Integer) ((Map) objInvoke).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final void c(es3 es3Var, qx1 qx1Var) {
        xv1.f(es3Var, "<this>");
        xv1.f(qx1Var, "json");
        xv1.a(es3Var.getKind(), r24.b);
    }

    public static void d(sm5 sm5Var) throws GeneralSecurityException {
        Method methodC;
        if (b != null) {
            return;
        }
        String str = (String) pr5.d.c.a(at5.o);
        if (str == null || str.length() == 0) {
            str = (sm5Var == null || (methodC = sm5Var.c("hwvIMOeohSBrCWT4pVkQok22g/l0cZbbqOTmNbjObWwcwhLlaFMNibQmd2cIB1Vb", "24f7+wNdQe8HQwz0gPH2QIzxUp8iQNA20yBU7Dg74Sc=")) == null) ? null : (String) methodC.invoke(null, null);
            if (str == null) {
                return;
            }
        }
        try {
            t65 t65VarE = uj5.e(gi5.e(str, true));
            for (ji6 ji6Var : m46.a.n()) {
                if (ji6Var.o().isEmpty()) {
                    throw new GeneralSecurityException("Missing type_url.");
                }
                if (ji6Var.n().isEmpty()) {
                    throw new GeneralSecurityException("Missing primitive_name.");
                }
                if (ji6Var.m().isEmpty()) {
                    throw new GeneralSecurityException("Missing catalogue_name.");
                }
                if (!ji6Var.m().equals("TinkAead") && !ji6Var.m().equals("TinkMac") && !ji6Var.m().equals("TinkHybridDecrypt") && !ji6Var.m().equals("TinkHybridEncrypt") && !ji6Var.m().equals("TinkPublicKeySign") && !ji6Var.m().equals("TinkPublicKeyVerify") && !ji6Var.m().equals("TinkStreamingAead") && !ji6Var.m().equals("TinkDeterministicAead")) {
                    e16.a(ji6Var.m());
                    throw null;
                }
            }
            e16.f(new z46());
            b = (az5) t65VarE.B();
        } catch (IllegalArgumentException | GeneralSecurityException unused) {
        }
    }
}
