package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ke1 implements dl0 {
    public static final boolean c;
    public final UUID a;
    public final byte[] b;

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    static {
        boolean z;
        if ("Amazon".equals(lw4.c)) {
            String str = lw4.d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        c = z;
    }

    public ke1(UUID uuid, byte[] bArr) {
        this.a = uuid;
        this.b = bArr;
    }
}
