package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class i46 {
    public final c46 a;

    public /* synthetic */ i46(f34 f34Var) {
        this.a = (c46) f34Var.S;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof i46) && ga5.a(this.a, ((i46) obj).a) && ga5.a(null, null) && ga5.a(null, null) && ga5.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, null, null, null});
    }
}
