package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class np3 {
    public static final /* synthetic */ int a = 0;

    static {
        z62.e("Schedulers");
    }

    public static void a(r65 r65Var, t14 t14Var, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            t14Var.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r65Var.k(jCurrentTimeMillis, ((q65) obj).a);
            }
        }
    }

    public static void b(hg0 hg0Var, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        r65 r65VarT = workDatabase.t();
        workDatabase.c();
        try {
            ArrayList arrayListD = r65VarT.d();
            a(r65VarT, (t14) hg0Var.g, arrayListD);
            ArrayList arrayListC = r65VarT.c(hg0Var.d);
            a(r65VarT, (t14) hg0Var.g, arrayListC);
            arrayListC.addAll(arrayListD);
            ArrayList arrayListB = r65VarT.b();
            workDatabase.o();
            workDatabase.k();
            if (arrayListC.size() > 0) {
                q65[] q65VarArr = (q65[]) arrayListC.toArray(new q65[arrayListC.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jp3 jp3Var = (jp3) it.next();
                    if (jp3Var.c()) {
                        jp3Var.e(q65VarArr);
                    }
                }
            }
            if (arrayListB.size() > 0) {
                q65[] q65VarArr2 = (q65[]) arrayListB.toArray(new q65[arrayListB.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    jp3 jp3Var2 = (jp3) it2.next();
                    if (!jp3Var2.c()) {
                        jp3Var2.e(q65VarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.k();
            throw th;
        }
    }
}
