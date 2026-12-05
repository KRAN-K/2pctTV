package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qm {
    public final Size a;
    public final Rect b;
    public final x20 c;
    public final int d;
    public final boolean e;

    public qm(Size size, Rect rect, x20 x20Var, int i, boolean z) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.b = rect;
        this.c = x20Var;
        this.d = i;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        x20 x20Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof qm) {
            qm qmVar = (qm) obj;
            x20 x20Var2 = qmVar.c;
            if (this.a.equals(qmVar.a) && this.b.equals(qmVar.b) && ((x20Var = this.c) != null ? x20Var.equals(x20Var2) : x20Var2 == null) && this.d == qmVar.d && this.e == qmVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        x20 x20Var = this.c;
        return ((((iHashCode ^ (x20Var == null ? 0 : x20Var.hashCode())) * 1000003) ^ this.d) * 1000003) ^ (this.e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraInputInfo{inputSize=");
        sb.append(this.a);
        sb.append(", inputCropRect=");
        sb.append(this.b);
        sb.append(", cameraInternal=");
        sb.append(this.c);
        sb.append(", rotationDegrees=");
        sb.append(this.d);
        sb.append(", mirroring=");
        return t00.q("}", sb, this.e);
    }
}
