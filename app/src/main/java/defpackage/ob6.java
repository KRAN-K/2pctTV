package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ob6 extends rj3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ob6(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.rj3
    public void a() {
        switch (this.a) {
            case 2:
                ((nh6) this.b).b();
                break;
        }
    }

    @Override // defpackage.rj3
    public void c() {
        switch (this.a) {
            case 2:
                ((nh6) this.b).b();
                break;
        }
    }

    @Override // defpackage.rj3
    public void d() {
        switch (this.a) {
            case 2:
                ((nh6) this.b).b();
                break;
        }
    }

    @Override // defpackage.rj3
    public void e() {
        switch (this.a) {
            case 2:
                ((nh6) this.b).b();
                break;
        }
    }

    @Override // defpackage.rj3
    public void f() {
        switch (this.a) {
            case 1:
                gc2 gc2Var = (gc2) this.b;
                long jF = gc2Var.f();
                if (jF != gc2Var.a) {
                    gc2Var.a = jF;
                    gc2Var.d();
                    if (gc2Var.a != 0) {
                        gc2Var.e();
                    }
                }
                break;
            case 2:
                ((nh6) this.b).b();
                break;
        }
    }

    @Override // defpackage.rj3
    public void g(String str, long j, int i, long j2, long j3) {
        switch (this.a) {
            case 0:
                f34 f34Var = ((y50) this.b).l;
                if (f34Var != null) {
                    pj6 pj6VarA = ((qc0) f34Var.S).A();
                    r76 r76Var = new r76(str);
                    r76Var.b = j;
                    r76Var.c = i;
                    r76Var.d = j2;
                    r76Var.e = j3;
                    s96 s96Var = new s96(r76Var);
                    s96Var.f = pj6VarA.h;
                    pj6VarA.d.add(s96Var);
                }
                break;
        }
    }

    @Override // defpackage.rj3
    public void h(int[] iArr) {
        switch (this.a) {
            case 1:
                gc2 gc2Var = (gc2) this.b;
                ArrayList arrayListC = z50.c(iArr);
                if (!((ArrayList) gc2Var.d).equals(arrayListC)) {
                    gc2Var.i();
                    ((pb6) gc2Var.f).evictAll();
                    ((ArrayList) gc2Var.g).clear();
                    gc2Var.d = arrayListC;
                    gc2.c(gc2Var);
                    gc2Var.h();
                    gc2Var.g();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.rj3
    public void i(int[] iArr, int i) {
        int size;
        switch (this.a) {
            case 1:
                if (i == 0) {
                    size = ((ArrayList) ((gc2) this.b).d).size();
                } else {
                    size = ((SparseIntArray) ((gc2) this.b).e).get(i, -1);
                    if (size == -1) {
                        ((gc2) this.b).e();
                        return;
                    }
                }
                ((gc2) this.b).i();
                ((ArrayList) ((gc2) this.b).d).addAll(size, z50.c(iArr));
                gc2.c((gc2) this.b);
                gc2 gc2Var = (gc2) this.b;
                synchronized (((Set) gc2Var.m)) {
                    Iterator it = ((Set) gc2Var.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((gc2) this.b).g();
                return;
            default:
                return;
        }
    }

    @Override // defpackage.rj3
    public void j(pd2[] pd2VarArr) {
        switch (this.a) {
            case 1:
                HashSet hashSet = new HashSet();
                gc2 gc2Var = (gc2) this.b;
                SparseIntArray sparseIntArray = (SparseIntArray) gc2Var.e;
                ArrayList arrayList = (ArrayList) gc2Var.g;
                arrayList.clear();
                int i = 0;
                for (pd2 pd2Var : pd2VarArr) {
                    int i2 = pd2Var.S;
                    ((pb6) gc2Var.f).put(Integer.valueOf(i2), pd2Var);
                    int i3 = sparseIntArray.get(i2, -1);
                    if (i3 == -1) {
                        gc2Var.e();
                    } else {
                        hashSet.add(Integer.valueOf(i3));
                    }
                    break;
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    int i4 = sparseIntArray.get(((Integer) obj).intValue(), -1);
                    if (i4 != -1) {
                        hashSet.add(Integer.valueOf(i4));
                    }
                }
                arrayList.clear();
                ArrayList arrayList2 = new ArrayList(hashSet);
                Collections.sort(arrayList2);
                gc2Var.i();
                z50.e(arrayList2);
                gc2.b(gc2Var);
                gc2Var.g();
                break;
        }
    }

    @Override // defpackage.rj3
    public void k(int[] iArr) {
        switch (this.a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                for (int i : iArr) {
                    ((pb6) ((gc2) this.b).f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) ((gc2) this.b).e).get(i, -1);
                    if (i2 == -1) {
                        ((gc2) this.b).e();
                        return;
                    } else {
                        ((SparseIntArray) ((gc2) this.b).e).delete(i);
                        arrayList.add(Integer.valueOf(i2));
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Collections.sort(arrayList);
                ((gc2) this.b).i();
                ((ArrayList) ((gc2) this.b).d).removeAll(z50.c(iArr));
                gc2.c((gc2) this.b);
                gc2 gc2Var = (gc2) this.b;
                z50.e(arrayList);
                synchronized (((Set) gc2Var.m)) {
                    Iterator it = ((Set) gc2Var.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((gc2) this.b).g();
                return;
            default:
                return;
        }
    }

    @Override // defpackage.rj3
    public void l(ArrayList arrayList, ArrayList arrayList2, int i) {
        switch (this.a) {
            case 1:
                ArrayList arrayList3 = new ArrayList();
                int i2 = 0;
                if (i == 0) {
                    ((ArrayList) ((gc2) this.b).d).size();
                } else if (arrayList2.isEmpty()) {
                    ((a72) ((gc2) this.b).b).d("Received a Queue Reordered message with an empty reordered items IDs list.", new Object[0]);
                } else if (((SparseIntArray) ((gc2) this.b).e).get(i, -1) == -1) {
                    gc2 gc2Var = (gc2) this.b;
                    ((SparseIntArray) gc2Var.e).get(((Integer) arrayList2.get(0)).intValue(), -1);
                }
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    int i3 = ((SparseIntArray) ((gc2) this.b).e).get(((Integer) obj).intValue(), -1);
                    if (i3 == -1) {
                        ((gc2) this.b).e();
                        return;
                    }
                    arrayList3.add(Integer.valueOf(i3));
                }
                ((gc2) this.b).i();
                gc2 gc2Var2 = (gc2) this.b;
                gc2Var2.d = arrayList;
                gc2.c(gc2Var2);
                gc2 gc2Var3 = (gc2) this.b;
                synchronized (((Set) gc2Var3.m)) {
                    Iterator it = ((Set) gc2Var3.m).iterator();
                    if (it.hasNext()) {
                        if (it.next() != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
                ((gc2) this.b).g();
                return;
            default:
                return;
        }
    }

    @Override // defpackage.rj3
    public void m(int[] iArr) {
        switch (this.a) {
            case 1:
                gc2 gc2Var = (gc2) this.b;
                ArrayList arrayList = new ArrayList();
                for (int i : iArr) {
                    ((pb6) gc2Var.f).remove(Integer.valueOf(i));
                    int i2 = ((SparseIntArray) gc2Var.e).get(i, -1);
                    if (i2 == -1) {
                        gc2Var.e();
                    } else {
                        arrayList.add(Integer.valueOf(i2));
                    }
                    break;
                }
                Collections.sort(arrayList);
                gc2Var.i();
                z50.e(arrayList);
                gc2.b(gc2Var);
                gc2Var.g();
                break;
        }
    }

    @Override // defpackage.rj3
    public void n() {
        switch (this.a) {
            case 1:
                ((gc2) this.b).e();
                break;
        }
    }
}
