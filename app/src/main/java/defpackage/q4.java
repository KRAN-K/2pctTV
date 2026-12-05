package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q4 implements Runnable {
    public final /* synthetic */ int R;
    public final Runnable S;

    public /* synthetic */ q4(Runnable runnable, int i) {
        this.R = i;
        this.S = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                Process.setThreadPriority(10);
                this.S.run();
                break;
            case 1:
                try {
                    this.S.run();
                } catch (Exception e) {
                    gj5.b("Executor", "Background execution failure.", e);
                    return;
                }
                break;
            default:
                this.S.run();
                break;
        }
    }
}
