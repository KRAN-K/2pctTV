package androidx.work.impl;

import android.database.Cursor;
import android.os.Looper;
import defpackage.a54;
import defpackage.fw1;
import defpackage.h93;
import defpackage.it0;
import defpackage.j21;
import defpackage.k21;
import defpackage.k65;
import defpackage.l65;
import defpackage.ln0;
import defpackage.n21;
import defpackage.qe1;
import defpackage.r65;
import defpackage.r74;
import defpackage.rt0;
import defpackage.t65;
import defpackage.xv1;
import defpackage.y44;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase {
    public volatile qe1 a;
    public Executor b;
    public y44 c;
    public boolean e;
    public List f;
    public final Map j;
    public final LinkedHashMap k;
    public final fw1 d = d();
    public final LinkedHashMap g = new LinkedHashMap();
    public final ReentrantReadWriteLock h = new ReentrantReadWriteLock();
    public final ThreadLocal i = new ThreadLocal();

    public WorkDatabase() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        xv1.e(mapSynchronizedMap, "synchronizedMap(mutableMapOf())");
        this.j = mapSynchronizedMap;
        this.k = new LinkedHashMap();
    }

    public static Object q(Class cls, y44 y44Var) {
        if (cls.isInstance(y44Var)) {
            return y44Var;
        }
        if (y44Var instanceof it0) {
            return q(cls, ((it0) y44Var).a());
        }
        return null;
    }

    public final void a() {
        if (!this.e && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!h().x().r() && this.i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    public final void c() {
        a();
        a();
        qe1 qe1VarX = h().x();
        this.d.c(qe1VarX);
        if (qe1VarX.v()) {
            qe1VarX.d();
        } else {
            qe1VarX.a();
        }
    }

    public abstract fw1 d();

    public abstract y44 e(ln0 ln0Var);

    public abstract rt0 f();

    public List g(Map map) {
        xv1.f(map, "autoMigrationSpecs");
        return j21.R;
    }

    public final y44 h() {
        y44 y44Var = this.c;
        if (y44Var != null) {
            return y44Var;
        }
        xv1.q("internalOpenHelper");
        throw null;
    }

    public Set i() {
        return n21.R;
    }

    public Map j() {
        return k21.R;
    }

    public final void k() {
        h().x().k();
        if (h().x().r()) {
            return;
        }
        fw1 fw1Var = this.d;
        if (fw1Var.e.compareAndSet(false, true)) {
            Executor executor = fw1Var.a.b;
            if (executor != null) {
                executor.execute(fw1Var.l);
            } else {
                xv1.q("internalQueryExecutor");
                throw null;
            }
        }
    }

    public abstract h93 l();

    public final Cursor m(a54 a54Var) {
        a();
        b();
        return h().x().z(a54Var);
    }

    public final Object n(Callable callable) {
        c();
        try {
            Object objCall = callable.call();
            o();
            return objCall;
        } finally {
            k();
        }
    }

    public final void o() {
        h().x().G();
    }

    public abstract r74 p();

    public abstract k65 r();

    public abstract l65 s();

    public abstract r65 t();

    public abstract t65 u();
}
