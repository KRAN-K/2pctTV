package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class g04 implements Runnable {
    public static final Object Y = new Object();
    public final Executor R;
    public final gt2 S;
    public final AtomicReference U;
    public final AtomicBoolean T = new AtomicBoolean(true);
    public Object V = Y;
    public int W = -1;
    public boolean X = false;

    public g04(AtomicReference atomicReference, Executor executor, gt2 gt2Var) {
        this.U = atomicReference;
        this.R = executor;
        this.S = gt2Var;
    }

    public final void a(int i) {
        synchronized (this) {
            try {
                if (this.T.get()) {
                    if (i <= this.W) {
                        return;
                    }
                    this.W = i;
                    if (this.X) {
                        return;
                    }
                    this.X = true;
                    try {
                        this.R.execute(this);
                    } catch (Throwable unused) {
                        synchronized (this) {
                            this.X = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            try {
                if (!this.T.get()) {
                    this.X = false;
                    return;
                }
                Object obj = this.U.get();
                int i = this.W;
                while (true) {
                    if (!Objects.equals(this.V, obj)) {
                        this.V = obj;
                        if (obj instanceof mm) {
                            this.S.onError(null);
                        } else {
                            this.S.n(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i == this.W || !this.T.get()) {
                                break;
                                break;
                            } else {
                                obj = this.U.get();
                                i = this.W;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                this.X = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
