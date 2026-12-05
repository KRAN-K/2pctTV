package defpackage;

import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface xv4 extends c94, ss1 {
    public static final pl F = new pl("camerax.core.useCase.defaultSessionConfig", it3.class, null);
    public static final pl G = new pl("camerax.core.useCase.defaultCaptureConfig", n40.class, null);
    public static final pl H = new pl("camerax.core.useCase.sessionConfigUnpacker", i10.class, null);
    public static final pl I = new pl("camerax.core.useCase.captureConfigUnpacker", c10.class, null);
    public static final pl J;
    public static final pl K;
    public static final pl L;
    public static final pl M;
    public static final pl N;
    public static final pl O;
    public static final pl P;

    static {
        Class cls = Integer.TYPE;
        J = new pl("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        K = new pl("camerax.core.useCase.targetFrameRate", Range.class, null);
        Class cls2 = Boolean.TYPE;
        L = new pl("camerax.core.useCase.zslDisabled", cls2, null);
        M = new pl("camerax.core.useCase.highResolutionDisabled", cls2, null);
        N = new pl("camerax.core.useCase.captureType", zv4.class, null);
        O = new pl("camerax.core.useCase.previewStabilizationMode", cls, null);
        P = new pl("camerax.core.useCase.videoStabilizationMode", cls, null);
    }

    default int B() {
        return ((Integer) b(O, 0)).intValue();
    }

    default zv4 x() {
        return (zv4) e(N);
    }
}
