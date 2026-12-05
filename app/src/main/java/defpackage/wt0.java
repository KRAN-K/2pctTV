package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wt0 implements zj0 {
    public final ConcurrentHashMap R;

    public wt0(int i) {
        switch (i) {
            case 1:
                this.R = new ConcurrentHashMap();
                break;
            default:
                this.R = new ConcurrentHashMap(16);
                break;
        }
    }

    @Override // defpackage.zj0
    public List loadForRequest(cq1 cq1Var) {
        boolean zB;
        xv1.f(cq1Var, "url");
        String str = cq1Var.d;
        Iterable iterable = (List) this.R.get(str);
        if (iterable == null) {
            iterable = j21.R;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            yj0 yj0Var = (yj0) obj;
            String str2 = yj0Var.d;
            if (yj0Var.i) {
                zB = xv1.a(str, str2);
            } else {
                Pattern pattern = yj0.j;
                zB = t76.b(str, str2);
            }
            boolean z = false;
            if (zB) {
                String str3 = yj0Var.e;
                String strB = cq1Var.b();
                if ((strB.equals(str3) || (k24.u(strB, str3, false) && (k24.m(str3, "/", false) || strB.charAt(str3.length()) == '/'))) && (!yj0Var.f || cq1Var.j)) {
                    z = true;
                }
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // defpackage.zj0
    public void saveFromResponse(cq1 cq1Var, List list) {
        xv1.f(cq1Var, "url");
        ConcurrentHashMap concurrentHashMap = this.R;
        if (concurrentHashMap.size() < 200) {
            String str = cq1Var.d;
            Iterable iterable = (List) concurrentHashMap.get(str);
            if (iterable == null) {
                iterable = j21.R;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                yj0 yj0Var = (yj0) obj;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!((yj0) it.next()).a.equals(yj0Var.a));
                }
                arrayList.add(obj);
            }
            concurrentHashMap.put(str, ic0.q0(50, ic0.i0(list, arrayList)));
        }
    }
}
