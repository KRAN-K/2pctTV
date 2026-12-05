package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gl2 {
    public final SparseArray a;
    public nt4 b;

    public gl2(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(nt4 nt4Var, int i, int i2) {
        int iA = nt4Var.a(i);
        SparseArray sparseArray = this.a;
        gl2 gl2Var = sparseArray == null ? null : (gl2) sparseArray.get(iA);
        if (gl2Var == null) {
            gl2Var = new gl2(1);
            sparseArray.put(nt4Var.a(i), gl2Var);
        }
        if (i2 > i) {
            gl2Var.a(nt4Var, i + 1, i2);
        } else {
            gl2Var.b = nt4Var;
        }
    }
}
