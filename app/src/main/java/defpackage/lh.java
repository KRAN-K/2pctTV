package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lh extends Thread {
    public final /* synthetic */ int R = 0;

    public /* synthetic */ lh(String str) {
        super(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                break;
            default:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                ReentrantLock reentrantLock = oh.h;
                reentrantLock.lock();
                try {
                    oh ohVarA = s26.a();
                    if (ohVarA == oh.l) {
                        oh.l = null;
                        return;
                    } else {
                        reentrantLock.unlock();
                        if (ohVarA != null) {
                            ohVarA.j();
                        }
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    public /* synthetic */ lh(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
