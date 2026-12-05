package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jl {
    public final int a;
    public final kl b;

    public jl(int i, kl klVar) {
        if (i == 0) {
            throw new NullPointerException("Null type");
        }
        this.a = i;
        this.b = klVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jl)) {
            return false;
        }
        jl jlVar = (jl) obj;
        kl klVar = jlVar.b;
        if (!t00.a(this.a, jlVar.a)) {
            return false;
        }
        kl klVar2 = this.b;
        if (klVar2 == null) {
            return klVar == null;
        }
        return klVar2.equals(klVar);
    }

    public final int hashCode() {
        int iB = (t00.B(this.a) ^ 1000003) * 1000003;
        kl klVar = this.b;
        return iB ^ (klVar == null ? 0 : klVar.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CameraState{type=");
        int i = this.a;
        if (i == 1) {
            str = "PENDING_OPEN";
        } else if (i == 2) {
            str = "OPENING";
        } else if (i == 3) {
            str = "OPEN";
        } else if (i != 4) {
            str = i != 5 ? "null" : "CLOSED";
        } else {
            str = "CLOSING";
        }
        sb.append(str);
        sb.append(", error=");
        sb.append(this.b);
        sb.append("}");
        return sb.toString();
    }
}
