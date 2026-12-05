package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class fo {
    public final ArrayList a;
    public final long b;
    public final long c;
    public final int d;

    public fo(ArrayList arrayList, long j, long j2, int i) {
        this.a = arrayList;
        this.b = j;
        this.c = j2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fo)) {
            return false;
        }
        fo foVar = (fo) obj;
        return this.a.equals(foVar.a) && this.b == foVar.b && this.c == foVar.c && this.d == foVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + cd2.h(this.c, cd2.h(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PollResponse(notifications=");
        sb.append(this.a);
        sb.append(", libVer=");
        sb.append(this.b);
        sb.append(", cfgVer=");
        sb.append(this.c);
        sb.append(", profile=");
        return sc0.h(sb, this.d, ")");
    }
}
