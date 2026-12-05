package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jc5 implements qc5 {
    public final qa5 a;
    public final zc5 b;
    public final cb5 c;

    public jc5(zc5 zc5Var, cb5 cb5Var, qa5 qa5Var) {
        this.b = zc5Var;
        this.c = cb5Var;
        this.a = qa5Var;
    }

    @Override // defpackage.qc5
    public final void a(Object obj, byte[] bArr, int i, int i2, h30 h30Var) {
        hb5 hb5Var = (hb5) obj;
        if (hb5Var.zzc == yc5.f) {
            hb5Var.zzc = yc5.b();
        }
        throw sc0.d(obj);
    }

    @Override // defpackage.qc5
    public final boolean b(hb5 hb5Var, hb5 hb5Var2) {
        this.b.getClass();
        return hb5Var.zzc.equals(hb5Var2.zzc);
    }

    @Override // defpackage.qc5
    public final void c(Object obj, ka0 ka0Var, bb5 bb5Var) {
        this.b.getClass();
        hb5 hb5Var = (hb5) obj;
        if (hb5Var.zzc == yc5.f) {
            hb5Var.zzc = yc5.b();
        }
        throw sc0.d(obj);
    }

    @Override // defpackage.qc5
    public final int d(hb5 hb5Var) {
        this.b.getClass();
        return hb5Var.zzc.hashCode();
    }

    @Override // defpackage.qc5
    public final void e(Object obj, m35 m35Var) {
        this.c.getClass();
        cd2.z(obj);
        throw null;
    }

    @Override // defpackage.qc5
    public final void f(hb5 hb5Var, hb5 hb5Var2) {
        rc5.c(this.b, hb5Var, hb5Var2);
    }

    @Override // defpackage.qc5
    public final int zza(Object obj) {
        this.b.getClass();
        yc5 yc5Var = ((hb5) obj).zzc;
        int i = yc5Var.d;
        if (i != -1) {
            return i;
        }
        int iJ = 0;
        for (int i2 = 0; i2 < yc5Var.a; i2++) {
            int i3 = yc5Var.b[i2];
            va5 va5Var = (va5) yc5Var.c[i2];
            int iJ2 = ab5.j(8);
            int iF = va5Var.f();
            iJ += ab5.j(iF) + iF + ab5.j(24) + u95.m(i3 >>> 3, ab5.j(16), iJ2 + iJ2);
        }
        yc5Var.d = iJ;
        return iJ;
    }

    @Override // defpackage.qc5
    public final Object zze() {
        return ((gb5) ((hb5) this.a).l(5)).g();
    }

    @Override // defpackage.qc5
    public final void zzf(Object obj) {
        this.b.getClass();
        ((hb5) obj).zzc.e = false;
        throw sc0.d(obj);
    }

    @Override // defpackage.qc5
    public final boolean zzl(Object obj) {
        this.c.getClass();
        cd2.z(obj);
        throw null;
    }
}
