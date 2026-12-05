package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class io2 implements e40, x25 {
    public final f40 R;
    public final /* synthetic */ jo2 S;

    public io2(jo2 jo2Var, f40 f40Var) {
        this.S = jo2Var;
        this.R = f40Var;
    }

    @Override // defpackage.e40
    public final boolean a() {
        return this.R.a();
    }

    @Override // defpackage.x25
    public final void b(dr3 dr3Var, int i) {
        this.R.b(dr3Var, i);
    }

    @Override // defpackage.e40
    public final y11 c(Object obj, df1 df1Var) {
        jo2 jo2Var = this.S;
        ho2 ho2Var = new ho2(jo2Var, this, 1);
        y11 y11VarF = this.R.F((pu4) obj, ho2Var);
        if (y11VarF != null) {
            jo2.h.set(jo2Var, null);
        }
        return y11VarF;
    }

    @Override // defpackage.e40
    public final void e(Object obj, df1 df1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = jo2.h;
        jo2 jo2Var = this.S;
        atomicReferenceFieldUpdater.set(jo2Var, null);
        this.R.e(pu4.a, new ho2(jo2Var, this, 0));
    }

    @Override // defpackage.qj0
    public final kk0 getContext() {
        return this.R.V;
    }

    @Override // defpackage.e40
    public final boolean i() {
        return this.R.i();
    }

    @Override // defpackage.e40
    public final void m(Object obj) {
        this.R.m(obj);
    }

    @Override // defpackage.qj0
    public final void resumeWith(Object obj) {
        this.R.resumeWith(obj);
    }
}
