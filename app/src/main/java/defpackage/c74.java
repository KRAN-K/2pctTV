package defpackage;

import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c74 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ e74 S;
    public final /* synthetic */ e74 T;

    public /* synthetic */ c74(e74 e74Var, e74 e74Var2, int i) {
        this.R = i;
        this.S = e74Var;
        this.T = e74Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                e74 e74Var = this.S;
                e74 e74Var2 = this.T;
                jl2 jl2Var = e74Var.b;
                synchronized (jl2Var.b) {
                    ((LinkedHashSet) jl2Var.c).remove(e74Var);
                    ((LinkedHashSet) jl2Var.d).remove(e74Var);
                    break;
                }
                e74Var.g(e74Var2);
                if (e74Var.g == null) {
                    ej5.h("SyncCaptureSessionBase");
                    return;
                } else {
                    Objects.requireNonNull(e74Var.f);
                    e74Var.f.c(e74Var2);
                    return;
                }
            default:
                e74 e74Var3 = this.S;
                e74 e74Var4 = this.T;
                Objects.requireNonNull(e74Var3.f);
                e74Var3.f.g(e74Var4);
                return;
        }
    }
}
