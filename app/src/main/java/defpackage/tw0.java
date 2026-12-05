package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tw0 extends b1 {
    public final Iterator T;
    public final df1 U;
    public final HashSet V;

    public tw0(Iterator it, df1 df1Var) {
        xv1.f(it, "source");
        xv1.f(df1Var, "keySelector");
        this.T = it;
        this.U = df1Var;
        this.V = new HashSet();
    }

    @Override // defpackage.b1
    public final void a() {
        Object next;
        do {
            Iterator it = this.T;
            if (!it.hasNext()) {
                this.R = 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.V.add(this.U.invoke(next)));
        this.S = next;
        this.R = 1;
    }
}
