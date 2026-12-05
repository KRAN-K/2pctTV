package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mh2 implements th2 {
    public final /* synthetic */ int R;
    public final /* synthetic */ uh2 S;
    public final /* synthetic */ int T;

    public /* synthetic */ mh2(uh2 uh2Var, int i, int i2) {
        this.R = i2;
        this.S = uh2Var;
        this.T = i;
    }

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
    @Override // defpackage.th2
    public final void a(gg2 gg2Var) {
        int i = this.R;
        int i2 = 0;
        z = false;
        boolean z = false;
        i2 = 0;
        i2 = 0;
        int i3 = this.T;
        uh2 uh2Var = this.S;
        switch (i) {
            case 0:
                l73 l73Var = uh2Var.h.s;
                int i4 = h22.a;
                if (i3 != -1 && i3 != 0) {
                    if (i3 == 1) {
                        i2 = 1;
                    } else if (i3 == 2 || i3 == 3) {
                        i2 = 2;
                    } else {
                        qi5.g("Unrecognized PlaybackStateCompat.RepeatMode: " + i3 + " was converted to `Player.REPEAT_MODE_OFF`");
                    }
                }
                l73Var.g(i2);
                return;
            default:
                l73 l73Var2 = uh2Var.h.s;
                int i5 = h22.a;
                if (i3 != -1 && i3 != 0) {
                    if (i3 != 1 && i3 != 2) {
                        throw new IllegalArgumentException(cd2.l(i3, "Unrecognized ShuffleMode: "));
                    }
                    z = true;
                }
                l73Var2.v(z);
                return;
        }
    }
}
