package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j51 implements Runnable, Comparable, ow0 {
    public long R;
    public int S = -1;
    private volatile Object _heap;

    public j51(long j) {
        this.R = j;
    }

    public final int a(long j, k51 k51Var, l51 l51Var) {
        synchronized (this) {
            if (this._heap == ph5.a) {
                return 2;
            }
            synchronized (k51Var) {
                try {
                    j51[] j51VarArr = k51Var.a;
                    j51 j51Var = j51VarArr != null ? j51VarArr[0] : null;
                    if (l51.Z.get(l51Var) != 0) {
                        return 1;
                    }
                    if (j51Var == null) {
                        k51Var.c = j;
                    } else {
                        long j2 = j51Var.R;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - k51Var.c > 0) {
                            k51Var.c = j;
                        }
                    }
                    long j3 = this.R;
                    long j4 = k51Var.c;
                    if (j3 - j4 < 0) {
                        this.R = j4;
                    }
                    k51Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void b(k51 k51Var) {
        if (this._heap == ph5.a) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = k51Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.R - ((j51) obj).R;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // defpackage.ow0
    public final void e() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                y11 y11Var = ph5.a;
                if (obj == y11Var) {
                    return;
                }
                k51 k51Var = obj instanceof k51 ? (k51) obj : null;
                if (k51Var != null) {
                    synchronized (k51Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof ya4 ? (ya4) obj2 : null) != null) {
                            k51Var.b(this.S);
                        }
                    }
                }
                this._heap = y11Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.R + ']';
    }
}
