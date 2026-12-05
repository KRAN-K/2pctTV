package defpackage;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x7 implements ThreadFactory {
    public final /* synthetic */ int a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                Thread thread = new Thread(runnable, "ad-dns-proxy");
                thread.setDaemon(true);
                thread.setUncaughtExceptionHandler(new a8());
                return thread;
            case 1:
                Thread thread2 = new Thread(runnable, "cb-ka");
                thread2.setDaemon(true);
                return thread2;
            default:
                Thread thread3 = new Thread(new j73(runnable, 10), "stream-listener");
                thread3.setDaemon(true);
                return thread3;
        }
    }
}
