package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u64 extends v54 implements df1 {
    public int R;
    public final /* synthetic */ tf1 S;
    public final /* synthetic */ List T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u64(tf1 tf1Var, List list, List list2, Context context, String str, qj0 qj0Var) {
        super(1, qj0Var);
        this.S = tf1Var;
        this.T = list;
        this.U = list2;
        this.V = context;
        this.W = str;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // defpackage.nr
    public final qj0 create(qj0 qj0Var) {
        return new u64(this.S, this.T, this.U, this.V, this.W, qj0Var);
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        return ((u64) create((qj0) obj)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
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
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.R;
        ?? r2 = this.U;
        List list = this.T;
        if (i == 0) {
            o56.d(obj);
            this.R = 1;
            obj = this.S.invoke(list, r2, this);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        Object obj2 = ((em3) obj).R;
        boolean z = obj2 instanceof dm3;
        if (!z) {
            CopyOnWriteArraySet copyOnWriteArraySet = q42.a;
            ArrayList arrayList = new ArrayList(kc0.B(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(q42.c((mo2) it.next()));
            }
            q42.f(this.V, this.W, ic0.u0(arrayList));
        }
        em3 em3Var = new em3(obj2);
        list.size();
        r2.size();
        Objects.toString(!z ? "ok" : em3.a(obj2));
        return em3Var;
    }
}
