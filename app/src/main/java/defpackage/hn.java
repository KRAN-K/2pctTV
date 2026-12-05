package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hn extends ix1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(hn.class, Object.class, "_disposer$volatile");
    public final f40 V;
    public ow0 W;
    public final /* synthetic */ jn X;
    private volatile /* synthetic */ Object _disposer$volatile;

    public hn(jn jnVar, f40 f40Var) {
        this.X = jnVar;
        this.V = f40Var;
    }

    @Override // defpackage.sv1
    public final void b(Throwable th) {
        f40 f40Var = this.V;
        if (th != null) {
            f40Var.getClass();
            y11 y11VarF = f40Var.F(new ie0(false, th), null);
            if (y11VarF != null) {
                f40Var.m(y11VarF);
                in inVar = (in) Y.get(this);
                if (inVar != null) {
                    inVar.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = jn.b;
        jn jnVar = this.X;
        if (atomicIntegerFieldUpdater.decrementAndGet(jnVar) == 0) {
            at0[] at0VarArr = jnVar.a;
            ArrayList arrayList = new ArrayList(at0VarArr.length);
            for (at0 at0Var : at0VarArr) {
                arrayList.add(at0Var.f());
            }
            f40Var.resumeWith(arrayList);
        }
    }
}
