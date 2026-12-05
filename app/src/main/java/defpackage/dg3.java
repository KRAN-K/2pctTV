package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dg3 implements Runnable {
    public final sz R;
    public volatile AtomicInteger S = new AtomicInteger(0);
    public final /* synthetic */ gg3 T;

    public dg3(gg3 gg3Var, sz szVar) {
        this.T = gg3Var;
        this.R = szVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ut2 ut2Var;
        String strConcat = "OkHttp ".concat(this.T.S.a.i());
        gg3 gg3Var = this.T;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            gg3Var.U.h();
            boolean z = false;
            try {
                try {
                    try {
                        this.R.r(gg3Var, gg3Var.i());
                        ut2Var = gg3Var.R;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            yy2 yy2Var = yy2.a;
                            yy2 yy2Var2 = yy2.a;
                            String str = "Callback failure for " + gg3.a(gg3Var);
                            yy2Var2.getClass();
                            yy2.i(str, 4, e);
                        } else {
                            this.R.x(gg3Var, e);
                        }
                        ut2Var = gg3Var.R;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        gg3Var.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            pa6.a(iOException, th);
                            this.R.x(gg3Var, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    gg3Var.R.R.J(this);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            ut2Var.R.J(this);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
