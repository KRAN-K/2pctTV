package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lo2 implements zj0 {
    public final LinkedHashMap R = new LinkedHashMap();

    public lo2() {
    }

    public ht3 a() {
        ht3 ht3Var = new ht3();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.R.entrySet()) {
            vv4 vv4Var = (vv4) entry.getValue();
            if (vv4Var.e) {
                ht3Var.a(vv4Var.a);
                arrayList.add((String) entry.getKey());
            }
        }
        arrayList.toString();
        ej5.a("UseCaseAttachState");
        return ht3Var;
    }

    public Collection b() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.R.entrySet()) {
            if (((vv4) entry.getValue()).e) {
                arrayList.add(((vv4) entry.getValue()).a);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public Collection c() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.R.entrySet()) {
            if (((vv4) entry.getValue()).e) {
                arrayList.add(((vv4) entry.getValue()).b);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public boolean d(String str) {
        LinkedHashMap linkedHashMap = this.R;
        if (linkedHashMap.containsKey(str)) {
            return ((vv4) linkedHashMap.get(str)).e;
        }
        return false;
    }

    public void e(String str, it3 it3Var, xv4 xv4Var, nm nmVar, List list) {
        LinkedHashMap linkedHashMap = this.R;
        if (linkedHashMap.containsKey(str)) {
            vv4 vv4Var = new vv4(it3Var, xv4Var, nmVar, list);
            vv4 vv4Var2 = (vv4) linkedHashMap.get(str);
            vv4Var.e = vv4Var2.e;
            vv4Var.f = vv4Var2.f;
            linkedHashMap.put(str, vv4Var);
        }
    }

    @Override // defpackage.zj0
    public List loadForRequest(cq1 cq1Var) {
        xv1.f(cq1Var, "url");
        List list = (List) this.R.get(cq1Var.d);
        return list == null ? j21.R : list;
    }

    @Override // defpackage.zj0
    public void saveFromResponse(cq1 cq1Var, List list) {
        xv1.f(cq1Var, "url");
        this.R.put(cq1Var.d, ic0.y0(list));
    }

    public lo2(String str) {
    }
}
