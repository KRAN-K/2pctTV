package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class om3 {
    public static final om3 d = new om3(0, false, false);
    public static final om3 e = new om3(500, true, false);
    public static final om3 f;
    public final long a;
    public final boolean b;
    public final boolean c;

    static {
        new om3(100L, true, false);
        f = new om3(0L, false, true);
    }

    public om3(long j, boolean z, boolean z2) {
        this.b = z;
        this.a = j;
        if (z2) {
            n26.a("shouldRetry must be false when completeWithoutFailure is set to true", !z);
        }
        this.c = z2;
    }
}
