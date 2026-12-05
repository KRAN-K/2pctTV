package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class fs implements cj2 {
    private Looper looper;
    private c73 playerId;
    private qb4 timeline;
    private final ArrayList<bj2> mediaSourceCallers = new ArrayList<>(1);
    private final HashSet<bj2> enabledMediaSourceCallers = new HashSet<>(1);
    private final fj2 eventDispatcher = new fj2(new CopyOnWriteArrayList(), 0, null);
    private final qy0 drmEventDispatcher = new qy0(new CopyOnWriteArrayList(), 0, null);

    @Override // defpackage.cj2
    public final void addDrmEventListener(Handler handler, ry0 ry0Var) {
        handler.getClass();
        ry0Var.getClass();
        qy0 qy0Var = this.drmEventDispatcher;
        qy0Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = qy0Var.c;
        py0 py0Var = new py0();
        py0Var.a = handler;
        py0Var.b = ry0Var;
        copyOnWriteArrayList.add(py0Var);
    }

    @Override // defpackage.cj2
    public final void addEventListener(Handler handler, gj2 gj2Var) {
        handler.getClass();
        gj2Var.getClass();
        fj2 fj2Var = this.eventDispatcher;
        fj2Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = fj2Var.c;
        ej2 ej2Var = new ej2();
        ej2Var.a = handler;
        ej2Var.b = gj2Var;
        copyOnWriteArrayList.add(ej2Var);
    }

    public final qy0 createDrmEventDispatcher(aj2 aj2Var) {
        return new qy0(this.drmEventDispatcher.c, 0, aj2Var);
    }

    public final fj2 createEventDispatcher(aj2 aj2Var) {
        return new fj2(this.eventDispatcher.c, 0, aj2Var);
    }

    @Override // defpackage.cj2
    public final void disable(bj2 bj2Var) {
        boolean zIsEmpty = this.enabledMediaSourceCallers.isEmpty();
        this.enabledMediaSourceCallers.remove(bj2Var);
        if (zIsEmpty || !this.enabledMediaSourceCallers.isEmpty()) {
            return;
        }
        disableInternal();
    }

    @Override // defpackage.cj2
    public final void enable(bj2 bj2Var) {
        this.looper.getClass();
        boolean zIsEmpty = this.enabledMediaSourceCallers.isEmpty();
        this.enabledMediaSourceCallers.add(bj2Var);
        if (zIsEmpty) {
            enableInternal();
        }
    }

    public final c73 getPlayerId() {
        c73 c73Var = this.playerId;
        r26.h(c73Var);
        return c73Var;
    }

    public final boolean isEnabled() {
        return !this.enabledMediaSourceCallers.isEmpty();
    }

    public final void prepareSource(bj2 bj2Var, pj4 pj4Var) {
        prepareSource(bj2Var, pj4Var, c73.d);
    }

    public final boolean prepareSourceCalled() {
        return !this.mediaSourceCallers.isEmpty();
    }

    public abstract void prepareSourceInternal(pj4 pj4Var);

    public final void refreshSourceInfo(qb4 qb4Var) {
        this.timeline = qb4Var;
        ArrayList<bj2> arrayList = this.mediaSourceCallers;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            bj2 bj2Var = arrayList.get(i);
            i++;
            bj2Var.b(this, qb4Var);
        }
    }

    @Override // defpackage.cj2
    public final void releaseSource(bj2 bj2Var) {
        this.mediaSourceCallers.remove(bj2Var);
        if (!this.mediaSourceCallers.isEmpty()) {
            disable(bj2Var);
            return;
        }
        this.looper = null;
        this.timeline = null;
        this.playerId = null;
        this.enabledMediaSourceCallers.clear();
        releaseSourceInternal();
    }

    public abstract void releaseSourceInternal();

    @Override // defpackage.cj2
    public final void removeDrmEventListener(ry0 ry0Var) {
        CopyOnWriteArrayList<py0> copyOnWriteArrayList = this.drmEventDispatcher.c;
        for (py0 py0Var : copyOnWriteArrayList) {
            if (py0Var.b == ry0Var) {
                copyOnWriteArrayList.remove(py0Var);
            }
        }
    }

    @Override // defpackage.cj2
    public final void removeEventListener(gj2 gj2Var) {
        CopyOnWriteArrayList<ej2> copyOnWriteArrayList = this.eventDispatcher.c;
        for (ej2 ej2Var : copyOnWriteArrayList) {
            if (ej2Var.b == gj2Var) {
                copyOnWriteArrayList.remove(ej2Var);
            }
        }
    }

    public final void setPlayerId(c73 c73Var) {
        this.playerId = c73Var;
    }

    @Override // defpackage.cj2
    public final void prepareSource(bj2 bj2Var, pj4 pj4Var, c73 c73Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.looper;
        r26.c(looper == null || looper == looperMyLooper);
        this.playerId = c73Var;
        qb4 qb4Var = this.timeline;
        this.mediaSourceCallers.add(bj2Var);
        if (this.looper == null) {
            this.looper = looperMyLooper;
            this.enabledMediaSourceCallers.add(bj2Var);
            prepareSourceInternal(pj4Var);
        } else if (qb4Var != null) {
            enable(bj2Var);
            bj2Var.b(this, qb4Var);
        }
    }

    public final qy0 createDrmEventDispatcher(int i, aj2 aj2Var) {
        return new qy0(this.drmEventDispatcher.c, i, aj2Var);
    }

    public final fj2 createEventDispatcher(int i, aj2 aj2Var) {
        return new fj2(this.eventDispatcher.c, i, aj2Var);
    }

    @Deprecated
    public final fj2 createEventDispatcher(int i, aj2 aj2Var, long j) {
        return new fj2(this.eventDispatcher.c, i, aj2Var);
    }

    @Deprecated
    public final fj2 createEventDispatcher(aj2 aj2Var, long j) {
        aj2Var.getClass();
        return new fj2(this.eventDispatcher.c, 0, aj2Var);
    }

    public void disableInternal() {
    }

    public void enableInternal() {
    }
}
