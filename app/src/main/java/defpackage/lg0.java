package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lg0 extends mx {
    public final ix b0;

    public lg0(int i, ix ixVar) {
        super(i);
        this.b0 = ixVar;
        if (ixVar != ix.R) {
            if (i < 1) {
                throw new IllegalArgumentException(t00.o("Buffered channel capacity must be at least 1, but ", i, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + bi3.a(mx.class).b() + " instead").toString());
        }
    }

    public final Object J(Object obj, boolean z) {
        ix ixVar = this.b0;
        ix ixVar2 = ix.T;
        pu4 pu4Var = pu4.a;
        if (ixVar == ixVar2) {
            Object objJ = super.j(obj);
            return (!(objJ instanceof c80) || (objJ instanceof b80)) ? objJ : pu4Var;
        }
        sz szVar = ox.d;
        e80 e80Var = (e80) mx.W.get(this);
        while (true) {
            long andIncrement = mx.S.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean zT = t(andIncrement, false);
            int i = ox.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (e80Var.c != j3) {
                e80 e80VarA = mx.a(this, j3, e80Var);
                if (e80VarA != null) {
                    e80Var = e80VarA;
                } else if (zT) {
                    return new b80(q());
                }
            }
            int iE = mx.e(this, e80Var, i2, obj, j, szVar, zT);
            if (iE == 0) {
                e80Var.a();
                return pu4Var;
            }
            if (iE != 1) {
                if (iE != 2) {
                    if (iE == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iE == 4) {
                        if (j < mx.T.get(this)) {
                            e80Var.a();
                        }
                        return new b80(q());
                    }
                    if (iE == 5) {
                        e80Var.a();
                    }
                } else {
                    if (zT) {
                        e80Var.i();
                        return new b80(q());
                    }
                    x25 x25Var = szVar instanceof x25 ? (x25) szVar : null;
                    if (x25Var != null) {
                        x25Var.b(e80Var, i2 + i);
                    }
                    k((e80Var.c * j2) + ((long) i2));
                }
            }
            return pu4Var;
        }
    }

    @Override // defpackage.mx, defpackage.ur3
    public final Object h(du1 du1Var, gd0 gd0Var) throws Throwable {
        if (J(du1Var, true) instanceof b80) {
            throw q();
        }
        return pu4.a;
    }

    @Override // defpackage.mx, defpackage.ur3
    public final Object j(Object obj) {
        return J(obj, false);
    }

    @Override // defpackage.mx
    public final boolean w() {
        return this.b0 == ix.S;
    }
}
