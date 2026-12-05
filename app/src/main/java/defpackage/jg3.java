package defpackage;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class jg3 {
    public final int a;
    public final long b;
    public final l94 c;
    public final cw0 d;
    public final ConcurrentLinkedQueue e;

    public jg3(m94 m94Var, int i) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        xv1.f(m94Var, "taskRunner");
        xv1.f(timeUnit, "timeUnit");
        this.a = i;
        this.b = timeUnit.toNanos(5L);
        this.c = m94Var.e();
        this.d = new cw0(this, sc0.i(new StringBuilder(), kw4.g, " ConnectionPool"), 2);
        this.e = new ConcurrentLinkedQueue();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x002c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0031 A[SYNTHETIC] */
    public final boolean a(l8 l8Var, gg3 gg3Var, ArrayList arrayList, boolean z) {
        Iterator it = this.e.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            ig3 ig3Var = (ig3) it.next();
            xv1.e(ig3Var, "connection");
            synchronized (ig3Var) {
                if (z) {
                    try {
                        if (!(ig3Var.g != null)) {
                            continue;
                        } else if (ig3Var.h(l8Var, arrayList)) {
                            gg3Var.b(ig3Var);
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (ig3Var.h(l8Var, arrayList)) {
                    gg3Var.b(ig3Var);
                    return true;
                }
            }
        }
    }

    public final int b(ig3 ig3Var, long j) {
        byte[] bArr = kw4.a;
        ArrayList arrayList = ig3Var.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + ig3Var.b.a.h + " was leaked. Did you forget to close a response body?";
                yy2 yy2Var = yy2.a;
                yy2.a.k(((eg3) reference).a, str);
                arrayList.remove(i);
                ig3Var.j = true;
                if (arrayList.isEmpty()) {
                    ig3Var.q = j - this.b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
