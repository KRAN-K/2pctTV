package defpackage;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lo5 extends gq5 {
    @Override // defpackage.gq5
    public final void a() {
        if (this.a.m) {
            c();
            return;
        }
        synchronized (this.d) {
            this.d.m((String) this.e.invoke(null, this.a.a));
        }
    }

    @Override // defpackage.gq5
    public final void b() {
        sm5 sm5Var = this.a;
        if (sm5Var.p) {
            super.b();
        } else if (sm5Var.m) {
            c();
        }
    }

    public final void c() {
        Future future;
        sm5 sm5Var = this.a;
        AdvertisingIdClient advertisingIdClient = null;
        if (sm5Var.g) {
            if (sm5Var.f == null && (future = sm5Var.h) != null) {
                try {
                    future.get(2000L, TimeUnit.MILLISECONDS);
                    sm5Var.h = null;
                } catch (InterruptedException | ExecutionException unused) {
                } catch (TimeoutException unused2) {
                    sm5Var.h.cancel(true);
                }
            }
            advertisingIdClient = sm5Var.f;
        }
        if (advertisingIdClient == null) {
            return;
        }
        try {
            AdvertisingIdClient.Info info = advertisingIdClient.getInfo();
            String strB = ym5.b(info.getId());
            if (strB != null) {
                synchronized (this.d) {
                    try {
                        this.d.m(strB);
                        sb6 sb6Var = this.d;
                        boolean zIsLimitAdTrackingEnabled = info.isLimitAdTrackingEnabled();
                        if (sb6Var.T) {
                            sb6Var.h();
                            sb6Var.T = false;
                        }
                        uc5.S((uc5) sb6Var.S, zIsLimitAdTrackingEnabled);
                        sb6 sb6Var2 = this.d;
                        if (sb6Var2.T) {
                            sb6Var2.h();
                            sb6Var2.T = false;
                        }
                        uc5.b0((uc5) sb6Var2.S);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (IOException unused3) {
        }
    }

    @Override // defpackage.gq5, java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        b();
        return null;
    }
}
