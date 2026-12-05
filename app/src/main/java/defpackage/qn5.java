package defpackage;

import android.app.AppOpsManager$OnOpActiveChangedListener;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qn5 implements AppOpsManager$OnOpActiveChangedListener {
    public final /* synthetic */ tn5 a;

    public qn5(tn5 tn5Var) {
        this.a = tn5Var;
    }

    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        if (z) {
            this.a.a = System.currentTimeMillis();
            this.a.d = true;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        tn5 tn5Var = this.a;
        long j = tn5Var.b;
        if (j > 0 && jCurrentTimeMillis >= j) {
            tn5Var.c = jCurrentTimeMillis - j;
        }
        tn5Var.d = false;
    }
}
