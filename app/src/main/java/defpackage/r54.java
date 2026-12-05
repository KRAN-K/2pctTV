package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r54 {
    public final Object a = new Object();
    public final Size b;
    public final e01 c;
    public final x20 d;
    public final boolean e;
    public final zz f;
    public final wz g;
    public final zz h;
    public final wz i;
    public final wz j;
    public final it1 k;
    public tm l;
    public q54 m;
    public Executor n;

    static {
        Range range = nm.f;
    }

    public r54(Size size, x20 x20Var, boolean z, e01 e01Var, f54 f54Var) {
        this.b = size;
        this.d = x20Var;
        this.e = z;
        this.c = e01Var;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        final int i = 0;
        zz zzVarA = f56.a(new xz() { // from class: n54
            @Override // defpackage.xz
            public final Object D(wz wzVar) {
                switch (i) {
                    case 0:
                        atomicReference.set(wzVar);
                        return str + "-cancellation";
                    case 1:
                        atomicReference.set(wzVar);
                        return str + "-status";
                    default:
                        atomicReference.set(wzVar);
                        return str + "-Surface";
                }
            }
        });
        wz wzVar = (wz) atomicReference.get();
        wzVar.getClass();
        this.j = wzVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        final int i2 = 1;
        zz zzVarA2 = f56.a(new xz() { // from class: n54
            @Override // defpackage.xz
            public final Object D(wz wzVar2) {
                switch (i2) {
                    case 0:
                        atomicReference2.set(wzVar2);
                        return str + "-cancellation";
                    case 1:
                        atomicReference2.set(wzVar2);
                        return str + "-status";
                    default:
                        atomicReference2.set(wzVar2);
                        return str + "-Surface";
                }
            }
        });
        this.h = zzVarA2;
        zzVarA2.a(new lg1(zzVarA2, new h93(16, wzVar, zzVarA, false), 0), a66.a());
        wz wzVar2 = (wz) atomicReference2.get();
        wzVar2.getClass();
        final AtomicReference atomicReference3 = new AtomicReference(null);
        final int i3 = 2;
        zz zzVarA3 = f56.a(new xz() { // from class: n54
            @Override // defpackage.xz
            public final Object D(wz wzVar3) {
                switch (i3) {
                    case 0:
                        atomicReference3.set(wzVar3);
                        return str + "-cancellation";
                    case 1:
                        atomicReference3.set(wzVar3);
                        return str + "-status";
                    default:
                        atomicReference3.set(wzVar3);
                        return str + "-Surface";
                }
            }
        });
        this.f = zzVarA3;
        wz wzVar3 = (wz) atomicReference3.get();
        wzVar3.getClass();
        this.g = wzVar3;
        it1 it1Var = new it1(this, size);
        this.k = it1Var;
        s42 s42VarF = di5.f(it1Var.e);
        zzVarA3.a(new lg1(zzVarA3, new l65(s42VarF, wzVar2, str, 26), 0), a66.a());
        s42VarF.a(new fs0(this, 1), a66.a());
        rv0 rv0VarA = a66.a();
        AtomicReference atomicReference4 = new AtomicReference(null);
        zz zzVarA4 = f56.a(new p00(this, atomicReference4, 27));
        zzVarA4.a(new lg1(zzVarA4, new qd1(f54Var, 28), 0), rv0VarA);
        wz wzVar4 = (wz) atomicReference4.get();
        wzVar4.getClass();
        this.i = wzVar4;
    }

    public final void a(final Surface surface, Executor executor, final si0 si0Var) {
        if (!this.g.a(surface)) {
            zz zzVar = this.f;
            if (!zzVar.isCancelled()) {
                n26.f(null, zzVar.S.isDone());
                try {
                    zzVar.get();
                    final int i = 0;
                    executor.execute(new Runnable() { // from class: o54
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    si0Var.accept(new sm(3, surface));
                                    break;
                                default:
                                    si0Var.accept(new sm(4, surface));
                                    break;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final int i2 = 1;
                    executor.execute(new Runnable() { // from class: o54
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    si0Var.accept(new sm(3, surface));
                                    break;
                                default:
                                    si0Var.accept(new sm(4, surface));
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        zz zzVar2 = this.h;
        zzVar2.a(new lg1(zzVar2, new k65(16, si0Var, surface, false), 0), executor);
    }

    public final void b(Executor executor, q54 q54Var) {
        tm tmVar;
        synchronized (this.a) {
            this.m = q54Var;
            this.n = executor;
            tmVar = this.l;
        }
        if (tmVar != null) {
            executor.execute(new m54(q54Var, tmVar, 1));
        }
    }

    public final void c() {
        this.g.b(new gk("Surface request will not complete."));
    }
}
