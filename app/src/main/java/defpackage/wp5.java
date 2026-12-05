package defpackage;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wp5 extends gq5 {
    public final nn5 h;
    public final long i;

    public wp5(sm5 sm5Var, sb6 sb6Var, int i, nn5 nn5Var) {
        super(sm5Var, "mkunJHFc5vhTAVOcsaNSYx7OvFB6slgbORGrA/joIDO0IYq5rQvDcAbp2AI6CPUh", "k8GEQUoJxJPI/0jAlfeUix8QD7WaaXAfMcSQAzrpgrU=", sb6Var, i, 53);
        this.h = nn5Var;
        if (nn5Var != null) {
            if (nn5Var.c0 <= -2) {
                WeakReference weakReference = nn5Var.Y;
                if ((weakReference != null ? (View) weakReference.get() : null) == null) {
                    nn5Var.c0 = -3L;
                }
            }
            this.i = nn5Var.c0;
        }
    }

    @Override // defpackage.gq5
    public final void a() {
        if (this.h != null) {
            long jLongValue = ((Long) this.e.invoke(null, Long.valueOf(this.i))).longValue();
            sb6 sb6Var = this.d;
            if (sb6Var.T) {
                sb6Var.h();
                sb6Var.T = false;
            }
            uc5.z((uc5) sb6Var.S, jLongValue);
        }
    }
}
