package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yp1 extends zp1 {
    public final oz d;
    public final boolean e;

    public yp1(mk3 mk3Var, lz lzVar, xj0 xj0Var, oz ozVar, boolean z) {
        super(mk3Var, lzVar, xj0Var);
        this.d = ozVar;
        this.e = z;
    }

    @Override // defpackage.zp1
    public final Object a(st2 st2Var, Object[] objArr) {
        mz mzVar = (mz) this.d.f(st2Var);
        qj0 qj0Var = (qj0) objArr[objArr.length - 1];
        try {
            if (!this.e) {
                return yh5.a(mzVar, qj0Var);
            }
            xv1.d(mzVar, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
            return yh5.b(mzVar, qj0Var);
        } catch (LinkageError e) {
            throw e;
        } catch (ThreadDeath e2) {
            throw e2;
        } catch (VirtualMachineError e3) {
            throw e3;
        } catch (Throwable th) {
            yh5.d(th, qj0Var);
            return tk0.R;
        }
    }
}
