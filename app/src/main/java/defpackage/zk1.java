package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zk1 implements Executor {
    public static volatile zk1 T;
    public final /* synthetic */ int R;
    public final Executor S;

    public zk1(ExecutorService executorService) {
        this.R = 1;
        this.S = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.R) {
            case 0:
                ((ExecutorService) this.S).execute(runnable);
                break;
            default:
                this.S.execute(new q4(runnable, 1));
                break;
        }
    }

    public zk1() {
        this.R = 0;
        this.S = Executors.newSingleThreadExecutor(new r4(1));
    }
}
