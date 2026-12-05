package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ri3 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ si3 S;

    public /* synthetic */ ri3(si3 si3Var, int i) {
        this.R = i;
        this.S = si3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                SparseArray sparseArray = this.S.h;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((vi3) sparseArray.valueAt(i)).getClass();
                }
                sparseArray.clear();
                break;
            default:
                si3 si3Var = this.S;
                yi3 yi3Var = si3Var.i;
                if (yi3Var.e0 == si3Var) {
                    yi3Var.k();
                }
                break;
        }
    }
}
