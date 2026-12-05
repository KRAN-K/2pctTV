package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ee1 {
    public static final de1 a = de1.a;

    public static de1 a(ed1 ed1Var) {
        while (ed1Var != null) {
            if (ed1Var.m()) {
                ed1Var.j();
            }
            ed1Var = ed1Var.l0;
        }
        return a;
    }

    public static final void b(ed1 ed1Var, String str) {
        xv1.f(ed1Var, "fragment");
        xv1.f(str, "previousFragmentId");
        ae1 ae1Var = new ae1(ed1Var, "Attempting to reuse fragment " + ed1Var + " with previous ID " + str);
        if (ud1.F(3)) {
            ae1Var.R.getClass();
        }
        a(ed1Var).getClass();
    }
}
