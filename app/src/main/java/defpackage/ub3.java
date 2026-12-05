package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ub3 {
    public static final List a = jc0.v("clipbox_mylist", "clipbox_favourites", "clipbox_history", "clipbox_search_history", "clipbox_list_sync");

    public static void a(Context context, int i) {
        xv1.f(context, "ctx");
        context.getSharedPreferences("clipbox_profile_" + i, 0).edit().clear().commit();
    }

    public static tw1 b(Map map) {
        tw1 tw1Var;
        tw1 tw1Var2 = new tw1();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Boolean) {
                tw1Var = new tw1();
                tw1Var.y("b", "t");
                tw1Var.z("v", ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                tw1Var = new tw1();
                tw1Var.y("i", "t");
                tw1Var.y(Integer.valueOf(((Number) value).intValue()), "v");
            } else if (value instanceof Long) {
                tw1Var = new tw1();
                tw1Var.y("l", "t");
                tw1Var.y(Long.valueOf(((Number) value).longValue()), "v");
            } else if (value instanceof Float) {
                tw1Var = new tw1();
                tw1Var.y("f", "t");
                tw1Var.y(Double.valueOf(((Number) value).floatValue()), "v");
            } else if (value instanceof String) {
                tw1Var = new tw1();
                tw1Var.y("s", "t");
                tw1Var.y(value, "v");
            } else if (value instanceof Set) {
                tw1Var = new tw1();
                tw1Var.y("S", "t");
                ArrayList arrayList = new ArrayList();
                for (Object obj : (Iterable) value) {
                    if (obj instanceof String) {
                        arrayList.add(obj);
                    }
                }
                tw1Var.y(new rw1((Collection) arrayList), "v");
            } else {
                tw1Var = null;
            }
            if (tw1Var != null) {
                tw1Var2.y(tw1Var, str);
            }
        }
        return tw1Var2;
    }

    public static boolean c(String str) {
        x64 x64Var = x64.a;
        return x64.n(str) || k24.u(str, "resume_", false) || k24.u(str, "rsync_", false) || str.equals("sync_removed_resume_keys") || str.equals("sync_removed_history") || str.equals("last_lib_version");
    }

    public static void d(SharedPreferences.Editor editor, tw1 tw1Var) {
        String strW;
        Iterator itN = tw1Var.n();
        while (itN.hasNext()) {
            String str = (String) itN.next();
            tw1 tw1VarT = tw1Var.t(str);
            if (tw1VarT != null && (strW = tw1VarT.w("t", "")) != null) {
                int iHashCode = strW.hashCode();
                if (iHashCode != 83) {
                    if (iHashCode != 98) {
                        if (iHashCode != 102) {
                            if (iHashCode != 105) {
                                if (iHashCode != 108) {
                                    if (iHashCode == 115 && strW.equals("s")) {
                                        editor.putString(str, tw1VarT.w("v", ""));
                                    }
                                } else if (strW.equals("l")) {
                                    editor.putLong(str, tw1VarT.u(0L, "v"));
                                }
                            } else if (strW.equals("i")) {
                                editor.putInt(str, tw1VarT.r(0, "v"));
                            }
                        } else if (strW.equals("f")) {
                            editor.putFloat(str, (float) tw1VarT.q("v", Double.NaN));
                        }
                    } else if (strW.equals("b")) {
                        editor.putBoolean(str, tw1VarT.p("v", false));
                    }
                } else if (strW.equals("S")) {
                    rw1 rw1VarS = tw1VarT.s("v");
                    if (rw1VarS == null) {
                        rw1VarS = new rw1();
                    }
                    mv1 mv1VarH = q46.h(0, rw1VarS.R.size());
                    ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
                    Iterator it = mv1VarH.iterator();
                    while (true) {
                        lv1 lv1Var = (lv1) it;
                        if (!lv1Var.T) {
                            break;
                        } else {
                            arrayList.add(rw1VarS.k(lv1Var.nextInt(), ""));
                        }
                    }
                    editor.putStringSet(str, ic0.u0(arrayList));
                }
            }
        }
    }

    public static void e(Context context, int i, Map map) {
        Object objA;
        tw1 tw1Var;
        xv1.f(map, "seed");
        int i2 = 0;
        String string = context.getSharedPreferences("clipbox_profile_" + i, 0).getString("v", null);
        if (string != null) {
            try {
                objA = new tw1(string);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            tw1Var = (tw1) objA;
        } else {
            tw1Var = null;
        }
        for (String str : a) {
            SharedPreferences.Editor editorClear = context.getSharedPreferences(str, 0).edit().clear();
            if (tw1Var != null) {
                tw1 tw1VarT = tw1Var.t("f:" + str);
                if (tw1VarT != null) {
                    xv1.c(editorClear);
                    d(editorClear, tw1VarT);
                }
            }
            editorClear.commit();
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("clipbox_prefs", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Set<String> setKeySet = sharedPreferences.getAll().keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str2 = (String) obj;
            xv1.c(str2);
            if (c(str2)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            editorEdit.remove((String) obj2);
        }
        tw1 tw1VarT2 = tw1Var != null ? tw1Var.t("p") : null;
        if (tw1VarT2 != null) {
            xv1.c(editorEdit);
            d(editorEdit, tw1VarT2);
        } else {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                Object value = entry.getValue();
                xv1.c(editorEdit);
                if (value instanceof Boolean) {
                    editorEdit.putBoolean(str3, ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    editorEdit.putInt(str3, ((Number) value).intValue());
                } else if (value instanceof Long) {
                    editorEdit.putLong(str3, ((Number) value).longValue());
                } else if (value instanceof Float) {
                    editorEdit.putFloat(str3, ((Number) value).floatValue());
                } else if (value instanceof String) {
                    editorEdit.putString(str3, (String) value);
                }
            }
        }
        editorEdit.commit();
    }
}
