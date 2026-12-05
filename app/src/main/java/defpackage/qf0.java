package defpackage;

import android.util.Base64;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qf0 implements m44 {
    public final /* synthetic */ int R;

    @Override // defpackage.m44
    public final Object get() {
        switch (this.R) {
            case 0:
                try {
                    Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    Object objInvoke = cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null);
                    objInvoke.getClass();
                    return (my4) objInvoke;
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
            case 1:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (executorServiceNewSingleThreadExecutor instanceof f52) {
                    return (f52) executorServiceNewSingleThreadExecutor;
                }
                return executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new tm2((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new qm2(executorServiceNewSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                wr0.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new lr0(new po0(), 50000, 50000, 2500, -1);
            default:
                throw new IllegalStateException();
        }
    }
}
