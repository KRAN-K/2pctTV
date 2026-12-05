package androidx.work;

import android.content.Context;
import defpackage.eu3;
import defpackage.ii4;
import defpackage.lg1;
import defpackage.s42;
import defpackage.v42;
import defpackage.x42;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends x42 {
    public eu3 V;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // defpackage.x42
    public final s42 b() {
        eu3 eu3Var = new eu3();
        this.S.c.execute(new lg1(13, this, eu3Var, false));
        return eu3Var;
    }

    @Override // defpackage.x42
    public final eu3 d() {
        this.V = new eu3();
        this.S.c.execute(new ii4(this, 3));
        return this.V;
    }

    public abstract v42 f();
}
