package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s34 {
    public final String a;

    public s34(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s34) && xv1.a(this.a, ((s34) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        return Boolean.hashCode(false) + ((str == null ? 0 : str.hashCode()) * 961);
    }

    public final String toString() {
        return cd2.p("Stream(url=", this.a, ", fpsMilli=null, wantHearingImpaired=false)");
    }
}
