package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class li0 {
    public static final li0 i = new li0(1, false, false, false, false, -1, -1, n21.R);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final Set h;

    public li0(int i2, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        sc0.o(i2, "requiredNetworkType");
        xv1.f(set, "contentUriTriggers");
        this.a = i2;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j;
        this.g = j2;
        this.h = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !li0.class.equals(obj.getClass())) {
            return false;
        }
        li0 li0Var = (li0) obj;
        if (this.b == li0Var.b && this.c == li0Var.c && this.d == li0Var.d && this.e == li0Var.e && this.f == li0Var.f && this.g == li0Var.g && this.a == li0Var.a) {
            return xv1.a(this.h, li0Var.h);
        }
        return false;
    }

    public final int hashCode() {
        int iB = ((((((((t00.B(this.a) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iB + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return this.h.hashCode() + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + cd2.C(this.a) + ", requiresCharging=" + this.b + ", requiresDeviceIdle=" + this.c + ", requiresBatteryNotLow=" + this.d + ", requiresStorageNotLow=" + this.e + ", contentTriggerUpdateDelayMillis=" + this.f + ", contentTriggerMaxDelayMillis=" + this.g + ", contentUriTriggers=" + this.h + ", }";
    }

    public li0(li0 li0Var) {
        xv1.f(li0Var, "other");
        this.b = li0Var.b;
        this.c = li0Var.c;
        this.a = li0Var.a;
        this.d = li0Var.d;
        this.e = li0Var.e;
        this.h = li0Var.h;
        this.f = li0Var.f;
        this.g = li0Var.g;
    }
}
