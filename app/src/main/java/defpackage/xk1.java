package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xk1 extends ii0 {
    public ii0[] q0 = new ii0[4];
    public int r0 = 0;

    public final void R(int i, o45 o45Var, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.r0; i2++) {
            ii0 ii0Var = this.q0[i2];
            ArrayList arrayList2 = o45Var.a;
            if (!arrayList2.contains(ii0Var)) {
                arrayList2.add(ii0Var);
            }
        }
        for (int i3 = 0; i3 < this.r0; i3++) {
            pc6.a(this.q0[i3], i, arrayList, o45Var);
        }
    }

    public void S() {
    }
}
