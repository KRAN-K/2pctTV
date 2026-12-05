package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class m64 extends v54 implements tf1 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ List T;
    public /* synthetic */ List U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m64(String str, qj0 qj0Var, int i) {
        super(3, qj0Var);
        this.R = i;
        this.V = str;
    }

    @Override // defpackage.tf1
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List list = (List) obj;
        List list2 = (List) obj2;
        qj0 qj0Var = (qj0) obj3;
        switch (this.R) {
            case 0:
                m64 m64Var = new m64(this.V, qj0Var, 0);
                m64Var.T = list;
                m64Var.U = list2;
                return m64Var.invokeSuspend(pu4.a);
            default:
                m64 m64Var2 = new m64(this.V, qj0Var, 1);
                m64Var2.T = list;
                m64Var2.U = list2;
                return m64Var2.invokeSuspend(pu4.a);
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objY;
        Object objQ;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    List list = this.T;
                    List list2 = this.U;
                    cr crVar = cr.a;
                    this.T = null;
                    this.S = 1;
                    objY = crVar.Y(this.V, list, list2, this);
                    if (objY == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objY = ((em3) obj).R;
                }
                return new em3(objY);
            default:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    List list3 = this.T;
                    List list4 = this.U;
                    cr crVar2 = cr.a;
                    this.T = null;
                    this.S = 1;
                    objQ = crVar2.Q(this.V, list3, list4, this);
                    if (objQ == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objQ = ((em3) obj).R;
                }
                return new em3(objQ);
        }
    }
}
