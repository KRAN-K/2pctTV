package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ls1 implements xv4, us1, iw1 {
    public static final pl S;
    public static final pl T;
    public static final pl U;
    public static final pl V;
    public static final pl W;
    public static final pl X;
    public static final pl Y;
    public static final pl Z;
    public static final pl a0;
    public final mv2 R;

    static {
        Class cls = Integer.TYPE;
        S = new pl("camerax.core.imageCapture.captureMode", cls, null);
        T = new pl("camerax.core.imageCapture.flashMode", cls, null);
        U = new pl("camerax.core.imageCapture.bufferFormat", Integer.class, null);
        V = new pl("camerax.core.imageCapture.outputFormat", Integer.class, null);
        W = new pl("camerax.core.imageCapture.imageReaderProxyProvider", at1.class, null);
        X = new pl("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE, null);
        Y = new pl("camerax.core.imageCapture.flashType", cls, null);
        Z = new pl("camerax.core.imageCapture.screenFlash", is1.class, null);
        a0 = new pl("camerax.core.useCase.isPostviewEnabled", Boolean.class, null);
    }

    public ls1(mv2 mv2Var) {
        this.R = mv2Var;
    }

    @Override // defpackage.zf3
    public final gg0 n() {
        return this.R;
    }

    @Override // defpackage.ss1
    public final int p() {
        return ((Integer) e(ss1.l)).intValue();
    }
}
