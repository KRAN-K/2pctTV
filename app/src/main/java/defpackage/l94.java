package defpackage;

import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l94 {
    public final m94 a;
    public final String b;
    public boolean c;
    public f94 d;
    public final ArrayList e;
    public boolean f;

    public l94(m94 m94Var, String str) {
        xv1.f(str, "name");
        this.a = m94Var;
        this.b = str;
        this.e = new ArrayList();
    }

    public final void a() {
        byte[] bArr = kw4.a;
        synchronized (this.a) {
            if (b()) {
                this.a.d(this);
            }
        }
    }

    public final boolean b() {
        f94 f94Var = this.d;
        if (f94Var != null && f94Var.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((f94) arrayList.get(size)).b) {
                f94 f94Var2 = (f94) arrayList.get(size);
                t14 t14Var = m94.h;
                if (m94.j.isLoggable(Level.FINE)) {
                    m86.a(f94Var2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void c(f94 f94Var, long j) {
        xv1.f(f94Var, "task");
        synchronized (this.a) {
            if (!this.c) {
                if (e(f94Var, j, false)) {
                    this.a.d(this);
                }
            } else if (f94Var.b) {
                t14 t14Var = m94.h;
                if (m94.j.isLoggable(Level.FINE)) {
                    m86.a(f94Var, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                t14 t14Var2 = m94.h;
                if (m94.j.isLoggable(Level.FINE)) {
                    m86.a(f94Var, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b A[LOOP:0: B:23:0x0069->B:27:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0081  */
    /* JADX WARN: Code duplicated, block: B:33:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x007f A[EDGE_INSN: B:39:0x007f->B:29:0x007f BREAK  A[LOOP:0: B:23:0x0069->B:27:0x007b], SYNTHETIC] */
    public final boolean e(f94 f94Var, long j, boolean z) {
        int size;
        int size2;
        int i;
        Object obj;
        String strConcat;
        xv1.f(f94Var, "task");
        l94 l94Var = f94Var.c;
        if (l94Var != this) {
            if (l94Var != null) {
                throw new IllegalStateException("task is in multiple queues");
            }
            f94Var.c = this;
        }
        long jNanoTime = System.nanoTime();
        long j2 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(f94Var);
        if (iIndexOf == -1) {
            f94Var.d = j2;
            t14 t14Var = m94.h;
            if (m94.j.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(m86.c(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(m86.c(j2 - jNanoTime));
                }
                m86.a(f94Var, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (((f94) obj).d - jNanoTime > j) {
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, f94Var);
            if (size2 == 0) {
                return true;
            }
        } else if (f94Var.d <= j2) {
            t14 t14Var2 = m94.h;
            if (m94.j.isLoggable(Level.FINE)) {
                m86.a(f94Var, this, "already scheduled");
                return false;
            }
        } else {
            arrayList.remove(iIndexOf);
            f94Var.d = j2;
            t14 t14Var3 = m94.h;
            if (m94.j.isLoggable(Level.FINE)) {
                if (z) {
                    strConcat = "run again after ".concat(m86.c(j2 - jNanoTime));
                } else {
                    strConcat = "scheduled after ".concat(m86.c(j2 - jNanoTime));
                }
                m86.a(f94Var, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (((f94) obj).d - jNanoTime > j) {
                    break;
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, f94Var);
            if (size2 == 0) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        byte[] bArr = kw4.a;
        synchronized (this.a) {
            this.c = true;
            if (b()) {
                this.a.d(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
