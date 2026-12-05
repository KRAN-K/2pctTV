package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lm {
    public final zs0 a;
    public final List b;
    public final int c;
    public final int d;
    public final e01 e;

    public lm(zs0 zs0Var, List list, int i, int i2, e01 e01Var) {
        this.a = zs0Var;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = e01Var;
    }

    public static qc0 a(zs0 zs0Var) {
        qc0 qc0Var = new qc0(4);
        if (zs0Var == null) {
            throw new NullPointerException("Null surface");
        }
        qc0Var.S = zs0Var;
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            throw new NullPointerException("Null sharedSurfaces");
        }
        qc0Var.T = list;
        qc0Var.U = -1;
        qc0Var.V = -1;
        qc0Var.W = e01.d;
        return qc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lm)) {
            return false;
        }
        lm lmVar = (lm) obj;
        return this.a.equals(lmVar.a) && this.b.equals(lmVar.b) && this.c == lmVar.c && this.d == lmVar.d && this.e.equals(lmVar.e);
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * (-721379959)) ^ this.c) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode();
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.a + ", sharedSurfaces=" + this.b + ", physicalCameraId=null, mirrorMode=" + this.c + ", surfaceGroupId=" + this.d + ", dynamicRange=" + this.e + "}";
    }
}
