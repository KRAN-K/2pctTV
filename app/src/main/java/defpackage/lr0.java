package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class lr0 {
    public final po0 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;
    public final long g;
    public final HashMap h;
    public long i;

    public lr0(po0 po0Var, int i, int i2, int i3, int i4) {
        a(i3, 0, "bufferForPlaybackMs", "0");
        a(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i, i3, "minBufferMs", "bufferForPlaybackMs");
        a(i, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i2, i, "maxBufferMs", "minBufferMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.a = po0Var;
        this.b = lw4.Q(i);
        this.c = lw4.Q(i2);
        this.d = lw4.Q(i3);
        this.e = lw4.Q(5000);
        this.f = i4;
        this.g = lw4.Q(0);
        this.h = new HashMap();
        this.i = -1L;
    }

    public static void a(int i, int i2, String str, String str2) {
        r26.b(str + " cannot be less than " + str2, i >= i2);
    }

    public final int b() {
        Iterator it = this.h.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((kr0) it.next()).b;
        }
        return i;
    }

    public final boolean c(n52 n52Var) {
        int i;
        long j = this.c;
        kr0 kr0Var = (kr0) this.h.get(n52Var.a);
        kr0Var.getClass();
        po0 po0Var = this.a;
        synchronized (po0Var) {
            i = po0Var.d * po0Var.b;
        }
        boolean z = i >= b();
        long jMin = this.b;
        float f = n52Var.c;
        if (f > 1.0f) {
            jMin = Math.min(lw4.w(jMin, f), j);
        }
        long jMax = Math.max(jMin, 500000L);
        long j2 = n52Var.b;
        if (j2 < jMax) {
            kr0Var.a = !z;
            if (z && j2 < 500000) {
                qi5.g("Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= j || z) {
            kr0Var.a = false;
        }
        return kr0Var.a;
    }

    public final void d() {
        if (!this.h.isEmpty()) {
            this.a.a(b());
            return;
        }
        po0 po0Var = this.a;
        synchronized (po0Var) {
            if (po0Var.a) {
                po0Var.a(0);
            }
        }
    }
}
