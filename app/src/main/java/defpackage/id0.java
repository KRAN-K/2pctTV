package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class id0 extends v54 implements rf1 {
    public z70 R;
    public byte[] S;
    public int T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ jb1[] X;
    public final /* synthetic */ u02 Y;
    public final /* synthetic */ v54 Z;
    public final /* synthetic */ lb1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public id0(qj0 qj0Var, lb1 lb1Var, bf1 bf1Var, tf1 tf1Var, jb1[] jb1VarArr) {
        super(2, qj0Var);
        this.X = jb1VarArr;
        this.Y = (u02) bf1Var;
        this.Z = (v54) tf1Var;
        this.a0 = lb1Var;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r4v0, types: [tf1, v54] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        id0 id0Var = new id0(qj0Var, this.a0, this.Y, this.Z, this.X);
        id0Var.W = obj;
        return id0Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((id0) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc A[DONT_INVERT, EDGE_INSN: B:41:0x00dc->B:19:0x0099 BREAK  A[LOOP:0: B:30:0x00bb->B:53:?]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:0: B:30:0x00bb->B:53:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v11, types: [bf1, u02] */
    /* JADX WARN: Type inference failed for: r15v2, types: [tf1, v54] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00fc -> B:19:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0113 -> B:50:0x0116). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:35:0x00cb
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
