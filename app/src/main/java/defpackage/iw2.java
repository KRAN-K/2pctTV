package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class iw2 implements va0 {
    public final Class R;

    public iw2(Class cls) {
        xv1.f(cls, "jClass");
        this.R = cls;
    }

    @Override // defpackage.va0
    public final Class a() {
        return this.R;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iw2) {
            return xv1.a(this.R, ((iw2) obj).R);
        }
        return false;
    }

    public final int hashCode() {
        return this.R.hashCode();
    }

    public final String toString() {
        return this.R.toString() + " (Kotlin reflection is not available)";
    }
}
