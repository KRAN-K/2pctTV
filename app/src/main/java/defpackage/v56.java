package defpackage;

import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v56 implements gm3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gc2 b;

    public /* synthetic */ v56(gc2 gc2Var, int i) {
        this.a = i;
        this.b = gc2Var;
    }

    @Override // defpackage.gm3
    public final void a(fm3 fm3Var) {
        ah5 ah5Var = (ah5) fm3Var;
        switch (this.a) {
            case 0:
                Status status = ah5Var.getStatus();
                int i = status.R;
                gc2 gc2Var = this.b;
                if (i != 0) {
                    ((a72) gc2Var.b).d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + status.S, new Object[0]);
                }
                gc2Var.l = null;
                if (!((ArrayDeque) gc2Var.h).isEmpty()) {
                    ui3 ui3Var = (ui3) gc2Var.i;
                    u96 u96Var = (u96) gc2Var.j;
                    ui3Var.removeCallbacks(u96Var);
                    ui3Var.postDelayed(u96Var, 500L);
                }
                break;
            default:
                Status status2 = ah5Var.getStatus();
                int i2 = status2.R;
                gc2 gc2Var2 = this.b;
                if (i2 != 0) {
                    ((a72) gc2Var2.b).d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + status2.S, new Object[0]);
                }
                gc2Var2.k = null;
                if (!((ArrayDeque) gc2Var2.h).isEmpty()) {
                    ui3 ui3Var2 = (ui3) gc2Var2.i;
                    u96 u96Var2 = (u96) gc2Var2.j;
                    ui3Var2.removeCallbacks(u96Var2);
                    ui3Var2.postDelayed(u96Var2, 500L);
                }
                break;
        }
    }
}
