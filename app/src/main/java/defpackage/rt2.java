package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rt2 extends wl3 {
    public final tj2 S;
    public final long T;

    public rt2(tj2 tj2Var, long j) {
        this.S = tj2Var;
        this.T = j;
    }

    @Override // defpackage.wl3
    public final long f() {
        return this.T;
    }

    @Override // defpackage.wl3
    public final tj2 k() {
        return this.S;
    }

    @Override // defpackage.wl3
    public final rx n() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
