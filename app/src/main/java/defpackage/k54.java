package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k54 {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final nm g;
    public int h;
    public int i;
    public r54 k;
    public j54 l;
    public boolean j = false;
    public final HashSet m = new HashSet();
    public boolean n = false;
    public final ArrayList o = new ArrayList();

    public k54(int i, int i2, nm nmVar, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.f = i;
        this.a = i2;
        this.g = nmVar;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.i = i3;
        this.h = i4;
        this.e = z2;
        this.l = new j54(nmVar.a, i2);
    }

    public final void a() {
        n26.f("Edge is already closed.", !this.n);
    }

    public final void b() {
        a96.a();
        this.l.a();
        this.n = true;
    }

    public final r54 c(x20 x20Var, boolean z) {
        a96.a();
        a();
        nm nmVar = this.g;
        r54 r54Var = new r54(nmVar.a, x20Var, z, nmVar.b, new f54(this, 0));
        try {
            it1 it1Var = r54Var.k;
            j54 j54Var = this.l;
            Objects.requireNonNull(j54Var);
            if (j54Var.g(it1Var, new g54(j54Var, 0))) {
                di5.f(j54Var.e).a(new h54(it1Var, 0), a66.a());
            }
            this.k = r54Var;
            e();
            return r54Var;
        } catch (RuntimeException e) {
            r54Var.c();
            throw e;
        } catch (ys0 e2) {
            throw new AssertionError("Surface is somehow already closed", e2);
        }
    }

    public final void d() {
        boolean z;
        a96.a();
        a();
        j54 j54Var = this.l;
        j54Var.getClass();
        a96.a();
        if (j54Var.q == null) {
            synchronized (j54Var.a) {
                z = j54Var.c;
            }
            if (!z) {
                return;
            }
        }
        this.j = false;
        this.l.a();
        this.l = new j54(this.g.a, this.a);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void e() {
        q54 q54Var;
        Executor executor;
        a96.a();
        tm tmVar = new tm(this.d, this.i, this.h, this.c, this.b, this.e);
        r54 r54Var = this.k;
        if (r54Var != null) {
            synchronized (r54Var.a) {
                r54Var.l = tmVar;
                q54Var = r54Var.m;
                executor = r54Var.n;
            }
            if (q54Var != null && executor != null) {
                executor.execute(new m54(q54Var, tmVar, 0));
            }
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((si0) obj).accept(tmVar);
        }
    }
}
