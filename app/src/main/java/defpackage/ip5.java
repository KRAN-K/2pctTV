package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ip5 extends gq5 {
    public final boolean h;

    public ip5(sm5 sm5Var, sb6 sb6Var, int i) {
        super(sm5Var, "RjfRn/7K/Mx2/M8Fl6a7u1D5niklht4X0VG1cOixOa4SuaPG6Qd7la4v6f0IM/MO", "cZ2qwY2ZIJRch325gepGJtH7dQ9IcqmfWvaHdfiFi6Y=", sb6Var, i, 61);
        this.h = sm5Var.q.a;
    }

    @Override // defpackage.gq5
    public final void a() {
        long jLongValue = ((Long) this.e.invoke(null, this.a.a, Boolean.valueOf(this.h))).longValue();
        synchronized (this.d) {
            sb6 sb6Var = this.d;
            if (sb6Var.T) {
                sb6Var.h();
                sb6Var.T = false;
            }
            uc5.G((uc5) sb6Var.S, jLongValue);
        }
    }
}
