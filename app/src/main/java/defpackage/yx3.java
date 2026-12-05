package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yx3 {
    public int a;
    public int b;
    public final ed1 c;
    public final ArrayList d;
    public final HashSet e;
    public boolean f;
    public boolean g;
    public final ce1 h;

    public yx3(int i, int i2, ce1 ce1Var, h40 h40Var) {
        ed1 ed1Var = ce1Var.c;
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = false;
        this.g = false;
        this.a = i;
        this.b = i2;
        this.c = ed1Var;
        h40Var.a(new ze1(this, 21));
        this.h = ce1Var;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (this.e.isEmpty()) {
            b();
            return;
        }
        ArrayList arrayList = new ArrayList(this.e);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h40 h40Var = (h40) obj;
            synchronized (h40Var) {
                try {
                    if (!h40Var.a) {
                        h40Var.a = true;
                        h40Var.c = true;
                        g40 g40Var = h40Var.b;
                        if (g40Var != null) {
                            try {
                                g40Var.onCancel();
                            } catch (Throwable th) {
                                synchronized (h40Var) {
                                    h40Var.c = false;
                                    h40Var.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (h40Var) {
                            h40Var.c = false;
                            h40Var.notifyAll();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final void b() {
        if (!this.g) {
            if (ud1.F(2)) {
                toString();
            }
            this.g = true;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
        }
        this.h.k();
    }

    public final void c(int i, int i2) {
        int iB = t00.B(i2);
        ed1 ed1Var = this.c;
        if (iB == 0) {
            if (this.a != 1) {
                if (ud1.F(2)) {
                    Objects.toString(ed1Var);
                }
                this.a = i;
                return;
            }
            return;
        }
        if (iB != 1) {
            if (iB != 2) {
                return;
            }
            if (ud1.F(2)) {
                Objects.toString(ed1Var);
            }
            this.a = 1;
            this.b = 3;
            return;
        }
        if (this.a == 1) {
            if (ud1.F(2)) {
                Objects.toString(ed1Var);
            }
            this.a = 2;
            this.b = 2;
        }
    }

    public final void d() {
        int i = this.b;
        ce1 ce1Var = this.h;
        if (i != 2) {
            if (i == 3) {
                ed1 ed1Var = ce1Var.c;
                View viewG = ed1Var.G();
                if (ud1.F(2)) {
                    Objects.toString(viewG.findFocus());
                    viewG.toString();
                    ed1Var.toString();
                }
                viewG.clearFocus();
                return;
            }
            return;
        }
        ed1 ed1Var2 = ce1Var.c;
        View viewFindFocus = ed1Var2.v0.findFocus();
        if (viewFindFocus != null) {
            ed1Var2.f().k = viewFindFocus;
            if (ud1.F(2)) {
                viewFindFocus.toString();
                ed1Var2.toString();
            }
        }
        View viewG2 = this.c.G();
        if (viewG2.getParent() == null) {
            ce1Var.b();
            viewG2.setAlpha(0.0f);
        }
        if (viewG2.getAlpha() == 0.0f && viewG2.getVisibility() == 0) {
            viewG2.setVisibility(4);
        }
        dd1 dd1Var = ed1Var2.y0;
        viewG2.setAlpha(dd1Var == null ? 1.0f : dd1Var.j);
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Operation {");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} {mFinalState = ");
        int i = this.a;
        if (i == 1) {
            str = "REMOVED";
        } else if (i == 2) {
            str = "VISIBLE";
        } else if (i != 3) {
            str = i != 4 ? "null" : "INVISIBLE";
        } else {
            str = "GONE";
        }
        sb.append(str);
        sb.append("} {mLifecycleImpact = ");
        int i2 = this.b;
        if (i2 == 1) {
            str2 = "NONE";
        } else if (i2 != 2) {
            str2 = i2 != 3 ? "null" : "REMOVING";
        } else {
            str2 = "ADDING";
        }
        sb.append(str2);
        sb.append("} {mFragment = ");
        sb.append(this.c);
        sb.append("}");
        return sb.toString();
    }
}
