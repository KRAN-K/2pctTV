package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xv3 implements ao0 {
    public final th1 a;
    public final io0[] e;
    public final jo0[] f;
    public int g;
    public int h;
    public io0 i;
    public go0 j;
    public boolean k;
    public boolean l;
    public int m;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public xv3(io0[] io0VarArr, jo0[] jo0VarArr) {
        this.e = io0VarArr;
        this.g = io0VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = jo0VarArr;
        this.h = jo0VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        th1 th1Var = new th1(this);
        this.a = th1Var;
        th1Var.start();
    }

    @Override // defpackage.ao0
    public final void a(long j) {
        synchronized (this.b) {
            try {
                r26.g(this.g == this.e.length || this.k);
                this.n = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ao0
    public final Object d() {
        io0 io0Var;
        synchronized (this.b) {
            try {
                go0 go0Var = this.j;
                if (go0Var != null) {
                    throw go0Var;
                }
                r26.g(this.i == null);
                int i = this.g;
                if (i == 0) {
                    io0Var = null;
                } else {
                    io0[] io0VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    io0Var = io0VarArr[i2];
                }
                this.i = io0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return io0Var;
    }

    public abstract io0 f();

    @Override // defpackage.ao0
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                this.m = 0;
                io0 io0Var = this.i;
                if (io0Var != null) {
                    io0Var.x();
                    io0[] io0VarArr = this.e;
                    int i = this.g;
                    this.g = i + 1;
                    io0VarArr[i] = io0Var;
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    io0 io0Var2 = (io0) this.c.removeFirst();
                    io0Var2.x();
                    io0[] io0VarArr2 = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    io0VarArr2[i2] = io0Var2;
                }
                while (!this.d.isEmpty()) {
                    ((jo0) this.d.removeFirst()).y();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract jo0 g();

    public abstract go0 h(Throwable th);

    public abstract go0 i(io0 io0Var, jo0 jo0Var, boolean z);

    public final boolean j() {
        boolean z;
        go0 go0VarH;
        synchronized (this.b) {
            while (!this.l) {
                try {
                    if (!this.c.isEmpty() && this.h > 0) {
                        break;
                    }
                    this.b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.l) {
                return false;
            }
            io0 io0Var = (io0) this.c.removeFirst();
            jo0[] jo0VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            jo0 jo0Var = jo0VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (io0Var.c(4)) {
                jo0Var.a(4);
            } else {
                jo0Var.T = io0Var.X;
                if (io0Var.c(134217728)) {
                    jo0Var.a(134217728);
                }
                long j = io0Var.X;
                synchronized (this.b) {
                    long j2 = this.n;
                    z = j2 == -9223372036854775807L || j >= j2;
                }
                if (!z) {
                    jo0Var.V = true;
                }
                try {
                    go0VarH = i(io0Var, jo0Var, z2);
                } catch (OutOfMemoryError e) {
                    go0VarH = h(e);
                } catch (RuntimeException e2) {
                    go0VarH = h(e2);
                }
                if (go0VarH != null) {
                    synchronized (this.b) {
                        this.j = go0VarH;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k) {
                        jo0Var.y();
                    } else if (jo0Var.V) {
                        this.m++;
                        jo0Var.y();
                    } else {
                        jo0Var.U = this.m;
                        this.m = 0;
                        this.d.addLast(jo0Var);
                    }
                    io0Var.x();
                    io0[] io0VarArr = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    io0VarArr[i2] = io0Var;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    @Override // defpackage.ao0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final jo0 c() {
        synchronized (this.b) {
            try {
                go0 go0Var = this.j;
                if (go0Var != null) {
                    throw go0Var;
                }
                if (this.d.isEmpty()) {
                    return null;
                }
                return (jo0) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ao0
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void e(io0 io0Var) {
        synchronized (this.b) {
            try {
                go0 go0Var = this.j;
                if (go0Var != null) {
                    throw go0Var;
                }
                r26.c(io0Var == this.i);
                this.c.addLast(io0Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(jo0 jo0Var) {
        synchronized (this.b) {
            jo0Var.x();
            jo0[] jo0VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            jo0VarArr[i] = jo0Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    @Override // defpackage.ao0
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
