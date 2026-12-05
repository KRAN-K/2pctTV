package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import defpackage.d3;
import defpackage.eu3;
import defpackage.hi0;
import defpackage.ou2;
import defpackage.pi0;
import defpackage.q65;
import defpackage.qi0;
import defpackage.x42;
import defpackage.xv1;
import defpackage.z62;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ConstraintTrackingWorker extends x42 implements ou2 {
    public final WorkerParameters V;
    public final Object W;
    public volatile boolean X;
    public final eu3 Y;
    public x42 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        xv1.f(context, "appContext");
        xv1.f(workerParameters, "workerParameters");
        this.V = workerParameters;
        this.W = new Object();
        this.Y = new eu3();
    }

    @Override // defpackage.ou2
    public final void a(q65 q65Var, qi0 qi0Var) {
        xv1.f(qi0Var, "state");
        z62 z62VarD = z62.d();
        String str = hi0.a;
        q65Var.toString();
        z62VarD.getClass();
        if (qi0Var instanceof pi0) {
            synchronized (this.W) {
                this.X = true;
            }
        }
    }

    @Override // defpackage.x42
    public final void c() {
        x42 x42Var = this.Z;
        if (x42Var == null || x42Var.T != -256) {
            return;
        }
        x42Var.e(Build.VERSION.SDK_INT >= 31 ? this.T : 0);
    }

    @Override // defpackage.x42
    public final eu3 d() {
        this.S.c.execute(new d3(this, 26));
        eu3 eu3Var = this.Y;
        xv1.e(eu3Var, "future");
        return eu3Var;
    }
}
