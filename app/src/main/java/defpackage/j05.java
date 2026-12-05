package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class j05 {
    public final k05 a = new k05();

    public final void a() {
        k05 k05Var = this.a;
        if (k05Var != null && !k05Var.d) {
            k05Var.d = true;
            synchronized (k05Var.a) {
                try {
                    Iterator it = k05Var.b.values().iterator();
                    while (it.hasNext()) {
                        k05.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = k05Var.c.iterator();
                    while (it2.hasNext()) {
                        k05.a((AutoCloseable) it2.next());
                    }
                    k05Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b();
    }

    public void b() {
    }
}
