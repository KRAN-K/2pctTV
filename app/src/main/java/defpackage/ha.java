package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ha implements Executor {
    public final /* synthetic */ int R;
    public final Handler S;

    public /* synthetic */ ha(ui3 ui3Var) {
        this.R = 2;
        this.S = ui3Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.R) {
            case 0:
                this.S.post(runnable);
                break;
            case 1:
                this.S.post(runnable);
                break;
            default:
                this.S.post(runnable);
                break;
        }
    }

    public ha(int i) {
        this.R = i;
        switch (i) {
            case 1:
                this.S = new Handler(Looper.getMainLooper());
                break;
            default:
                this.S = new Handler(Looper.getMainLooper());
                break;
        }
    }
}
