package defpackage;

import android.os.Looper;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class k52 {
    public static final Object k = new Object();
    public final Object a;
    public final go3 b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final s4 j;

    public k52(Object obj) {
        this.a = new Object();
        this.b = new go3();
        this.c = 0;
        this.f = k;
        this.j = new s4(this, 16);
        this.e = obj;
        this.g = 0;
    }

    public static void a(String str) {
        cg.b().a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(cd2.p("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(j52 j52Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (j52Var != null) {
                if (j52Var.b) {
                    int i = j52Var.c;
                    int i2 = this.g;
                    if (i < i2) {
                        j52Var.c = i2;
                        j52Var.a.l(this.e);
                    }
                }
                j52Var = null;
            } else {
                go3 go3Var = this.b;
                go3Var.getClass();
                eo3 eo3Var = new eo3(go3Var);
                go3Var.T.put(eo3Var, Boolean.FALSE);
                while (eo3Var.hasNext()) {
                    j52 j52Var2 = (j52) ((Map.Entry) eo3Var.next()).getValue();
                    if (j52Var2.b) {
                        int i3 = j52Var2.c;
                        int i4 = this.g;
                        if (i3 < i4) {
                            j52Var2.c = i4;
                            j52Var2.a.l(this.e);
                        }
                    }
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public Object c() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void d(it2 it2Var) {
        Object obj;
        a("observeForever");
        j52 j52Var = new j52(this, it2Var);
        go3 go3Var = this.b;
        do3 do3VarD = go3Var.d(it2Var);
        if (do3VarD != null) {
            obj = do3VarD.S;
        } else {
            do3 do3Var = new do3(it2Var, j52Var);
            go3Var.U++;
            do3 do3Var2 = go3Var.S;
            if (do3Var2 == null) {
                go3Var.R = do3Var;
                go3Var.S = do3Var;
            } else {
                do3Var2.T = do3Var;
                do3Var.U = do3Var2;
                go3Var.S = do3Var;
            }
            obj = null;
        }
        if (((j52) obj) != null) {
            return;
        }
        j52Var.a(true);
    }

    public final void g(it2 it2Var) {
        a("removeObserver");
        j52 j52Var = (j52) this.b.e(it2Var);
        if (j52Var == null) {
            return;
        }
        j52Var.a(false);
    }

    public abstract void h(Object obj);

    public k52() {
        this.a = new Object();
        this.b = new go3();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new s4(this, 16);
        this.e = obj;
        this.g = -1;
    }

    public void e() {
    }

    public void f() {
    }
}
