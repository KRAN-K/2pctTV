package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e60 {
    public static final e60 a = new e60();
    public static final List b = jc0.v(10759, 35, 18, 80, -1, 99, 10765, 9648, 16, 10762, 10751, 10764, 10768, 37);
    public static final List c = jc0.v(28, 12, 35, 18, 80, -1, 99, 878, 14, 27, 53, 9648, 10749, 16, 10751, 10752, 36, 10402, 37);
    public static final ConcurrentHashMap d = new ConcurrentHashMap();

    public static ArrayList a(Context context, String str, lc4 lc4Var, Map map) {
        ArrayList arrayList = new ArrayList();
        String string = context.getString(R.string.row_see_all);
        xv1.e(string, "getString(...)");
        arrayList.add(new c60("all", string, null, 12));
        if (lc4Var.g == null && !xv1.a(str, "on_the_air")) {
            String string2 = context.getString(R.string.row_latest_releases);
            xv1.e(string2, "getString(...)");
            arrayList.add(new c60("new", string2, null, 4));
        }
        Iterator it = (lc4Var.a ? b : c).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue != -1) {
                Integer num = lc4Var.c;
                if (num == null || iIntValue != num.intValue()) {
                    String str2 = (String) map.get(Integer.valueOf(iIntValue));
                    if (str2 != null) {
                        arrayList.add(new c60(cd2.l(iIntValue, "g"), str2, String.valueOf(iIntValue), 8));
                    }
                }
            } else if (map.containsKey(80) && map.containsKey(99)) {
                String string3 = context.getString(R.string.shelf_true_crime);
                xv1.e(string3, "getString(...)");
                arrayList.add(new c60("truecrime", string3, "80,99", 8));
            }
        }
        return arrayList;
    }

    public static String b(int i, String str) {
        Object objA;
        try {
            me4 me4Var = me4.a;
            objA = me4.y();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = "en-US";
        }
        return str + "|" + i + "|" + objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(int i, sj0 sj0Var, Context context, String str) {
        d60 d60Var;
        lc4 lc4VarS;
        e60 e60Var;
        if (sj0Var instanceof d60) {
            d60Var = (d60) sj0Var;
            int i2 = d60Var.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d60Var.Y = i2 - Integer.MIN_VALUE;
            } else {
                d60Var = new d60(this, sj0Var);
            }
        } else {
            d60Var = new d60(this, sj0Var);
        }
        Object objF = d60Var.W;
        tk0 tk0Var = tk0.R;
        int i3 = d60Var.Y;
        ConcurrentHashMap concurrentHashMap = d;
        if (i3 == 0) {
            o56.d(objF);
            List list = (List) concurrentHashMap.get(b(i, str));
            if (list != null) {
                return list;
            }
            me4 me4Var = me4.a;
            lc4VarS = me4.s(i, str);
            if (lc4VarS == null) {
                return j21.R;
            }
            String str2 = lc4VarS.a ? "tv" : "movie";
            d60Var.R = this;
            d60Var.S = context;
            d60Var.T = str;
            d60Var.U = lc4VarS;
            d60Var.V = i;
            d60Var.Y = 1;
            objF = me4Var.F(str2, d60Var);
            if (objF == tk0Var) {
                return tk0Var;
            }
            e60Var = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = d60Var.V;
            lc4 lc4Var = d60Var.U;
            str = d60Var.T;
            Context context2 = d60Var.S;
            e60Var = d60Var.R;
            o56.d(objF);
            lc4VarS = lc4Var;
            context = context2;
        }
        e60Var.getClass();
        ArrayList arrayListA = a(context, str, lc4VarS, (Map) objF);
        if (arrayListA.size() > 2) {
            concurrentHashMap.put(b(i, str), arrayListA);
        }
        return arrayListA;
    }
}
