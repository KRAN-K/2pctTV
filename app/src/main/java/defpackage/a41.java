package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a41 implements al3 {
    public final boolean R;
    public final boolean S;
    public final al3 T;
    public final z31 U;
    public final h02 V;
    public int W;
    public boolean X;

    public a41(al3 al3Var, boolean z, boolean z2, h02 h02Var, z31 z31Var) {
        j26.c(al3Var, "Argument must not be null");
        this.T = al3Var;
        this.R = z;
        this.S = z2;
        this.V = h02Var;
        j26.c(z31Var, "Argument must not be null");
        this.U = z31Var;
    }

    public final synchronized void a() {
        if (this.X) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.W++;
    }

    @Override // defpackage.al3
    public final synchronized void b() {
        if (this.W > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.X) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.X = true;
        if (this.S) {
            this.T.b();
        }
    }

    @Override // defpackage.al3
    public final int c() {
        return this.T.c();
    }

    @Override // defpackage.al3
    public final Class d() {
        return this.T.d();
    }

    public final void e() {
        boolean z;
        synchronized (this) {
            int i = this.W;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.W = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            ((t31) this.U).d(this.V, this);
        }
    }

    @Override // defpackage.al3
    public final Object get() {
        return this.T.get();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.R + ", listener=" + this.U + ", key=" + this.V + ", acquired=" + this.W + ", isRecycled=" + this.X + ", resource=" + this.T + '}';
    }
}
