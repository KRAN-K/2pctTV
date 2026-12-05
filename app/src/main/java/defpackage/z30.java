package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z30 implements a40 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ z30(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [df1, u02] */
    @Override // defpackage.a40
    public final void b(Throwable th) {
        switch (this.a) {
            case 0:
                if (th != null) {
                    ((ScheduledFuture) this.b).cancel(false);
                }
                break;
            case 1:
                ((u02) this.b).invoke(th);
                break;
            default:
                ((ow0) this.b).e();
                break;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) this.b) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((u02) this.b).getClass().getSimpleName() + '@' + sn0.b(this) + ']';
            default:
                return "DisposeOnCancel[" + ((ow0) this.b) + ']';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z30(df1 df1Var) {
        this.a = 1;
        this.b = (u02) df1Var;
    }
}
