package defpackage;

import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fk1 extends t1 {
    public final /* synthetic */ int R;
    public final AbstractMap S;
    public final Object T;
    public int U;

    public fk1(ud0 ud0Var, int i) {
        this.R = 2;
        this.S = ud0Var;
        Object obj = ud0.a0;
        this.T = ud0Var.k()[i];
        this.U = i;
    }

    public void a() {
        lk1 lk1Var = (lk1) this.S;
        int i = this.U;
        Object obj = this.T;
        if (i == -1 || i > lk1Var.T || !b16.a(lk1Var.R[i], obj)) {
            this.U = lk1Var.i(xc6.e(obj), obj);
        }
    }

    public void b() {
        lk1 lk1Var = (lk1) this.S;
        int i = this.U;
        Object obj = this.T;
        if (i == -1 || i > lk1Var.T || !b16.a(obj, lk1Var.S[i])) {
            lk1Var.getClass();
            this.U = lk1Var.j(xc6.e(obj), obj);
        }
    }

    public void c() {
        ud0 ud0Var = (ud0) this.S;
        int i = this.U;
        Object obj = this.T;
        if (i != -1 && i < ud0Var.size()) {
            if (b16.a(obj, ud0Var.k()[this.U])) {
                return;
            }
        }
        Object obj2 = ud0.a0;
        this.U = ud0Var.d(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.T;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.R) {
            case 0:
                a();
                int i = this.U;
                if (i == -1) {
                    return null;
                }
                return ((lk1) this.S).S[i];
            case 1:
                b();
                int i2 = this.U;
                if (i2 == -1) {
                    return null;
                }
                return ((lk1) this.S).R[i2];
            default:
                ud0 ud0Var = (ud0) this.S;
                Map mapB = ud0Var.b();
                if (mapB != null) {
                    return mapB.get(this.T);
                }
                c();
                int i3 = this.U;
                if (i3 == -1) {
                    return null;
                }
                return ud0Var.l()[i3];
        }
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        switch (this.R) {
            case 0:
                lk1 lk1Var = (lk1) this.S;
                a();
                int i = this.U;
                if (i == -1) {
                    lk1Var.m(this.T, obj, false);
                    return null;
                }
                Object obj2 = lk1Var.S[i];
                if (b16.a(obj2, obj)) {
                    return obj;
                }
                lk1Var.s(this.U, obj, false);
                return obj2;
            case 1:
                lk1 lk1Var2 = (lk1) this.S;
                b();
                int i2 = this.U;
                if (i2 == -1) {
                    lk1Var2.n(this.T, obj, false);
                    return null;
                }
                Object obj3 = lk1Var2.R[i2];
                if (b16.a(obj3, obj)) {
                    return obj;
                }
                lk1Var2.r(this.U, obj, false);
                return obj3;
            default:
                ud0 ud0Var = (ud0) this.S;
                Map mapB = ud0Var.b();
                Object obj4 = this.T;
                if (mapB != null) {
                    return mapB.put(obj4, obj);
                }
                c();
                int i3 = this.U;
                if (i3 == -1) {
                    ud0Var.put(obj4, obj);
                    return null;
                }
                Object obj5 = ud0Var.l()[i3];
                ud0Var.l()[this.U] = obj;
                return obj5;
        }
    }

    public fk1(lk1 lk1Var, int i, int i2) {
        this.R = i2;
        switch (i2) {
            case 1:
                this.S = lk1Var;
                this.T = lk1Var.S[i];
                this.U = i;
                break;
            default:
                this.S = lk1Var;
                this.T = lk1Var.R[i];
                this.U = i;
                break;
        }
    }
}
