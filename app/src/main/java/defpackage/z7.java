package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z7 implements Executor {
    public final /* synthetic */ int R;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.R) {
            case 0:
                runnable.run();
                break;
            case 1:
                cg.b().a.b.execute(runnable);
                break;
            case 2:
                break;
            default:
                runnable.run();
                break;
        }
    }

    private final void a(Runnable runnable) {
    }
}
