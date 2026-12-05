package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ec4 {
    public static volatile boolean c;
    public static volatile tz3 e;
    public static final ec4 a = new ec4();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final nj0 d = e86.a(y76.c(new l44(), jw0.b));

    public static final void a() {
        Context contextC = c();
        if (contextC == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = b;
        if (concurrentHashMap.size() > 2000) {
            Collection collectionValues = concurrentHashMap.values();
            xv1.e(collectionValues, "<get-values>(...)");
            Iterator it = ic0.p0(ic0.o0(new p42(25), collectionValues), concurrentHashMap.size() - 2000).iterator();
            while (it.hasNext()) {
                concurrentHashMap.remove(Integer.valueOf(((cc4) it.next()).a));
            }
        }
        Collection collectionValues2 = concurrentHashMap.values();
        xv1.e(collectionValues2, "<get-values>(...)");
        contextC.getSharedPreferences("clipbox_title_index", 0).edit().putString("entries", ic0.a0(collectionValues2, "\u0001", null, null, p93.u0, 30)).apply();
        concurrentHashMap.size();
    }

    public static Context c() {
        Object objA;
        try {
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            objA = r66.c().getApplicationContext();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        return (Context) objA;
    }

    public static List e(int i, String str) {
        xv1.f(str, "query");
        a.d();
        fc4 fc4Var = fc4.a;
        String strA = fc4.a(str);
        if (strA.length() < 3 || b.isEmpty()) {
            return j21.R;
        }
        ArrayList arrayListI = i();
        ArrayList arrayList = new ArrayList(kc0.B(arrayListI, 10));
        int size = arrayListI.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListI.get(i3);
            i3++;
            cc4 cc4Var = (cc4) obj;
            fc4 fc4Var2 = fc4.a;
            arrayList.add(new qw2(cc4Var, Double.valueOf(fc4.c(strA, (String) cc4Var.e.getValue()))));
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (((Number) ((qw2) obj2).S).doubleValue() >= 0.55d) {
                arrayList2.add(obj2);
            }
        }
        List<qw2> listP0 = ic0.p0(ic0.o0(new p42(24), arrayList2), i);
        ArrayList arrayList3 = new ArrayList(kc0.B(listP0, 10));
        for (qw2 qw2Var : listP0) {
            cc4 cc4Var2 = (cc4) qw2Var.R;
            arrayList3.add(new dc4(cc4Var2.a, cc4Var2.b, cc4Var2.c, ((Number) qw2Var.S).doubleValue()));
        }
        return arrayList3;
    }

    public static double f(int i, double d2) {
        if (i < 0) {
            i = 0;
        }
        double dLog = Math.log(i + 1) / 12.0d;
        if (dLog > 1.0d) {
            dLog = 1.0d;
        }
        return (dLog * 0.12d) + d2;
    }

    public static List h(String str) {
        int i;
        ArrayList arrayList;
        String lowerCase = c24.p0(str).toString().toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() < 2) {
            return j21.R;
        }
        a.d();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = b.values().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            cc4 cc4Var = (cc4) it.next();
            String lowerCase2 = cc4Var.b.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase2, "toLowerCase(...)");
            if (k24.u(lowerCase2, lowerCase, false)) {
                arrayList = arrayList2;
            } else if (c24.w(lowerCase2, lowerCase, false)) {
                arrayList = arrayList3;
            } else {
                continue;
            }
            me4 me4Var = me4.a;
            int i2 = cc4Var.a;
            String str2 = cc4Var.c;
            xv1.f(str2, "type");
            if (me4.w0(str2, i2, false)) {
                arrayList.add(cc4Var);
                if (arrayList2.size() >= 24) {
                    break;
                }
            } else {
                continue;
            }
        }
        ArrayList arrayListI0 = ic0.i0(ic0.o0(new p42(27), arrayList3), ic0.o0(new p42(26), arrayList2));
        ArrayList arrayList4 = new ArrayList(kc0.B(arrayListI0, 10));
        int size = arrayListI0.size();
        while (i < size) {
            Object obj = arrayListI0.get(i);
            i++;
            arrayList4.add(((cc4) obj).b);
        }
        return ic0.p0(ic0.O(arrayList4), 8);
    }

    public static ArrayList i() {
        Collection collectionValues = b.values();
        xv1.e(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            cc4 cc4Var = (cc4) obj;
            me4 me4Var = me4.a;
            int i = cc4Var.a;
            String str = cc4Var.c;
            xv1.f(str, "type");
            if (me4.w0(str, i, false)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final dc4 b(String str) {
        xv1.f(str, "query");
        d();
        fc4 fc4Var = fc4.a;
        String strA = fc4.a(str);
        if (strA.length() >= 3 && !b.isEmpty()) {
            ArrayList arrayListI = i();
            int size = arrayListI.size();
            double d2 = 0.0d;
            int i = 0;
            cc4 cc4Var = null;
            double d3 = 0.0d;
            while (i < size) {
                Object obj = arrayListI.get(i);
                i++;
                cc4 cc4Var2 = (cc4) obj;
                fc4 fc4Var2 = fc4.a;
                double dC = fc4.c(strA, (String) cc4Var2.e.getValue());
                double dF = f(cc4Var2.d, dC);
                if (dF > d2) {
                    cc4Var = cc4Var2;
                    d3 = dC;
                    d2 = dF;
                }
            }
            if (cc4Var != null) {
                if (d3 < 0.68d) {
                    String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                    return null;
                }
                if (!xv1.a((String) cc4Var.e.getValue(), strA)) {
                    String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
                    return new dc4(cc4Var.a, cc4Var.b, cc4Var.c, d3);
                }
            }
        }
        return null;
    }

    public final synchronized void d() {
        String string;
        Integer numK;
        try {
            if (c) {
                return;
            }
            c = true;
            Context contextC = c();
            if (contextC == null || (string = contextC.getSharedPreferences("clipbox_title_index", 0).getString("entries", "")) == null) {
                string = "";
            }
            if (c24.J(string)) {
                return;
            }
            Iterator it = c24.a0(string, new String[]{"\u0001"}, 0, 6).iterator();
            while (it.hasNext()) {
                List listA0 = c24.a0((String) it.next(), new String[]{"\u0002"}, 0, 6);
                if (listA0.size() == 4 && (numK = j24.k((String) listA0.get(0))) != null) {
                    int iIntValue = numK.intValue();
                    me4 me4Var = me4.a;
                    if (!me4.U((String) listA0.get(1))) {
                        ConcurrentHashMap concurrentHashMap = b;
                        String str = (String) listA0.get(1);
                        String str2 = (String) listA0.get(2);
                        Integer numK2 = j24.k((String) listA0.get(3));
                        concurrentHashMap.put(numK, new cc4(iIntValue, numK2 != null ? numK2.intValue() : 0, str, str2));
                    }
                }
            }
            b.size();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void g(int i, int i2, String str, String str2) {
        if (c24.J(str)) {
            return;
        }
        d();
        ConcurrentHashMap concurrentHashMap = b;
        cc4 cc4Var = (cc4) concurrentHashMap.get(Integer.valueOf(i));
        if (cc4Var == null || cc4Var.d < i2 || !xv1.a(cc4Var.b, str)) {
            concurrentHashMap.put(Integer.valueOf(i), new cc4(i, i2, str, str2));
            tz3 tz3Var = e;
            if (tz3Var == null || !tz3Var.a()) {
                e = l46.c(d, null, new x33(2, 5, null), 3);
            }
        }
    }
}
