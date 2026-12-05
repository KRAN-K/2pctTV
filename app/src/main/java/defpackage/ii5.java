package defpackage;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ii5 extends rd5 {
    public final /* synthetic */ mi5 f;

    public ii5(mi5 mi5Var) {
        this.f = mi5Var;
    }

    @Override // defpackage.ud5
    public final void V(int i) {
        mi5.i(this.f).post(new wh5(this, i, 0));
    }

    @Override // defpackage.ud5
    public final void W(String str, String str2) {
        mi5.w.a("Receive (type=text, ns=%s) %s", str, str2);
        mi5.i(this.f).post(new xh0(this, str, str2, 6));
    }

    @Override // defpackage.ud5
    public final void X() {
        mi5.w.a("Deprecated callback: \"onStatusReceived\"", new Object[0]);
    }

    @Override // defpackage.ud5
    public final void Y(bg bgVar, String str, String str2, boolean z) {
        mi5 mi5Var = this.f;
        mi5Var.j = bgVar;
        mi5Var.k = str;
        q96 q96Var = new q96(new Status(0, null, null, null), bgVar, str, str2, z);
        synchronized (mi5Var.h) {
            try {
                i94 i94Var = mi5Var.e;
                if (i94Var != null) {
                    i94Var.b(q96Var);
                }
                mi5Var.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ud5
    public final void Z(int i) {
        this.f.f(i);
    }

    @Override // defpackage.ud5
    public final void a0(long j) {
        mi5.b(this.f, j, 0);
    }

    @Override // defpackage.ud5
    public final void b(int i) {
        mi5.c(this.f, i);
    }

    @Override // defpackage.ud5
    public final void b0(y95 y95Var) {
        mi5.i(this.f).post(new kg1(this, y95Var, 15));
    }

    @Override // defpackage.ud5
    public final void c0(la5 la5Var) {
        mi5.i(this.f).post(new lg1(this, la5Var, 16));
    }

    @Override // defpackage.ud5
    public final void s0(int i) {
        mi5.i(this.f).post(new wh5(this, i, 3));
    }

    @Override // defpackage.ud5
    public final void u0(String str, byte[] bArr) {
        mi5.w.a("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // defpackage.ud5
    public final void zzd(int i) {
        mi5 mi5Var = this.f;
        mi5.c(mi5Var, i);
        if (mi5Var.t != null) {
            mi5.i(mi5Var).post(new wh5(this, i, 2));
        }
    }

    @Override // defpackage.ud5
    public final void zzg(int i) {
        mi5.c(this.f, i);
    }

    @Override // defpackage.ud5
    public final void zzi(int i) {
        mi5.i(this.f).post(new wh5(this, i, 1));
    }

    @Override // defpackage.ud5
    public final void zzm(int i, long j) {
        mi5.b(this.f, j, i);
    }
}
