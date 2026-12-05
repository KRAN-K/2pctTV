package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayDeque;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u96 extends TimerTask {
    public final /* synthetic */ gc2 R;

    public u96(gc2 gc2Var) {
        this.R = gc2Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        BasePendingResult basePendingResultV;
        gc2 gc2Var = this.R;
        ArrayDeque arrayDeque = (ArrayDeque) gc2Var.h;
        if (arrayDeque.isEmpty() || ((BasePendingResult) gc2Var.k) != null || gc2Var.a == 0) {
            return;
        }
        sj3 sj3Var = (sj3) gc2Var.c;
        int[] iArrE = z50.e(arrayDeque);
        sj3Var.getClass();
        k26.c();
        if (sj3Var.y()) {
            ec5 ec5Var = new ec5(sj3Var, iArrE);
            sj3.z(ec5Var);
            basePendingResultV = ec5Var;
        } else {
            basePendingResultV = sj3.v();
        }
        gc2Var.k = basePendingResultV;
        basePendingResultV.m(new v56(gc2Var, 1));
        arrayDeque.clear();
    }
}
