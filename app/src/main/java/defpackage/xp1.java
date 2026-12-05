package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xp1 extends zp1 {
    public final /* synthetic */ int d;
    public final oz e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xp1(mk3 mk3Var, lz lzVar, xj0 xj0Var, oz ozVar, int i) {
        super(mk3Var, lzVar, xj0Var);
        this.d = i;
        this.e = ozVar;
    }

    @Override // defpackage.zp1
    public final Object a(st2 st2Var, Object[] objArr) {
        int i = this.d;
        oz ozVar = this.e;
        switch (i) {
            case 0:
                return ozVar.f(st2Var);
            default:
                mz mzVar = (mz) ozVar.f(st2Var);
                qj0 qj0Var = (qj0) objArr[objArr.length - 1];
                try {
                    f40 f40Var = new f40(1, bv2.d(qj0Var));
                    f40Var.u();
                    f40Var.w(new n02(mzVar, 2));
                    mzVar.d(new p02(f40Var));
                    Object objT = f40Var.t();
                    tk0 tk0Var = tk0.R;
                    return objT;
                } catch (Exception e) {
                    yh5.d(e, qj0Var);
                    return tk0.R;
                }
        }
    }
}
