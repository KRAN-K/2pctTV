package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lw5 extends ew5 {
    public final Object R;

    public lw5(Object obj) {
        this.R = obj;
    }

    @Override // defpackage.ew5
    public final ew5 a(aw5 aw5Var) {
        return new lw5(aw5Var.zza(this.R));
    }

    @Override // defpackage.ew5
    public final Object b() {
        return this.R;
    }

    @Override // defpackage.ew5
    public final Object c(Serializable serializable) {
        return this.R;
    }

    @Override // defpackage.ew5
    public final boolean d() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lw5) {
            return this.R.equals(((lw5) obj).R);
        }
        return false;
    }

    public final int hashCode() {
        return this.R.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.R + ")";
    }
}
