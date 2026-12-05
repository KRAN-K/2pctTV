package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lf5 implements Executor {
    public static final lf5 R;
    public static final /* synthetic */ lf5[] S;

    static {
        lf5 lf5Var = new lf5("INSTANCE", 0);
        R = lf5Var;
        S = new lf5[]{lf5Var};
    }

    public static lf5[] values() {
        return (lf5[]) S.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
