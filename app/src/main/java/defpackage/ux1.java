package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ux1 extends ky1 implements Iterable {
    public final ArrayList R;

    public ux1() {
        this.R = new ArrayList();
    }

    @Override // defpackage.ky1
    public final ky1 d() {
        ArrayList arrayList = this.R;
        if (arrayList.isEmpty()) {
            return new ux1();
        }
        ux1 ux1Var = new ux1(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ux1Var.m(((ky1) obj).d());
        }
        return ux1Var;
    }

    @Override // defpackage.ky1
    public final boolean e() {
        return p().e();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof ux1) && ((ux1) obj).R.equals(this.R);
        }
        return true;
    }

    @Override // defpackage.ky1
    public final double f() {
        return p().f();
    }

    public final int hashCode() {
        return this.R.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.R.iterator();
    }

    @Override // defpackage.ky1
    public final long j() {
        return p().j();
    }

    @Override // defpackage.ky1
    public final Number k() {
        return p().k();
    }

    @Override // defpackage.ky1
    public final String l() {
        return p().l();
    }

    public final void m(ky1 ky1Var) {
        if (ky1Var == null) {
            ky1Var = xy1.R;
        }
        this.R.add(ky1Var);
    }

    public final void n(String str) {
        this.R.add(str == null ? xy1.R : new hz1(str));
    }

    public final ky1 o(int i) {
        return (ky1) this.R.get(i);
    }

    public final ky1 p() {
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        if (size == 1) {
            return (ky1) arrayList.get(0);
        }
        throw new IllegalStateException(cd2.l(size, "Array must have size 1, but has size "));
    }

    public ux1(int i) {
        this.R = new ArrayList(i);
    }
}
