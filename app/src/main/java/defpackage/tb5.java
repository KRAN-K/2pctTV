package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class tb5 extends IOException {
    public static sb5 a() {
        return new sb5("Protocol message tag had invalid wire type.");
    }

    public static tb5 b() {
        return new tb5("Protocol message had invalid UTF-8.");
    }

    public static tb5 c() {
        return new tb5("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static tb5 d() {
        return new tb5("Failed to parse the message.");
    }

    public static tb5 e() {
        return new tb5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
