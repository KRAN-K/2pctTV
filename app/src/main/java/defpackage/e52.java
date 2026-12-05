package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e52 {
    public final yb0 a;
    public final o74 b;
    public final c52 c;
    public final CopyOnWriteArraySet d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final Object g;
    public boolean h;
    public final boolean i;

    public e52(Looper looper, yb0 yb0Var, c52 c52Var) {
        this(new CopyOnWriteArraySet(), looper, yb0Var, c52Var, true);
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this.g) {
            try {
                if (this.h) {
                    return;
                }
                this.d.add(new d52(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        f();
        ArrayDeque arrayDeque = this.f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        o74 o74Var = this.b;
        if (!o74Var.a.hasMessages(1)) {
            o74Var.getClass();
            n74 n74VarB = o74.b();
            Message messageObtainMessage = o74Var.a.obtainMessage(1);
            n74VarB.a = messageObtainMessage;
            Handler handler = o74Var.a;
            messageObtainMessage.getClass();
            handler.sendMessageAtFrontOfQueue(messageObtainMessage);
            n74VarB.a();
        }
        ArrayDeque arrayDeque2 = this.e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    public final void c(int i, b52 b52Var) {
        f();
        this.f.add(new k7(new CopyOnWriteArraySet(this.d), i, b52Var, 10));
    }

    public final void d() {
        f();
        synchronized (this.g) {
            this.h = true;
        }
        for (d52 d52Var : this.d) {
            c52 c52Var = this.c;
            d52Var.d = true;
            if (d52Var.c) {
                d52Var.c = false;
                c52Var.e(d52Var.a, d52Var.b.e());
            }
        }
        this.d.clear();
    }

    public final void e(int i, b52 b52Var) {
        c(i, b52Var);
        b();
    }

    public final void f() {
        if (this.i) {
            r26.g(Thread.currentThread() == this.b.a.getLooper().getThread());
        }
    }

    public e52(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, yb0 yb0Var, c52 c52Var, boolean z) {
        this.a = yb0Var;
        this.d = copyOnWriteArraySet;
        this.c = c52Var;
        this.g = new Object();
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        this.b = ((i74) yb0Var).a(looper, new a52(this, 0));
        this.i = z;
    }
}
