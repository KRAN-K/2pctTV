package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class cj3 extends kt1 {
    public static final cj3 Z = new cj3();
    public final transient Object U;
    public final transient Object[] V;
    public final transient int W;
    public final transient int X;
    public final transient cj3 Y;

    public cj3() {
        this.U = null;
        this.V = new Object[0];
        this.W = 0;
        this.X = 0;
        this.Y = this;
    }

    @Override // defpackage.ut1
    public final fj3 b() {
        return new fj3(this, this.V, this.W, this.X);
    }

    @Override // defpackage.ut1
    public final gj3 c() {
        return new gj3(this, new hj3(this.V, this.W, this.X));
    }

    @Override // defpackage.st
    public final st g() {
        return this.Y;
    }

    @Override // defpackage.ut1, java.util.Map
    public final Object get(Object obj) {
        Object objK = ij3.k(this.U, this.V, this.X, this.W, obj);
        if (objK == null) {
            return null;
        }
        return objK;
    }

    @Override // java.util.Map
    public final int size() {
        return this.X;
    }

    public cj3(Object obj, Object[] objArr, int i, cj3 cj3Var) {
        this.U = obj;
        this.V = objArr;
        this.W = 1;
        this.X = i;
        this.Y = cj3Var;
    }

    public cj3(Object[] objArr, int i) {
        this.V = objArr;
        this.X = i;
        this.W = 0;
        int iK = i >= 2 ? wt1.k(i) : 0;
        Object objJ = ij3.j(objArr, i, iK, 0);
        if (!(objJ instanceof Object[])) {
            this.U = objJ;
            Object objJ2 = ij3.j(objArr, i, iK, 1);
            if (!(objJ2 instanceof Object[])) {
                this.Y = new cj3(objJ2, objArr, i, this);
                return;
            }
            throw ((tt1) ((Object[]) objJ2)[2]).a();
        }
        throw ((tt1) ((Object[]) objJ)[2]).a();
    }
}
