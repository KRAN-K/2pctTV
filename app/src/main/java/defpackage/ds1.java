package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ds1 implements xv4, us1, va4 {
    public static final pl S = new pl("camerax.core.imageAnalysis.backpressureStrategy", vr1.class, null);
    public static final pl T = new pl("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE, null);
    public static final pl U = new pl("camerax.core.imageAnalysis.imageReaderProxyProvider", at1.class, null);
    public static final pl V = new pl("camerax.core.imageAnalysis.outputImageFormat", xr1.class, null);
    public static final pl W = new pl("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class, null);
    public static final pl X = new pl("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class, null);
    public final mv2 R;

    public ds1(mv2 mv2Var) {
        this.R = mv2Var;
    }

    @Override // defpackage.zf3
    public final gg0 n() {
        return this.R;
    }

    @Override // defpackage.ss1
    public final int p() {
        return 35;
    }
}
