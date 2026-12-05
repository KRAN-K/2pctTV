package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class yt2 {
    public boolean a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public dg1 c;

    public yt2(boolean z) {
        this.a = z;
    }

    public abstract void a();

    public final void b() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((d40) it.next()).cancel();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [bf1, dg1] */
    public final void c(boolean z) {
        this.a = z;
        ?? r1 = this.c;
        if (r1 != 0) {
            r1.invoke();
        }
    }
}
