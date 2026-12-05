package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l52 implements it2 {
    public final AtomicBoolean R = new AtomicBoolean(true);
    public final pf0 S;
    public final Executor T;

    public l52(Executor executor, pf0 pf0Var) {
        this.T = executor;
        this.S = pf0Var;
    }

    @Override // defpackage.it2
    public final void l(Object obj) {
        this.T.execute(new mz0(this, (m52) obj, 9));
    }
}
