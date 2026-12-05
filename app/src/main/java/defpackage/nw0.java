package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nw0 implements ow0 {
    public final ScheduledFuture R;

    public nw0(ScheduledFuture scheduledFuture) {
        this.R = scheduledFuture;
    }

    @Override // defpackage.ow0
    public final void e() {
        this.R.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.R + ']';
    }
}
