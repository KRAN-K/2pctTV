package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lh6 extends rd5 {
    public final AtomicReference f;
    public final ui3 g;

    public lh6(ni6 ni6Var) {
        this.f = new AtomicReference(ni6Var);
        this.g = new ui3(ni6Var.getLooper(), 4);
    }

    @Override // defpackage.ud5
    public final void V(int i) {
        ni6 ni6Var = null;
        ni6 ni6Var2 = (ni6) this.f.getAndSet(null);
        if (ni6Var2 != null) {
            ni6Var2.e0 = -1;
            ni6Var2.f0 = -1;
            ni6Var2.R = null;
            ni6Var2.Y = null;
            ni6Var2.c0 = 0.0d;
            ni6Var2.d();
            ni6Var2.Z = false;
            ni6Var2.d0 = null;
            ni6Var = ni6Var2;
        }
        if (ni6Var == null) {
            return;
        }
        ni6.k0.a("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
        if (i != 0) {
            ni6Var.triggerConnectionSuspended(2);
        }
    }

    @Override // defpackage.ud5
    public final void W(String str, String str2) {
        ni6 ni6Var = (ni6) this.f.get();
        if (ni6Var == null) {
            return;
        }
        ni6.k0.a("Receive (type=text, ns=%s) %s", str, str2);
        this.g.post(new xh0(ni6Var, str, str2, 7));
    }

    @Override // defpackage.ud5
    public final void X() {
        ni6.k0.a("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // defpackage.ud5
    public final void Y(bg bgVar, String str, String str2, boolean z) {
        ni6 ni6Var = (ni6) this.f.get();
        if (ni6Var == null) {
            return;
        }
        ni6Var.R = bgVar;
        ni6Var.g0 = bgVar.R;
        ni6Var.h0 = str2;
        ni6Var.Y = str;
        synchronized (ni6.l0) {
        }
    }

    @Override // defpackage.ud5
    public final void Z(int i) {
        if (((ni6) this.f.get()) == null) {
            return;
        }
        synchronized (ni6.l0) {
        }
    }

    @Override // defpackage.ud5
    public final void a0(long j) {
        ni6 ni6Var = (ni6) this.f.get();
        if (ni6Var == null) {
            return;
        }
        ni6.b(ni6Var, j);
    }

    @Override // defpackage.ud5
    public final void b(int i) {
        if (((ni6) this.f.get()) == null) {
            return;
        }
        synchronized (ni6.m0) {
        }
    }

    @Override // defpackage.ud5
    public final void b0(y95 y95Var) {
        ni6 ni6Var = (ni6) this.f.get();
        if (ni6Var == null) {
            return;
        }
        ni6.k0.a("onApplicationStatusChanged", new Object[0]);
        this.g.post(new kg1(ni6Var, y95Var, 20));
    }

    @Override // defpackage.ud5
    public final void c0(la5 la5Var) {
        ni6 ni6Var = (ni6) this.f.get();
        if (ni6Var == null) {
            return;
        }
        ni6.k0.a("onDeviceStatusChanged", new Object[0]);
        this.g.post(new lg1(ni6Var, la5Var, 21));
    }

    @Override // defpackage.ud5
    public final void u0(String str, byte[] bArr) {
        if (((ni6) this.f.get()) == null) {
            return;
        }
        ni6.k0.a("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // defpackage.ud5
    public final void zzd(int i) {
        ni6 ni6Var = (ni6) this.f.get();
        if (ni6Var == null) {
            return;
        }
        ni6Var.g0 = null;
        ni6Var.h0 = null;
        synchronized (ni6.m0) {
        }
        if (ni6Var.T != null) {
            this.g.post(new ps(ni6Var, i, 9));
        }
    }

    @Override // defpackage.ud5
    public final void zzg(int i) {
        if (((ni6) this.f.get()) == null) {
            return;
        }
        synchronized (ni6.m0) {
        }
    }

    @Override // defpackage.ud5
    public final void zzm(int i, long j) {
        ni6 ni6Var = (ni6) this.f.get();
        if (ni6Var == null) {
            return;
        }
        ni6.b(ni6Var, j);
    }

    @Override // defpackage.ud5
    public final void s0(int i) {
    }

    @Override // defpackage.ud5
    public final void zzi(int i) {
    }
}
