package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class xo5 implements mp5 {
    public final fj5 a;
    public final fr5 b;
    public final rk5 c;

    public xo5(fr5 fr5Var, rk5 rk5Var, fj5 fj5Var) {
        this.b = fr5Var;
        this.c = rk5Var;
        this.a = fj5Var;
    }

    @Override // defpackage.mp5
    public final void a(Object obj) {
        this.b.getClass();
        br5 br5Var = ((rl5) obj).zzc;
        if (br5Var.d) {
            br5Var.d = false;
        }
        throw sc0.d(obj);
    }

    @Override // defpackage.mp5
    public final void b(Object obj, Object obj2) {
        xp5.a(this.b, obj, obj2);
    }

    @Override // defpackage.mp5
    public final boolean c(Object obj) {
        this.c.getClass();
        cd2.z(obj);
        throw null;
    }

    @Override // defpackage.mp5
    public final boolean d(rl5 rl5Var, rl5 rl5Var2) {
        this.b.getClass();
        return rl5Var.zzc.equals(rl5Var2.zzc);
    }

    @Override // defpackage.mp5
    public final void e(Object obj, j85 j85Var) {
        this.c.getClass();
        cd2.z(obj);
        throw null;
    }

    @Override // defpackage.mp5
    public final int f(rl5 rl5Var) {
        this.b.getClass();
        rl5Var.zzc.getClass();
        return 506991;
    }

    @Override // defpackage.mp5
    public final int g(rl5 rl5Var) {
        this.b.getClass();
        br5 br5Var = rl5Var.zzc;
        int i = br5Var.c;
        if (i != -1) {
            return i;
        }
        br5Var.c = 0;
        return 0;
    }

    @Override // defpackage.mp5
    public final rl5 zzc() {
        fj5 fj5Var = this.a;
        return fj5Var instanceof rl5 ? (rl5) ((rl5) fj5Var).d(4) : ((ol5) ((rl5) fj5Var).d(5)).b();
    }
}
