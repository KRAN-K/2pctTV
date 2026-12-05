package defpackage;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t8 implements o8 {
    public final Handler a = lw4.l(null);
    public volatile boolean b;
    public final /* synthetic */ u8 c;

    public t8(u8 u8Var) {
        this.c = u8Var;
    }

    public final void a(r8 r8Var, in0 in0Var) {
        if (this.b) {
            return;
        }
        fj2 fj2VarCreateEventDispatcher = this.c.createEventDispatcher(null);
        long andIncrement = r52.f.getAndIncrement();
        SystemClock.elapsedRealtime();
        fj2VarCreateEventDispatcher.h(new r52(andIncrement, in0Var), 6, r8Var, true);
    }
}
