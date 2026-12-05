package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y30 implements c94 {
    public static final pl S = new pl("camerax.core.appConfig.cameraFactoryProvider", d10.class, null);
    public static final pl T = new pl("camerax.core.appConfig.deviceSurfaceManagerProvider", e10.class, null);
    public static final pl U = new pl("camerax.core.appConfig.useCaseConfigFactoryProvider", f10.class, null);
    public static final pl V = new pl("camerax.core.appConfig.cameraExecutor", Executor.class, null);
    public static final pl W = new pl("camerax.core.appConfig.schedulerHandler", Handler.class, null);
    public static final pl X = new pl("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE, null);
    public static final pl Y = new pl("camerax.core.appConfig.availableCamerasLimiter", k30.class, null);
    public static final pl Z = new pl("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE, null);
    public static final pl a0 = new pl("camerax.core.appConfig.cameraProviderInitRetryPolicy", pm3.class, null);
    public static final pl b0 = new pl("camerax.core.appConfig.quirksSettings", re3.class, null);
    public final mv2 R;

    public y30(mv2 mv2Var) {
        this.R = mv2Var;
    }

    public final k30 d() {
        Object objE;
        try {
            objE = this.R.e(Y);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        return (k30) objE;
    }

    public final d10 j() {
        Object objE;
        try {
            objE = this.R.e(S);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        return (d10) objE;
    }

    public final long k() {
        pl plVar = Z;
        Object objE = -1L;
        mv2 mv2Var = this.R;
        mv2Var.getClass();
        try {
            objE = mv2Var.e(plVar);
        } catch (IllegalArgumentException unused) {
        }
        return ((Long) objE).longValue();
    }

    public final e10 l() {
        Object objE;
        try {
            objE = this.R.e(T);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        return (e10) objE;
    }

    public final f10 m() {
        Object objE;
        try {
            objE = this.R.e(U);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        return (f10) objE;
    }

    @Override // defpackage.zf3
    public final gg0 n() {
        return this.R;
    }
}
