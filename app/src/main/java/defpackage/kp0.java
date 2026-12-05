package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kp0 implements Executor {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ kp0(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.R) {
            case 0:
                ((Handler) this.S).post(runnable);
                break;
            case 1:
                ((nf2) this.S).post(runnable);
                break;
            default:
                lw4.U(((ih2) this.S).l, runnable);
                break;
        }
    }
}
