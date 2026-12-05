package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class bx {
    public final boolean a;
    public final boolean b;

    public bx(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean a() {
        return this.a && this.b;
    }

    public final bx b() {
        if (a()) {
            return new bx(true, false);
        }
        return this.a ? new bx(true, true) : new bx(true, true);
    }

    public final bx c() {
        if (a()) {
            return new bx(false, true);
        }
        return this.b ? new bx(true, true) : new bx(true, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx)) {
            return false;
        }
        bx bxVar = (bx) obj;
        return this.a == bxVar.a && this.b == bxVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Types(movies=" + this.a + ", series=" + this.b + ")";
    }
}
