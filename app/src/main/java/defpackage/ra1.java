package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ra1 extends lu {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(h02.a);

    @Override // defpackage.h02
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.h02
    public final boolean equals(Object obj) {
        return obj instanceof ra1;
    }

    @Override // defpackage.h02
    public final int hashCode() {
        return 1572326941;
    }
}
