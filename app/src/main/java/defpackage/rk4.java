package defpackage;

import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rk4 {
    public mx2 a;
    public s80 b;
    public kf4 c;
    public bx0 d;
    public ArrayList e;
    public String f;
    public zh g;
    public lx2 h;
    public HashMap i;
    public gf4 j;
    public final ff4 k = new ff4(3, this);

    public final c11 a() {
        int size = this.e.size();
        return size > 0 ? (c11) this.e.get(size - 1) : this.d;
    }

    public final boolean b(String str) {
        c11 c11VarA;
        if (this.e.size() == 0 || (c11VarA = a()) == null) {
            return false;
        }
        w84 w84Var = c11VarA.U;
        return w84Var.S.equals(str) && w84Var.T.equals("http://www.w3.org/1999/xhtml");
    }

    public String c() {
        return "http://www.w3.org/1999/xhtml";
    }

    public abstract lx2 d();

    public void e(Reader reader, String str, mx2 mx2Var) {
        if (str == null) {
            throw new rw4("The parameter 'baseUri' must not be null.");
        }
        bx0 bx0Var = new bx0(mx2Var.R.c(), str);
        this.d = bx0Var;
        bx0Var.c0 = mx2Var;
        this.a = mx2Var;
        this.h = mx2Var.T;
        s80 s80Var = new s80(reader);
        this.b = s80Var;
        mx2Var.S.getClass();
        s80Var.j = null;
        this.c = new kf4(this);
        this.e = new ArrayList(32);
        this.i = new HashMap();
        gf4 gf4Var = new gf4(2, this);
        this.j = gf4Var;
        this.g = gf4Var;
        this.f = str;
    }

    public abstract rk4 f();

    public final bx0 g(Reader reader, String str, mx2 mx2Var) {
        zh zhVar;
        e(reader, str, mx2Var);
        while (true) {
            if (this.g.S == 7) {
                ArrayList arrayList = this.e;
                if (arrayList == null) {
                    break;
                }
                if (arrayList.isEmpty()) {
                    this.e = null;
                } else {
                    h();
                }
            } else {
                kf4 kf4Var = this.c;
                bf4 bf4Var = kf4Var.m;
                while (!kf4Var.e) {
                    kf4Var.c.d(kf4Var, kf4Var.a);
                }
                StringBuilder sb = kf4Var.g;
                if (sb.length() != 0) {
                    String string = sb.toString();
                    sb.delete(0, sb.length());
                    bf4Var.T = string;
                    kf4Var.f = null;
                    zhVar = bf4Var;
                } else {
                    String str2 = kf4Var.f;
                    if (str2 != null) {
                        bf4Var.T = str2;
                        kf4Var.f = null;
                        zhVar = bf4Var;
                    } else {
                        kf4Var.e = false;
                        zhVar = kf4Var.d;
                    }
                }
                this.g = zhVar;
                i(zhVar);
                zhVar.v();
            }
        }
        s80 s80Var = this.b;
        if (s80Var != null) {
            s80Var.d();
            this.b = null;
            this.c = null;
            this.e = null;
            this.i = null;
        }
        return this.d;
    }

    public final c11 h() {
        return (c11) this.e.remove(this.e.size() - 1);
    }

    public abstract boolean i(zh zhVar);

    public final boolean j(String str) {
        zh zhVar = this.g;
        ff4 ff4Var = this.k;
        if (zhVar == ff4Var) {
            ff4 ff4Var2 = new ff4(3, this);
            ff4Var2.E(str);
            return i(ff4Var2);
        }
        ff4Var.v();
        ff4Var.E(str);
        return i(ff4Var);
    }

    public final void k(String str) {
        gf4 gf4Var = this.j;
        if (this.g == gf4Var) {
            gf4 gf4Var2 = new gf4(2, this);
            gf4Var2.E(str);
            i(gf4Var2);
        } else {
            gf4Var.v();
            gf4Var.E(str);
            i(gf4Var);
        }
    }

    public final w84 l(String str, String str2, String str3, lx2 lx2Var) {
        w84 w84Var = (w84) this.i.get(str);
        if (w84Var != null && w84Var.T.equals(str3)) {
            return w84Var;
        }
        w84 w84VarB = w84.b(str, str2, str3, lx2Var);
        this.i.put(str, w84VarB);
        return w84VarB;
    }
}
