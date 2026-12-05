package defpackage;

import android.os.Handler;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class lf0 extends fs {
    private final HashMap<Object, kf0> childSources = new HashMap<>();
    private Handler eventHandler;
    private pj4 mediaTransferListener;

    public final void disableChildSource(Object obj) {
        kf0 kf0Var = this.childSources.get(obj);
        kf0Var.getClass();
        kf0Var.a.disable(kf0Var.b);
    }

    @Override // defpackage.fs
    public void disableInternal() {
        for (kf0 kf0Var : this.childSources.values()) {
            kf0Var.a.disable(kf0Var.b);
        }
    }

    public final void enableChildSource(Object obj) {
        kf0 kf0Var = this.childSources.get(obj);
        kf0Var.getClass();
        kf0Var.a.enable(kf0Var.b);
    }

    @Override // defpackage.fs
    public void enableInternal() {
        for (kf0 kf0Var : this.childSources.values()) {
            kf0Var.a.enable(kf0Var.b);
        }
    }

    @Override // defpackage.cj2
    public void maybeThrowSourceInfoRefreshError() {
        Iterator<kf0> it = this.childSources.values().iterator();
        while (it.hasNext()) {
            it.next().a.maybeThrowSourceInfoRefreshError();
        }
    }

    public abstract void onChildSourceInfoRefreshed(Object obj, cj2 cj2Var, qb4 qb4Var);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [bj2, jf0] */
    public final void prepareChildSource(final Object obj, cj2 cj2Var) {
        r26.c(!this.childSources.containsKey(obj));
        ?? r0 = new bj2() { // from class: jf0
            @Override // defpackage.bj2
            public final void b(fs fsVar, qb4 qb4Var) {
                this.R.onChildSourceInfoRefreshed(obj, fsVar, qb4Var);
            }
        };
        r74 r74Var = new r74(this, obj);
        this.childSources.put(obj, new kf0(cj2Var, r0, r74Var));
        Handler handler = this.eventHandler;
        handler.getClass();
        cj2Var.addEventListener(handler, r74Var);
        Handler handler2 = this.eventHandler;
        handler2.getClass();
        cj2Var.addDrmEventListener(handler2, r74Var);
        cj2Var.prepareSource(r0, this.mediaTransferListener, getPlayerId());
        if (isEnabled()) {
            return;
        }
        cj2Var.disable(r0);
    }

    @Override // defpackage.fs
    public void prepareSourceInternal(pj4 pj4Var) {
        this.mediaTransferListener = pj4Var;
        this.eventHandler = lw4.l(null);
    }

    public final void releaseChildSource(Object obj) {
        kf0 kf0VarRemove = this.childSources.remove(obj);
        kf0VarRemove.getClass();
        cj2 cj2Var = kf0VarRemove.a;
        cj2Var.releaseSource(kf0VarRemove.b);
        r74 r74Var = kf0VarRemove.c;
        cj2Var.removeEventListener(r74Var);
        cj2Var.removeDrmEventListener(r74Var);
    }

    @Override // defpackage.fs
    public void releaseSourceInternal() {
        for (kf0 kf0Var : this.childSources.values()) {
            cj2 cj2Var = kf0Var.a;
            r74 r74Var = kf0Var.c;
            cj2Var.releaseSource(kf0Var.b);
            cj2Var.removeEventListener(r74Var);
            cj2Var.removeDrmEventListener(r74Var);
        }
        this.childSources.clear();
    }

    public aj2 getMediaPeriodIdForChildMediaPeriodId(Object obj, aj2 aj2Var) {
        return aj2Var;
    }

    public int getWindowIndexForChildWindowIndex(Object obj, int i) {
        return i;
    }

    public long getMediaTimeForChildMediaTime(Object obj, long j, aj2 aj2Var) {
        return j;
    }
}
