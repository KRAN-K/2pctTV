package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tk4 extends js3 {
    public final hy1 a;
    public final jj b;
    public final gt4 c;
    public final zs4 d;
    public final s14 e = new s14(4);
    public final boolean f;
    public volatile ys4 g;

    public tk4(hy1 hy1Var, jj jjVar, gt4 gt4Var, sk4 sk4Var, boolean z) {
        this.a = hy1Var;
        this.b = jjVar;
        this.c = gt4Var;
        this.d = sk4Var;
        this.f = z;
    }

    @Override // defpackage.js3
    public final ys4 a() {
        ys4 ys4Var = this.g;
        if (ys4Var != null) {
            return ys4Var;
        }
        ys4 ys4VarG = this.b.g(this.d, this.c);
        this.g = ys4VarG;
        return ys4VarG;
    }

    @Override // defpackage.ys4
    public final Object read(jz1 jz1Var) {
        hy1 hy1Var = this.a;
        if (hy1Var == null) {
            ys4 ys4VarG = this.g;
            if (ys4VarG == null) {
                ys4VarG = this.b.g(this.d, this.c);
                this.g = ys4VarG;
            }
            return ys4VarG.read(jz1Var);
        }
        ky1 ky1VarB = i76.b(jz1Var);
        if (this.f) {
            ky1VarB.getClass();
            if (ky1VarB instanceof xy1) {
                return null;
            }
        }
        return hy1Var.deserialize(ky1VarB, this.c.getType(), this.e);
    }

    @Override // defpackage.ys4
    public final void write(tz1 tz1Var, Object obj) {
        ys4 ys4VarG = this.g;
        if (ys4VarG == null) {
            ys4VarG = this.b.g(this.d, this.c);
            this.g = ys4VarG;
        }
        ys4VarG.write(tz1Var, obj);
    }
}
