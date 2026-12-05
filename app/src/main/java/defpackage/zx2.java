package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zx2 extends tf3 {
    public static final String c;
    public final float b;

    static {
        int i = lw4.a;
        c = Integer.toString(1, 36);
    }

    public zx2() {
        this.b = -1.0f;
    }

    @Override // defpackage.tf3
    public final boolean b() {
        return this.b != -1.0f;
    }

    @Override // defpackage.tf3
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(tf3.a, 1);
        bundle.putFloat(c, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zx2) {
            return this.b == ((zx2) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.b)});
    }

    public zx2(float f) {
        r26.b("percent must be in the range of [0, 100]", f >= 0.0f && f <= 100.0f);
        this.b = f;
    }
}
