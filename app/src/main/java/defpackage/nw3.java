package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nw3 implements j83 {
    public final o72 a;
    public int b;
    public Bitmap.Config c;

    public nw3(o72 o72Var) {
        this.a = o72Var;
    }

    @Override // defpackage.j83
    public final void a() {
        this.a.V0(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nw3) {
            nw3 nw3Var = (nw3) obj;
            if (this.b == nw3Var.b && jw4.a(this.c, nw3Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 31;
        Bitmap.Config config = this.c;
        return i + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return ow3.c(this.b, this.c);
    }
}
