package androidx.work;

import android.content.Context;
import defpackage.d3;
import defpackage.e86;
import defpackage.eu3;
import defpackage.gx1;
import defpackage.hx1;
import defpackage.id;
import defpackage.j3;
import defpackage.jw0;
import defpackage.l46;
import defpackage.nj0;
import defpackage.p3;
import defpackage.qj0;
import defpackage.s42;
import defpackage.sj0;
import defpackage.x42;
import defpackage.xv1;
import defpackage.y76;
import defpackage.yr0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class CoroutineWorker extends x42 {
    public final gx1 V;
    public final eu3 W;
    public final yr0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        xv1.f(context, "appContext");
        xv1.f(workerParameters, "params");
        this.V = new gx1();
        eu3 eu3Var = new eu3();
        this.W = eu3Var;
        eu3Var.a(new d3(this, 28), (id) workerParameters.d.a);
        this.X = jw0.a;
    }

    @Override // defpackage.x42
    public final s42 b() {
        gx1 gx1Var = new gx1();
        yr0 yr0Var = this.X;
        yr0Var.getClass();
        nj0 nj0VarA = e86.a(y76.c(yr0Var, gx1Var));
        hx1 hx1Var = new hx1(gx1Var);
        l46.c(nj0VarA, null, new j3(hx1Var, this, (qj0) null, 8), 3);
        return hx1Var;
    }

    @Override // defpackage.x42
    public final void c() {
        this.W.cancel(false);
    }

    @Override // defpackage.x42
    public final eu3 d() {
        yr0 yr0Var = this.X;
        yr0Var.getClass();
        l46.c(e86.a(y76.c(yr0Var, this.V)), null, new p3(this, null, 1), 3);
        return this.W;
    }

    public abstract Object f(sj0 sj0Var);
}
