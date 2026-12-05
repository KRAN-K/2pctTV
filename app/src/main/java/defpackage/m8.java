package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m8 implements hk0 {
    public final hk0 a;
    public final float b;

    public m8(float f, hk0 hk0Var) {
        while (hk0Var instanceof m8) {
            hk0Var = ((m8) hk0Var).a;
            f += ((m8) hk0Var).b;
        }
        this.a = hk0Var;
        this.b = f;
    }

    @Override // defpackage.hk0
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m8)) {
            return false;
        }
        m8 m8Var = (m8) obj;
        return this.a.equals(m8Var.a) && this.b == m8Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
