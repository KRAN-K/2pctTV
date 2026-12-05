package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import defpackage.e85;
import defpackage.fm3;
import defpackage.gm3;
import defpackage.is;
import defpackage.k26;
import defpackage.on0;
import defpackage.p16;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@KeepName
public abstract class BasePendingResult<R extends fm3> extends p16 {
    public static final /* synthetic */ int k = 0;
    public gm3 e;
    public fm3 g;
    public volatile boolean h;
    public boolean i;
    public boolean j;
    public final Object a = new Object();
    public final CountDownLatch c = new CountDownLatch(1);
    public final ArrayList d = new ArrayList();
    public final AtomicReference f = new AtomicReference();
    public final is b = new is(Looper.getMainLooper(), 1);

    static {
        new on0(3);
    }

    public BasePendingResult() {
        new WeakReference(null);
    }

    public final void h() {
        synchronized (this.a) {
            try {
                if (!this.i && !this.h) {
                    this.i = true;
                    o(i(Status.X));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract fm3 i(Status status);

    public final void j(Status status) {
        synchronized (this.a) {
            try {
                if (!k()) {
                    l(i(status));
                    this.j = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean k() {
        return this.c.getCount() == 0;
    }

    public final void l(fm3 fm3Var) {
        synchronized (this.a) {
            try {
                if (this.j || this.i) {
                    return;
                }
                k();
                k26.j("Results have already been set", !k());
                k26.j("Result has already been consumed", !this.h);
                o(fm3Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(gm3 gm3Var) {
        boolean z;
        synchronized (this.a) {
            try {
                k26.j("Result has already been consumed.", !this.h);
                synchronized (this.a) {
                    z = this.i;
                }
                if (z) {
                    return;
                }
                if (k()) {
                    is isVar = this.b;
                    fm3 fm3VarN = n();
                    isVar.getClass();
                    isVar.sendMessage(isVar.obtainMessage(1, new Pair(gm3Var, fm3VarN)));
                } else {
                    this.e = gm3Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final fm3 n() {
        fm3 fm3Var;
        synchronized (this.a) {
            k26.j("Result has already been consumed.", !this.h);
            k26.j("Result is not ready.", k());
            fm3Var = this.g;
            this.g = null;
            this.e = null;
            this.h = true;
        }
        if (this.f.getAndSet(null) != null) {
            throw new ClassCastException();
        }
        k26.h(fm3Var);
        return fm3Var;
    }

    public final void o(fm3 fm3Var) {
        this.g = fm3Var;
        fm3Var.getStatus();
        this.c.countDown();
        if (this.i) {
            this.e = null;
        } else {
            gm3 gm3Var = this.e;
            if (gm3Var != null) {
                is isVar = this.b;
                isVar.removeMessages(2);
                isVar.sendMessage(isVar.obtainMessage(1, new Pair(gm3Var, n())));
            }
        }
        ArrayList arrayList = this.d;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            ((e85) arrayList.get(0)).getClass();
            throw null;
        }
    }
}
