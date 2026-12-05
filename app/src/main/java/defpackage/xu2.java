package defpackage;

import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xu2 extends ia3 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu2(int i, Class cls) {
        super(cls);
        this.e = i;
    }

    @Override // defpackage.ia3
    public final o65 b() {
        switch (this.e) {
            case 0:
                if (this.a && ((q65) this.c).j.c) {
                    throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
                }
                return new yu2((UUID) this.b, (q65) this.c, (Set) this.d);
            default:
                if (this.a && ((q65) this.c).j.c) {
                    throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
                }
                q65 q65Var = (q65) this.c;
                if (q65Var.q) {
                    throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
                }
                return new by2((UUID) this.b, q65Var, (Set) this.d);
        }
    }
}
