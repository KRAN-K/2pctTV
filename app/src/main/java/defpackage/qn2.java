package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qn2 implements qm0, pm0 {
    public final ArrayList R;
    public final l83 S;
    public int T;
    public sa3 U;
    public pm0 V;
    public List W;
    public boolean X;

    public qn2(ArrayList arrayList, l83 l83Var) {
        this.S = l83Var;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.R = arrayList;
        this.T = 0;
    }

    @Override // defpackage.qm0
    public final Class a() {
        return ((qm0) this.R.get(0)).a();
    }

    public final void b() {
        if (this.X) {
            return;
        }
        if (this.T < this.R.size() - 1) {
            this.T++;
            d(this.U, this.V);
        } else {
            j26.b(this.W);
            this.V.f(new sh1("Fetch failed", new ArrayList(this.W)));
        }
    }

    @Override // defpackage.qm0
    public final void c() {
        List list = this.W;
        if (list != null) {
            this.S.a(list);
        }
        this.W = null;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qm0) obj).c();
        }
    }

    @Override // defpackage.qm0
    public final void cancel() {
        this.X = true;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qm0) obj).cancel();
        }
    }

    @Override // defpackage.qm0
    public final void d(sa3 sa3Var, pm0 pm0Var) {
        this.U = sa3Var;
        this.V = pm0Var;
        this.W = (List) this.S.c();
        ((qm0) this.R.get(this.T)).d(sa3Var, this);
        if (this.X) {
            cancel();
        }
    }

    @Override // defpackage.qm0
    public final int e() {
        return ((qm0) this.R.get(0)).e();
    }

    @Override // defpackage.pm0
    public final void f(Exception exc) {
        List list = this.W;
        j26.c(list, "Argument must not be null");
        list.add(exc);
        b();
    }

    @Override // defpackage.pm0
    public final void g(Object obj) {
        if (obj != null) {
            this.V.g(obj);
        } else {
            b();
        }
    }
}
