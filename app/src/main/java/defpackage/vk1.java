package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class vk1 extends tf3 {
    public static final String d;
    public static final String e;
    public final boolean b;
    public final boolean c;

    static {
        int i = lw4.a;
        d = Integer.toString(1, 36);
        e = Integer.toString(2, 36);
    }

    public vk1() {
        this.b = false;
        this.c = false;
    }

    @Override // defpackage.tf3
    public final boolean b() {
        return this.b;
    }

    @Override // defpackage.tf3
    public final Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(tf3.a, 0);
        bundle.putBoolean(d, this.b);
        bundle.putBoolean(e, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vk1)) {
            return false;
        }
        vk1 vk1Var = (vk1) obj;
        return this.c == vk1Var.c && this.b == vk1Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public vk1(boolean z) {
        this.b = true;
        this.c = z;
    }
}
