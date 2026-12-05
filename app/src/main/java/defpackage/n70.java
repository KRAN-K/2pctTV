package defpackage;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class n70 implements d34 {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final PriorityQueue c;
    public l70 d;
    public long e;
    public long f;
    public long g;

    public n70() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new l70());
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            l7 l7Var = new l7(this, 6);
            m70 m70Var = new m70();
            m70Var.Y = l7Var;
            arrayDeque.add(m70Var);
        }
        this.c = new PriorityQueue();
        this.g = -9223372036854775807L;
    }

    @Override // defpackage.ao0
    public final void a(long j) {
        this.g = j;
    }

    @Override // defpackage.d34
    public final void b(long j) {
        this.e = j;
    }

    @Override // defpackage.ao0
    public final Object d() {
        r26.g(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        l70 l70Var = (l70) arrayDeque.pollFirst();
        this.d = l70Var;
        return l70Var;
    }

    @Override // defpackage.ao0
    public final void e(k34 k34Var) {
        r26.c(k34Var == this.d);
        l70 l70Var = (l70) k34Var;
        long j = this.g;
        if (j == -9223372036854775807L || l70Var.X >= j) {
            long j2 = this.f;
            this.f = 1 + j2;
            l70Var.c0 = j2;
            this.c.add(l70Var);
        } else {
            l70Var.x();
            this.a.add(l70Var);
        }
        this.d = null;
    }

    public abstract m35 f();

    @Override // defpackage.ao0
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            PriorityQueue priorityQueue = this.c;
            boolean zIsEmpty = priorityQueue.isEmpty();
            arrayDeque = this.a;
            if (zIsEmpty) {
                break;
            }
            l70 l70Var = (l70) priorityQueue.poll();
            int i = lw4.a;
            l70Var.x();
            arrayDeque.add(l70Var);
        }
        l70 l70Var2 = this.d;
        if (l70Var2 != null) {
            l70Var2.x();
            arrayDeque.add(l70Var2);
            this.d = null;
        }
    }

    public abstract void g(l70 l70Var);

    @Override // defpackage.ao0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public m34 c() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            PriorityQueue priorityQueue = this.c;
            if (priorityQueue.isEmpty()) {
                return null;
            }
            l70 l70Var = (l70) priorityQueue.peek();
            int i = lw4.a;
            if (l70Var.X > this.e) {
                return null;
            }
            l70 l70Var2 = (l70) priorityQueue.poll();
            boolean zC = l70Var2.c(4);
            ArrayDeque arrayDeque2 = this.a;
            if (zC) {
                m34 m34Var = (m34) arrayDeque.pollFirst();
                m34Var.a(4);
                l70Var2.x();
                arrayDeque2.add(l70Var2);
                return m34Var;
            }
            g(l70Var2);
            if (i()) {
                m35 m35VarF = f();
                m34 m34Var2 = (m34) arrayDeque.pollFirst();
                long j = l70Var2.X;
                m34Var2.T = j;
                m34Var2.W = m35VarF;
                m34Var2.X = j;
                l70Var2.x();
                arrayDeque2.add(l70Var2);
                return m34Var2;
            }
            l70Var2.x();
            arrayDeque2.add(l70Var2);
        }
    }

    public abstract boolean i();

    @Override // defpackage.ao0
    public void release() {
    }
}
