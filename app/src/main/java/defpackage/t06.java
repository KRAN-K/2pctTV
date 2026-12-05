package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t06 extends vj5 {
    public final String f;
    public final int g;

    public t06(String str, int i) {
        this.f = str;
        this.g = i;
    }

    public final String toString() {
        String str;
        int i = this.g - 2;
        if (i == 1) {
            str = "TINK";
        } else if (i == 2) {
            str = "LEGACY";
        } else if (i != 3) {
            str = i != 4 ? "UNKNOWN" : "CRUNCHY";
        } else {
            str = "RAW";
        }
        return cd2.B("(typeUrl=", this.f, ", outputPrefixType=", str, ")");
    }
}
