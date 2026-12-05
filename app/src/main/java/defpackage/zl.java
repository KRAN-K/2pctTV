package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zl implements rs1 {
    public final x84 a;
    public final long b;
    public final int c;
    public final Matrix d;

    public zl(x84 x84Var, long j, int i, Matrix matrix) {
        if (x84Var == null) {
            throw new NullPointerException("Null tagBundle");
        }
        this.a = x84Var;
        this.b = j;
        this.c = i;
        this.d = matrix;
    }

    @Override // defpackage.rs1
    public final x84 a() {
        return this.a;
    }

    @Override // defpackage.rs1
    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zl) {
            zl zlVar = (zl) obj;
            if (this.a.equals(zlVar.a) && this.b == zlVar.b && this.c == zlVar.c && this.d.equals(zlVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return ((((iHashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.a + ", timestamp=" + this.b + ", rotationDegrees=" + this.c + ", sensorToBufferTransformMatrix=" + this.d + "}";
    }
}
