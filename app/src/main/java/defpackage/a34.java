package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class a34 {
    public final long a;
    public final long b;
    public final CharSequence c;

    public a34(long j, long j2, CharSequence charSequence) {
        xv1.f(charSequence, "text");
        this.a = j;
        this.b = j2;
        this.c = charSequence;
    }

    public static a34 a(a34 a34Var, long j, long j2, CharSequence charSequence, int i) {
        if ((i & 1) != 0) {
            j = a34Var.a;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = a34Var.b;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            charSequence = a34Var.c;
        }
        CharSequence charSequence2 = charSequence;
        a34Var.getClass();
        xv1.f(charSequence2, "text");
        return new a34(j3, j4, charSequence2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a34)) {
            return false;
        }
        a34 a34Var = (a34) obj;
        return this.a == a34Var.a && this.b == a34Var.b && xv1.a(this.c, a34Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + cd2.h(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = t00.r("TimedCue(startMs=", this.a, ", endMs=");
        sbR.append(this.b);
        sbR.append(", text=");
        sbR.append((Object) this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
