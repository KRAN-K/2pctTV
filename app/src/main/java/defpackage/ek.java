package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ek extends Exception {
    public final int R;
    public final boolean S;
    public final mc1 T;

    /* JADX WARN: Illegal instructions before constructor call */
    public ek(int i, int i2, int i3, int i4, mc1 mc1Var, boolean z, RuntimeException runtimeException) {
        StringBuilder sbK = sc0.k(i, i2, "AudioTrack init failed ", " Config(", ", ");
        sc0.t(sbK, i3, ", ", i4, ") ");
        sbK.append(mc1Var);
        sbK.append(z ? " (recoverable)" : "");
        super(sbK.toString(), runtimeException);
        this.R = i;
        this.S = z;
        this.T = mc1Var;
    }
}
