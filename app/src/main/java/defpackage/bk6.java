package defpackage;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bk6 {
    public final /* synthetic */ y50 a;

    public bk6(y50 y50Var) {
        this.a = y50Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bk6) it.next()).a();
        }
    }

    public final void b(int i) {
        y50 y50Var = this.a;
        y50.f(y50Var, i);
        y50Var.b(i);
        Iterator it = new HashSet(y50Var.d).iterator();
        while (it.hasNext()) {
            ((bk6) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bk6) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bk6) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bk6) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((bk6) it.next()).f();
        }
    }
}
