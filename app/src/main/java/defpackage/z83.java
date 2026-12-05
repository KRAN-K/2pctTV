package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z83 {
    public static volatile b8 a;
    public static final nj0 b = e86.a(y76.c(new l44(), jw0.b));

    public static boolean a(Context context) {
        j93 j93Var = j93.a;
        return j93.v(context).getBoolean("pre_search", true) && !j93.v(context).getBoolean("data_saver", false) && j93.v(context).getBoolean("fast_load", true) && !j93.h(context);
    }

    public static void b(Context context, MovieInfo movieInfo) {
        Object objA;
        if (a(context)) {
            z81 z81Var = z81.a;
            String strE = z81.e(movieInfo);
            if (strE == null) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            b8 b8Var = a;
            if (b8Var == null || !((String) b8Var.R).equals(strE) || jElapsedRealtime - b8Var.S >= 240000) {
                Context applicationContext = context.getApplicationContext();
                int i = 0;
                try {
                    LinkedHashSet linkedHashSet = r04.a;
                    xv1.c(applicationContext);
                    ArrayList arrayListA = r04.a(applicationContext, movieInfo);
                    ArrayList arrayList = new ArrayList(kc0.B(arrayListA, 10));
                    int size = arrayListA.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayListA.get(i2);
                        i2++;
                        arrayList.add(((StreamSource) obj).getProvider());
                    }
                    objA = ic0.B0(arrayList);
                } catch (Throwable th) {
                    objA = o56.a(th);
                }
                qj0 qj0Var = null;
                if (objA instanceof dm3) {
                    objA = null;
                }
                Set set = (Set) objA;
                if (set == null) {
                    return;
                }
                z81 z81Var2 = z81.a;
                xv1.c(applicationContext);
                ArrayList arrayListN = z81.n(applicationContext, movieInfo, set);
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayListN.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayListN.get(i3);
                    i3++;
                    if (!z81.b.contains(((qw2) obj2).R)) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    z81 z81Var3 = z81.a;
                    if (!z81.l((String) ((qw2) obj3).R)) {
                        arrayList3.add(obj3);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                int size4 = arrayList3.size();
                int i5 = 0;
                while (i5 < size4) {
                    Object obj4 = arrayList3.get(i5);
                    i5++;
                    qw2 qw2Var = (qw2) obj4;
                    if (!xv1.a(qw2Var.R, "Mapple") && !xv1.a(qw2Var.R, "Miruro")) {
                        arrayList4.add(obj4);
                    }
                }
                if (arrayList4.isEmpty()) {
                    return;
                }
                int iC = q82.c(kc0.B(arrayList4, 10));
                if (iC < 16) {
                    iC = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                int size5 = arrayList4.size();
                while (i < size5) {
                    Object obj5 = arrayList4.get(i);
                    i++;
                    qw2 qw2Var2 = (qw2) obj5;
                    linkedHashMap.put((String) qw2Var2.R, l46.a(b, null, new x23((rf1) qw2Var2.S, movieInfo, qj0Var, 1), 3));
                }
                a = new b8(strE, jElapsedRealtime, linkedHashMap);
                ic0.a0(linkedHashMap.keySet(), null, null, null, null, 63);
            }
        }
    }
}
