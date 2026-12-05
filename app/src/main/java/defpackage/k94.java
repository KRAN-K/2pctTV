package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class k94 extends e94 {
    public final Runnable T;

    public k94(Runnable runnable, long j, z62 z62Var) {
        super(j, z62Var);
        this.T = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.T.run();
        } finally {
            this.S.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.T;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(sn0.b(runnable));
        sb.append(", ");
        sb.append(this.R);
        sb.append(", ");
        sb.append(this.S);
        sb.append(']');
        return sb.toString();
    }
}
