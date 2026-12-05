package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xz3 extends tf3 {
    public static final String d;
    public static final String e;
    public final int b;
    public final float c;

    static {
        int i = lw4.a;
        d = Integer.toString(1, 36);
        e = Integer.toString(2, 36);
    }

    public xz3(float f, int i) {
        boolean z = false;
        r26.b("maxStars must be a positive integer", i > 0);
        if (f >= 0.0f && f <= i) {
            z = true;
        }
        r26.b("starRating is out of range [0, maxStars]", z);
        this.b = i;
        this.c = f;
    }

    @Override // defpackage.tf3
    public final boolean b() {
        return this.c != -1.0f;
    }

    @Override // defpackage.tf3
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(tf3.a, 2);
        bundle.putInt(d, this.b);
        bundle.putFloat(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xz3)) {
            return false;
        }
        xz3 xz3Var = (xz3) obj;
        return this.b == xz3Var.b && this.c == xz3Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Float.valueOf(this.c)});
    }

    public xz3(int i) {
        r26.b("maxStars must be a positive integer", i > 0);
        this.b = i;
        this.c = -1.0f;
    }
}
