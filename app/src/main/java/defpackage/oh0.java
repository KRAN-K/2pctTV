package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oh0 {
    public int b;
    public boolean c;
    public final ii0 d;
    public final int e;
    public oh0 f;
    public ox3 i;
    public HashSet a = null;
    public int g = 0;
    public int h = Integer.MIN_VALUE;

    public oh0(ii0 ii0Var, int i) {
        this.d = ii0Var;
        this.e = i;
    }

    public final void a(oh0 oh0Var, int i) {
        b(oh0Var, i, Integer.MIN_VALUE, false);
    }

    public final boolean b(oh0 oh0Var, int i, int i2, boolean z) {
        if (oh0Var == null) {
            j();
            return true;
        }
        if (!z && !i(oh0Var)) {
            return false;
        }
        this.f = oh0Var;
        if (oh0Var.a == null) {
            oh0Var.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public final void c(int i, o45 o45Var, ArrayList arrayList) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                pc6.a(((oh0) it.next()).d, i, arrayList, o45Var);
            }
        }
    }

    public final int d() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public final int e() {
        oh0 oh0Var;
        if (this.d.g0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i == Integer.MIN_VALUE || (oh0Var = this.f) == null || oh0Var.d.g0 != 8) ? this.g : i;
    }

    public final oh0 f() {
        int i = this.e;
        int iB = t00.B(i);
        ii0 ii0Var = this.d;
        switch (iB) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return ii0Var.K;
            case 2:
                return ii0Var.L;
            case 3:
                return ii0Var.I;
            case 4:
                return ii0Var.J;
            default:
                throw new AssertionError(sc0.v(i));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((oh0) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:46:0x0063 A[RETURN] */
    public final boolean i(oh0 oh0Var) {
        if (oh0Var != null) {
            ii0 ii0Var = oh0Var.d;
            int i = oh0Var.e;
            int i2 = this.e;
            if (i != i2) {
                switch (t00.B(i2)) {
                    case 0:
                    case 7:
                    case 8:
                        break;
                    case 1:
                    case 3:
                        boolean z = i == 2 || i == 4;
                        if (!(ii0Var instanceof fj1)) {
                            return z;
                        }
                        if (z || i == 8) {
                            return true;
                        }
                        break;
                    case 2:
                    case 4:
                        boolean z2 = i == 3 || i == 5;
                        if (!(ii0Var instanceof fj1)) {
                            return z2;
                        }
                        if (z2 || i == 9) {
                            return true;
                        }
                        break;
                    case 5:
                        if (i != 2 && i != 4) {
                            return true;
                        }
                        break;
                    case 6:
                        if (i != 6 && i != 8 && i != 9) {
                            return true;
                        }
                        break;
                    default:
                        throw new AssertionError(sc0.v(i2));
                }
            } else if (i2 != 6 || (ii0Var.E && this.d.E)) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        HashSet hashSet;
        oh0 oh0Var = this.f;
        if (oh0Var != null && (hashSet = oh0Var.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public final void k() {
        ox3 ox3Var = this.i;
        if (ox3Var == null) {
            this.i = new ox3(1);
        } else {
            ox3Var.c();
        }
    }

    public final void l(int i) {
        this.b = i;
        this.c = true;
    }

    public final String toString() {
        return this.d.h0 + ":" + sc0.v(this.e);
    }
}
