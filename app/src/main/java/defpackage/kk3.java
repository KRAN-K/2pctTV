package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kk3 extends Thread {
    public final int R;

    public kk3(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.R = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.R);
        super.run();
    }
}
