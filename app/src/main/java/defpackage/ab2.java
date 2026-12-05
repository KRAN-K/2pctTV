package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ab2 extends Exception {
    public final String R;
    public final boolean S;
    public final wa2 T;
    public final String U;

    public ab2(mc1 mc1Var, gb2 gb2Var, boolean z, int i) {
        this("Decoder init failed: [" + i + "], " + mc1Var, gb2Var, mc1Var.m, z, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i));
    }

    public ab2(String str, Throwable th, String str2, boolean z, wa2 wa2Var, String str3) {
        super(str, th);
        this.R = str2;
        this.S = z;
        this.T = wa2Var;
        this.U = str3;
    }
}
