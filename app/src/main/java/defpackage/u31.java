package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u31 {
    public final aw3 a;
    public final Executor b;

    public u31(aw3 aw3Var, Executor executor) {
        this.a = aw3Var;
        this.b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u31) {
            return this.a.equals(((u31) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
