package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m51 extends mk0 {
    public static final /* synthetic */ int W = 0;
    public long T;
    public boolean U;
    public kg V;

    public final void X(boolean z) {
        long j = this.T - (z ? 4294967296L : 1L);
        this.T = j;
        if (j <= 0 && this.U) {
            shutdown();
        }
    }

    public final void Y(iw0 iw0Var) {
        kg kgVar = this.V;
        if (kgVar == null) {
            kgVar = new kg();
            this.V = kgVar;
        }
        kgVar.addLast(iw0Var);
    }

    public abstract Thread Z();

    public final void a0(boolean z) {
        this.T = (z ? 4294967296L : 1L) + this.T;
        if (z) {
            return;
        }
        this.U = true;
    }

    public abstract long b0();

    public final boolean c0() {
        kg kgVar = this.V;
        if (kgVar == null) {
            return false;
        }
        iw0 iw0Var = (iw0) (kgVar.isEmpty() ? null : kgVar.removeFirst());
        if (iw0Var == null) {
            return false;
        }
        iw0Var.run();
        return true;
    }

    public void d0(long j, j51 j51Var) {
        kq0.a0.h0(j, j51Var);
    }

    public abstract void shutdown();
}
