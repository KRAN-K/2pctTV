package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hk extends Exception {
    public final int R;
    public final boolean S;
    public final mc1 T;

    public hk(int i, mc1 mc1Var, boolean z) {
        super(cd2.l(i, "AudioTrack write failed: "));
        this.S = z;
        this.R = i;
        this.T = mc1Var;
    }
}
