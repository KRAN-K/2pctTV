package defpackage;

import com.streamflixreborn.streamflix.utils.TMDb3;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w02 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final long g;
    public final String h;

    public w02(String str, String str2, String str3, String str4, String str5, boolean z, long j, String str6) {
        xv1.f(str2, "label");
        xv1.f(str3, "balancer");
        xv1.f(str6, "detail");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
        this.g = j;
        this.h = str6;
    }

    public static w02 a(w02 w02Var, String str, boolean z, int i) {
        String str2 = w02Var.a;
        String str3 = w02Var.b;
        String str4 = w02Var.c;
        String str5 = w02Var.d;
        if ((i & 16) != 0) {
            str = w02Var.e;
        }
        String str6 = str;
        if ((i & 32) != 0) {
            z = w02Var.f;
        }
        long j = w02Var.g;
        String str7 = w02Var.h;
        w02Var.getClass();
        xv1.f(str2, "url");
        xv1.f(str3, "label");
        xv1.f(str4, "balancer");
        xv1.f(str5, "quality");
        xv1.f(str6, TMDb3.Params.Key.LANGUAGE);
        xv1.f(str7, "detail");
        return new w02(str2, str3, str4, str5, str6, z, j, str7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w02)) {
            return false;
        }
        w02 w02Var = (w02) obj;
        return xv1.a(this.a, w02Var.a) && xv1.a(this.b, w02Var.b) && xv1.a(this.c, w02Var.c) && xv1.a(this.d, w02Var.d) && xv1.a(this.e, w02Var.e) && this.f == w02Var.f && this.g == w02Var.g && xv1.a(this.h, w02Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + cd2.h(this.g, cd2.g(sc0.c(sc0.c(sc0.c(sc0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sbT = t00.t("Stream(url=", this.a, ", label=", this.b, ", balancer=");
        sc0.u(sbT, this.c, ", quality=", this.d, ", language=");
        sbT.append(this.e);
        sbT.append(", languageVerified=");
        sbT.append(this.f);
        sbT.append(", sizeBytes=");
        sbT.append(this.g);
        sbT.append(", detail=");
        sbT.append(this.h);
        sbT.append(")");
        return sbT.toString();
    }

    public /* synthetic */ w02(String str, String str2, String str3, String str4, String str5, long j, String str6, int i) {
        this(str, str2, str3, str4, str5, false, (i & 64) != 0 ? 0L : j, (i & 128) != 0 ? "" : str6);
    }
}
