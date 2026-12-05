package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qs0 extends jj4 {
    public static final String A0;
    public static final String B0;
    public static final String C0;
    public static final String D0;
    public static final String E0;
    public static final String F0;
    public static final String G0;
    public static final String H0;
    public static final String I0;
    public static final String J0;
    public static final String r0;
    public static final String s0;
    public static final String t0;
    public static final String u0;
    public static final String v0;
    public static final String w0;
    public static final String x0;
    public static final String y0;
    public static final String z0;
    public final boolean i0;
    public final boolean j0;
    public final boolean k0;
    public final boolean l0;
    public final boolean m0;
    public final boolean n0;
    public final boolean o0;
    public final SparseArray p0;
    public final SparseBooleanArray q0;

    static {
        new qs0(new ps0());
        int i = lw4.a;
        r0 = Integer.toString(1000, 36);
        s0 = Integer.toString(1001, 36);
        t0 = Integer.toString(1002, 36);
        u0 = Integer.toString(1003, 36);
        v0 = Integer.toString(1004, 36);
        w0 = Integer.toString(1005, 36);
        x0 = Integer.toString(1006, 36);
        y0 = Integer.toString(1007, 36);
        z0 = Integer.toString(1008, 36);
        A0 = Integer.toString(1009, 36);
        B0 = Integer.toString(1010, 36);
        C0 = Integer.toString(1011, 36);
        D0 = Integer.toString(1012, 36);
        E0 = Integer.toString(1013, 36);
        F0 = Integer.toString(1014, 36);
        G0 = Integer.toString(1015, 36);
        H0 = Integer.toString(1016, 36);
        I0 = Integer.toString(1017, 36);
        J0 = Integer.toString(1018, 36);
    }

    public qs0(ps0 ps0Var) {
        super(ps0Var);
        this.i0 = ps0Var.C;
        this.j0 = ps0Var.D;
        this.k0 = ps0Var.E;
        this.l0 = ps0Var.F;
        this.m0 = ps0Var.G;
        this.n0 = ps0Var.H;
        this.o0 = ps0Var.I;
        this.p0 = ps0Var.J;
        this.q0 = ps0Var.K;
    }

    @Override // defpackage.jj4
    public final ij4 a() {
        return new ps0(this);
    }

    @Override // defpackage.jj4
    public final Bundle c() {
        Bundle bundleC = super.c();
        bundleC.putBoolean(r0, this.i0);
        bundleC.putBoolean(s0, false);
        bundleC.putBoolean(t0, this.j0);
        bundleC.putBoolean(F0, false);
        bundleC.putBoolean(u0, this.k0);
        bundleC.putBoolean(v0, false);
        bundleC.putBoolean(w0, false);
        bundleC.putBoolean(x0, false);
        bundleC.putBoolean(G0, false);
        bundleC.putBoolean(J0, this.l0);
        bundleC.putBoolean(H0, this.m0);
        bundleC.putBoolean(y0, this.n0);
        bundleC.putBoolean(z0, false);
        bundleC.putBoolean(A0, this.o0);
        bundleC.putBoolean(I0, false);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SparseArray sparseArray = new SparseArray();
        int i = 0;
        while (true) {
            SparseArray sparseArray2 = this.p0;
            if (i >= sparseArray2.size()) {
                SparseBooleanArray sparseBooleanArray = this.q0;
                int[] iArr = new int[sparseBooleanArray.size()];
                for (int i2 = 0; i2 < sparseBooleanArray.size(); i2++) {
                    iArr[i2] = sparseBooleanArray.keyAt(i2);
                }
                bundleC.putIntArray(E0, iArr);
                return bundleC;
            }
            int iKeyAt = sparseArray2.keyAt(i);
            for (Map.Entry entry : ((Map) sparseArray2.valueAt(i)).entrySet()) {
                if (entry.getValue() != null) {
                    throw new ClassCastException();
                }
                arrayList2.add((bj4) entry.getKey());
                arrayList.add(Integer.valueOf(iKeyAt));
            }
            bundleC.putIntArray(B0, ex2.i(arrayList));
            ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(arrayList2.size());
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                bj4 bj4Var = (bj4) obj;
                bj4Var.getClass();
                Bundle bundle = new Bundle();
                String str = bj4.e;
                dj3 dj3Var = bj4Var.b;
                ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(dj3Var.U);
                qt1 qt1VarListIterator = dj3Var.listIterator(0);
                while (qt1VarListIterator.hasNext()) {
                    arrayList4.add(((aj4) qt1VarListIterator.next()).c());
                }
                bundle.putParcelableArrayList(str, arrayList4);
                arrayList3.add(bundle);
            }
            bundleC.putParcelableArrayList(C0, arrayList3);
            SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>(sparseArray.size());
            if (sparseArray.size() > 0) {
                sparseArray.keyAt(0);
                cd2.z(sparseArray.valueAt(0));
                throw null;
            }
            bundleC.putSparseParcelableArray(D0, sparseArray3);
            i++;
        }
    }

    @Override // defpackage.jj4
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qs0.class == obj.getClass()) {
            qs0 qs0Var = (qs0) obj;
            if (super.equals(qs0Var) && this.i0 == qs0Var.i0 && this.j0 == qs0Var.j0 && this.k0 == qs0Var.k0 && this.l0 == qs0Var.l0 && this.m0 == qs0Var.m0 && this.n0 == qs0Var.n0 && this.o0 == qs0Var.o0) {
                SparseBooleanArray sparseBooleanArray = qs0Var.q0;
                SparseBooleanArray sparseBooleanArray2 = this.q0;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i = 0; i < size; i++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = qs0Var.p0;
                    SparseArray sparseArray2 = this.p0;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i2 = 0; i2 < size2; i2++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i2));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i2);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        bj4 bj4Var = (bj4) entry.getKey();
                                        if (!map2.containsKey(bj4Var) || !lw4.a(entry.getValue(), map2.get(bj4Var))) {
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.jj4
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.i0 ? 1 : 0)) * 961) + (this.j0 ? 1 : 0)) * 961) + (this.k0 ? 1 : 0)) * 28629151) + (this.l0 ? 1 : 0)) * 31) + (this.m0 ? 1 : 0)) * 31) + (this.n0 ? 1 : 0)) * 961) + (this.o0 ? 1 : 0)) * 31;
    }
}
