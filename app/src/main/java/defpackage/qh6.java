package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qh6 implements ci6 {
    public final je6 a;
    public final ti6 b;
    public final nf6 c;

    public qh6(ti6 ti6Var, nf6 nf6Var, je6 je6Var) {
        this.b = ti6Var;
        this.c = nf6Var;
        this.a = je6Var;
    }

    @Override // defpackage.ci6
    public final void a(Object obj) {
        this.b.getClass();
        ri6 ri6Var = ((xf6) obj).zzc;
        if (ri6Var.d) {
            ri6Var.d = false;
        }
        throw sc0.d(obj);
    }

    @Override // defpackage.ci6
    public final void b(Object obj, Object obj2) {
        ei6.o(this.b, obj, obj2);
    }

    @Override // defpackage.ci6
    public final boolean c(Object obj) {
        this.c.getClass();
        cd2.z(obj);
        throw null;
    }

    @Override // defpackage.ci6
    public final boolean d(xf6 xf6Var, xf6 xf6Var2) {
        this.b.getClass();
        return xf6Var.zzc.equals(xf6Var2.zzc);
    }

    @Override // defpackage.ci6
    public final int e(je6 je6Var) {
        this.b.getClass();
        ri6 ri6Var = ((xf6) je6Var).zzc;
        int i = ri6Var.c;
        if (i != -1) {
            return i;
        }
        ri6Var.c = 0;
        return 0;
    }

    @Override // defpackage.ci6
    public final int f(xf6 xf6Var) {
        this.b.getClass();
        xf6Var.zzc.getClass();
        return 506991;
    }

    @Override // defpackage.ci6
    public final void g(Object obj, j85 j85Var) {
        this.c.getClass();
        cd2.z(obj);
        throw null;
    }

    @Override // defpackage.ci6
    public final xf6 zzc() {
        je6 je6Var = this.a;
        return je6Var instanceof xf6 ? (xf6) ((xf6) je6Var).h(4, null) : ((vf6) ((xf6) je6Var).h(5, null)).b();
    }
}
