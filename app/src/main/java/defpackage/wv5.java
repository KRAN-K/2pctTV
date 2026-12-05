package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wv5 extends ew5 {
    public static final wv5 R = new wv5();

    @Override // defpackage.ew5
    public final ew5 a(aw5 aw5Var) {
        aw5Var.getClass();
        return R;
    }

    @Override // defpackage.ew5
    public final Object b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // defpackage.ew5
    public final boolean d() {
        return false;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }

    @Override // defpackage.ew5
    public final Object c(Serializable serializable) {
        return serializable;
    }
}
