package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sh2 implements fg2 {
    public final ai2 R;

    public sh2(ai2 ai2Var) {
        this.R = ai2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != sh2.class) {
            return false;
        }
        return lw4.a(this.R, ((sh2) obj).R);
    }

    public final int hashCode() {
        return Objects.hash(this.R);
    }
}
