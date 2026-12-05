package defpackage;

import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class n50 extends v54 implements rf1 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ sk0 T;
    public final /* synthetic */ LinkedHashMap U;
    public final /* synthetic */ Set V;
    public final /* synthetic */ df1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n50(String str, sk0 sk0Var, LinkedHashMap linkedHashMap, Set set, df1 df1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = str;
        this.T = sk0Var;
        this.U = linkedHashMap;
        this.V = set;
        this.W = df1Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        n50 n50Var = new n50(this.S, this.T, this.U, this.V, this.W, qj0Var);
        n50Var.R = obj;
        return n50Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        n50 n50Var = (n50) create((sk0) obj, (qj0) obj2);
        pu4 pu4Var = pu4.a;
        n50Var.invokeSuspend(pu4Var);
        return pu4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        o56.d(obj);
        try {
            m50.d(this.U, this.V, this.W, this.S);
        } catch (Throwable th) {
            o56.a(th);
        }
        return pu4.a;
    }
}
