package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ii2 implements xi2, ri0, xz {
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ Object T;

    public /* synthetic */ ii2(int i, Object obj, boolean z) {
        this.R = i;
        this.T = obj;
        this.S = z;
    }

    @Override // defpackage.xz
    public Object D(final wz wzVar) {
        final ti4 ti4Var = (ti4) this.T;
        ds3 ds3Var = ti4Var.d;
        final boolean z = this.S;
        ds3Var.execute(new Runnable() { // from class: si4
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public final void run() {
                ti4 ti4Var2 = ti4Var;
                bo2 bo2Var = ti4Var2.b;
                boolean z2 = ti4Var2.c;
                wz wzVar2 = wzVar;
                if (!z2) {
                    if (wzVar2 != null) {
                        wzVar2.b(new IllegalStateException("No flash unit"));
                    }
                } else {
                    if (!ti4Var2.e) {
                        ti4.a(bo2Var, 0);
                        if (wzVar2 != null) {
                            wzVar2.b(new gk("Camera is not active."));
                            return;
                        }
                        return;
                    }
                    boolean z3 = z;
                    ti4Var2.g = z3;
                    ti4Var2.a.k(z3);
                    ti4.a(bo2Var, Integer.valueOf(z3 ? 1 : 0));
                    wz wzVar3 = ti4Var2.f;
                    if (wzVar3 != null) {
                        wzVar3.b(new gk("There is a new enableTorch being set"));
                    }
                    ti4Var2.f = wzVar2;
                }
            }
        });
        return "enableTorch: " + z;
    }

    @Override // defpackage.ri0
    public void accept(Object obj) {
        ((l73) obj).m0((ui) this.T, this.S);
    }

    @Override // defpackage.xi2
    public Object m(ih2 ih2Var, gg2 gg2Var, int i) {
        switch (this.R) {
            case 0:
                dj3 dj3VarQ = st1.q((tc2) this.T);
                boolean z = this.S;
                return ih2Var.o(gg2Var, dj3VarQ, z ? -1 : ih2Var.s.p0(), z ? -9223372036854775807L : ih2Var.s.P0());
            default:
                List list = (List) this.T;
                boolean z2 = this.S;
                return ih2Var.o(gg2Var, list, z2 ? -1 : ih2Var.s.p0(), z2 ? -9223372036854775807L : ih2Var.s.P0());
        }
    }
}
