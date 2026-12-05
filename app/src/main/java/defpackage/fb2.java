package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fb2 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public fb2(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == fb2.class) {
            fb2 fb2Var = (fb2) obj;
            if (TextUtils.equals(this.a, fb2Var.a) && this.b == fb2Var.b && this.c == fb2Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((sc0.c(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
