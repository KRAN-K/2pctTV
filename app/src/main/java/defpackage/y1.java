package defpackage;

import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y1 extends of3 {
    @Override // defpackage.of3
    public final int a(int i) {
        return ((-i) >> 31) & (e().nextInt() >>> (32 - i));
    }

    @Override // defpackage.of3
    public final int b() {
        return e().nextInt();
    }

    @Override // defpackage.of3
    public final int c(int i) {
        return e().nextInt(i);
    }

    public abstract Random e();
}
