package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ko {
    public final long a;
    public final String b;
    public final String c;
    public final String d;

    public ko(long j, String str, String str2, String str3) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ko)) {
            return false;
        }
        ko koVar = (ko) obj;
        return this.a == koVar.a && xv1.a(this.b, koVar.b) && xv1.a(this.c, koVar.c) && xv1.a(this.d, koVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + sc0.c(sc0.c(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PushNotification(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sc0.u(sb, ", body=", this.c, ", imageUrl=", this.d);
        sb.append(")");
        return sb.toString();
    }
}
