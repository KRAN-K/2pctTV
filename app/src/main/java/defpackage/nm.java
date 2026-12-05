package defpackage;

import android.util.Range;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nm {
    public static final Range f = new Range(0, 0);
    public final Size a;
    public final e01 b;
    public final Range c;
    public final gg0 d;
    public final boolean e;

    public nm(Size size, e01 e01Var, Range range, gg0 gg0Var, boolean z) {
        this.a = size;
        this.b = e01Var;
        this.c = range;
        this.d = gg0Var;
        this.e = z;
    }

    public final qc0 a() {
        qc0 qc0Var = new qc0(5);
        qc0Var.S = this.a;
        qc0Var.T = this.b;
        qc0Var.U = this.c;
        qc0Var.V = this.d;
        qc0Var.W = Boolean.valueOf(this.e);
        return qc0Var;
    }

    public final boolean equals(Object obj) {
        gg0 gg0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof nm) {
            nm nmVar = (nm) obj;
            gg0 gg0Var2 = nmVar.d;
            if (this.a.equals(nmVar.a) && this.b.equals(nmVar.b) && this.c.equals(nmVar.c) && ((gg0Var = this.d) != null ? gg0Var.equals(gg0Var2) : gg0Var2 == null) && this.e == nmVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        gg0 gg0Var = this.d;
        return ((iHashCode ^ (gg0Var == null ? 0 : gg0Var.hashCode())) * 1000003) ^ (this.e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamSpec{resolution=");
        sb.append(this.a);
        sb.append(", dynamicRange=");
        sb.append(this.b);
        sb.append(", expectedFrameRateRange=");
        sb.append(this.c);
        sb.append(", implementationOptions=");
        sb.append(this.d);
        sb.append(", zslDisabled=");
        return t00.q("}", sb, this.e);
    }
}
