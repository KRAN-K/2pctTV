package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cm extends s62 {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final hq2 g;

    public cm(long j, Integer num, long j2, byte[] bArr, String str, long j3, hq2 hq2Var) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = hq2Var;
    }

    public final boolean equals(Object obj) {
        Integer num;
        String str;
        hq2 hq2Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof s62) {
            s62 s62Var = (s62) obj;
            cm cmVar = (cm) s62Var;
            hq2 hq2Var2 = cmVar.g;
            String str2 = cmVar.e;
            Integer num2 = cmVar.b;
            if (this.a == cmVar.a && ((num = this.b) != null ? num.equals(num2) : num2 == null) && this.c == cmVar.c) {
                if (Arrays.equals(this.d, s62Var instanceof cm ? ((cm) s62Var).d : cmVar.d) && ((str = this.e) != null ? str.equals(str2) : str2 == null) && this.f == cmVar.f && ((hq2Var = this.g) != null ? hq2Var.equals(hq2Var2) : hq2Var2 == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j2 = this.c;
        int iHashCode2 = (((iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.f;
        int i2 = (iHashCode3 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        hq2 hq2Var = this.g;
        return i2 ^ (hq2Var != null ? hq2Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }
}
