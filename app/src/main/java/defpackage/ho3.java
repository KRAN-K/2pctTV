package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ho3 implements a81 {
    public final MessageDigest R;
    public final h04 S = new h04();

    public ho3(MessageDigest messageDigest) {
        this.R = messageDigest;
    }

    @Override // defpackage.a81
    public final h04 a() {
        return this.S;
    }
}
