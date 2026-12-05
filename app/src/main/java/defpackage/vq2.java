package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vq2 extends c0 implements dx1 {
    public static final vq2 S = new vq2(df6.Y);

    @Override // defpackage.dx1
    public final Object Q(sj0 sj0Var) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.dx1
    public final boolean a() {
        return true;
    }

    @Override // defpackage.dx1
    public final a90 k(nx1 nx1Var) {
        return wq2.R;
    }

    @Override // defpackage.dx1
    public final CancellationException n() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.dx1
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.dx1
    public final ow0 v(boolean z, boolean z2, n nVar) {
        return wq2.R;
    }

    @Override // defpackage.dx1, defpackage.ng3
    public final void d(CancellationException cancellationException) {
    }
}
