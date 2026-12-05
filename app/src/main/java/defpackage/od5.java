package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class od5 extends pd5 implements Serializable {
    public static final od5 S = new od5(0);
    public volatile long R;

    public od5(long j) {
        this.R = j;
    }

    public static od5 a(long j) {
        return j == 0 ? S : new od5(j);
    }

    public static od5 b(long j) {
        return new od5(kh5.c(3600000, j));
    }
}
