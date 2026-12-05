package defpackage;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class gg2 {
    public final ai2 a;
    public final int b;
    public final int c;
    public final fg2 d;
    public final Bundle e;

    public gg2(ai2 ai2Var, int i, int i2, boolean z, fg2 fg2Var, Bundle bundle) {
        this.a = ai2Var;
        this.b = i;
        this.c = i2;
        this.d = fg2Var;
        this.e = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gg2)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        gg2 gg2Var = (gg2) obj;
        fg2 fg2Var = gg2Var.d;
        fg2 fg2Var2 = this.d;
        return (fg2Var2 == null && fg2Var == null) ? this.a.equals(gg2Var.a) : lw4.a(fg2Var2, fg2Var);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.d, this.a});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        ai2 ai2Var = this.a;
        sb.append(ai2Var.a.a);
        sb.append(", uid=");
        return sc0.h(sb, ai2Var.a.c, "})");
    }
}
