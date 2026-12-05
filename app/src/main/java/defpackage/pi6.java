package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pi6 extends g94 {
    public final Object a = new Object();
    public final ea b = new ea(10);
    public boolean c;
    public volatile boolean d;
    public Object e;
    public Exception f;

    @Override // defpackage.g94
    public final pi6 a(Executor executor, iu2 iu2Var) {
        this.b.s(new zt5(executor, iu2Var));
        r();
        return this;
    }

    @Override // defpackage.g94
    public final pi6 b(mu2 mu2Var) {
        this.b.s(new zt5(j94.a, mu2Var));
        r();
        return this;
    }

    @Override // defpackage.g94
    public final pi6 c(Executor executor, mu2 mu2Var) {
        this.b.s(new zt5(executor, mu2Var));
        r();
        return this;
    }

    @Override // defpackage.g94
    public final pi6 d(qu2 qu2Var) {
        e(j94.a, qu2Var);
        return this;
    }

    @Override // defpackage.g94
    public final pi6 e(Executor executor, qu2 qu2Var) {
        this.b.s(new zt5(executor, qu2Var));
        r();
        return this;
    }

    @Override // defpackage.g94
    public final pi6 f(Executor executor, uu2 uu2Var) {
        this.b.s(new zt5(executor, uu2Var));
        r();
        return this;
    }

    @Override // defpackage.g94
    public final pi6 g(Executor executor, rj0 rj0Var) {
        pi6 pi6Var = new pi6();
        this.b.s(new uk5(executor, rj0Var, pi6Var, 0));
        r();
        return pi6Var;
    }

    @Override // defpackage.g94
    public final pi6 h(Executor executor, rj0 rj0Var) {
        pi6 pi6Var = new pi6();
        this.b.s(new uk5(executor, rj0Var, pi6Var, 1));
        r();
        return pi6Var;
    }

    @Override // defpackage.g94
    public final Exception i() {
        Exception exc;
        synchronized (this.a) {
            exc = this.f;
        }
        return exc;
    }

    @Override // defpackage.g94
    public final Object j() {
        Object obj;
        synchronized (this.a) {
            try {
                k26.j("Task is not yet complete", this.c);
                if (this.d) {
                    throw new CancellationException("Task is already canceled.");
                }
                Exception exc = this.f;
                if (exc != null) {
                    throw new xn3(exc);
                }
                obj = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // defpackage.g94
    public final boolean k() {
        boolean z;
        synchronized (this.a) {
            z = this.c;
        }
        return z;
    }

    @Override // defpackage.g94
    public final boolean l() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.c && !this.d && this.f == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void m(Exception exc) {
        k26.i(exc, "Exception must not be null");
        synchronized (this.a) {
            q();
            this.c = true;
            this.f = exc;
        }
        this.b.t(this);
    }

    public final void n(Object obj) {
        synchronized (this.a) {
            q();
            this.c = true;
            this.e = obj;
        }
        this.b.t(this);
    }

    public final void o() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return;
                }
                this.c = true;
                this.d = true;
                this.b.t(this);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean p(Object obj) {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return false;
                }
                this.c = true;
                this.e = obj;
                this.b.t(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q() {
        String strConcat;
        if (this.c) {
            int i = bc0.R;
            if (!k()) {
                throw new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
            }
            Exception excI = i();
            if (excI != null) {
                strConcat = "failure";
            } else if (l()) {
                strConcat = "result ".concat(String.valueOf(j()));
            } else {
                strConcat = this.d ? "cancellation" : "unknown issue";
            }
        }
    }

    public final void r() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    this.b.t(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
