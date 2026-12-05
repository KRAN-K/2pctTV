package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wj1 implements Choreographer.FrameCallback {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ Object S;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        int i = this.R;
        Object obj = this.S;
        switch (i) {
            case 0:
                yr0 yr0Var = jw0.a;
                ((f40) obj).D(r72.a, Long.valueOf(j));
                break;
            default:
                (Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new fd((Context) obj, 2), new Random().nextInt(Math.max(1000, 1)) + 5000);
                break;
        }
    }
}
