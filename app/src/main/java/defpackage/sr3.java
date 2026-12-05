package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sr3 {
    public static final y11 b;
    public static final y11 c;
    public static final y11 d;
    public static final y11 e;
    public static final int a = b86.c(100, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
    public static final int f = b86.c(16, 12, "kotlinx.coroutines.semaphore.segmentSize");

    static {
        int i = 4;
        b = new y11("PERMIT", i);
        c = new y11("TAKEN", i);
        d = new y11("BROKEN", i);
        e = new y11("CANCELLED", i);
    }
}
