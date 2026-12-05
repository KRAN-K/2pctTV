package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b0 extends nx1 implements qj0, sk0 {
    public final kk0 T;

    public b0(kk0 kk0Var, boolean z) {
        super(z);
        O((dx1) kk0Var.K(df6.Y));
        this.T = kk0Var.J(this);
    }

    @Override // defpackage.nx1
    public final void N(ke0 ke0Var) {
        d86.b(this.T, ke0Var);
    }

    @Override // defpackage.nx1
    public final void W(Object obj) {
        if (!(obj instanceof ie0)) {
            d0(obj);
            return;
        }
        ie0 ie0Var = (ie0) obj;
        c0(ie0.b.get(ie0Var) != 0, ie0Var.a);
    }

    public final void e0(vk0 vk0Var, b0 b0Var, rf1 rf1Var) {
        Object objInvoke;
        int iOrdinal = vk0Var.ordinal();
        if (iOrdinal == 0) {
            e66.a(rf1Var, b0Var, this);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                xv1.f(rf1Var, "<this>");
                bv2.d(bv2.a(b0Var, this, rf1Var)).resumeWith(pu4.a);
                return;
            }
            if (iOrdinal != 3) {
                throw new ke0();
            }
            try {
                kk0 kk0Var = this.T;
                Object objD = nk5.d(kk0Var, null);
                try {
                    if (rf1Var instanceof nr) {
                        ft4.b(2, rf1Var);
                        objInvoke = rf1Var.invoke(b0Var, this);
                    } else {
                        objInvoke = bv2.e(rf1Var, b0Var, this);
                    }
                    nk5.c(kk0Var, objD);
                    if (objInvoke != tk0.R) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th) {
                    nk5.c(kk0Var, objD);
                    throw th;
                }
            } catch (Throwable th2) {
                resumeWith(o56.a(th2));
            }
        }
    }

    @Override // defpackage.sk0
    public final kk0 g() {
        return this.T;
    }

    @Override // defpackage.qj0
    public final kk0 getContext() {
        return this.T;
    }

    @Override // defpackage.qj0
    public final void resumeWith(Object obj) {
        Throwable thA = em3.a(obj);
        if (thA != null) {
            obj = new ie0(false, thA);
        }
        Object objS = S(obj);
        if (objS == ki5.b) {
            return;
        }
        s(objS);
    }

    @Override // defpackage.nx1
    public final String y() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void d0(Object obj) {
    }

    public void c0(boolean z, Throwable th) {
    }
}
