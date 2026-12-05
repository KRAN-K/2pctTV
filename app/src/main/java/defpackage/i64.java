package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i64 extends v54 implements df1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ List U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i64(int i, List list, String str, qj0 qj0Var) {
        super(1, qj0Var);
        this.R = i;
        this.T = str;
        this.U = list;
    }

    @Override // defpackage.nr
    public final qj0 create(qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new i64(0, this.U, this.T, qj0Var);
            case 1:
                return new i64(1, this.U, this.T, qj0Var);
            default:
                return new i64(2, this.U, this.T, qj0Var);
        }
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        qj0 qj0Var = (qj0) obj;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((i64) create(qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objR;
        Object objR2;
        Object objR3;
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i = this.S;
                if (i == 0) {
                    o56.d(obj);
                    cr crVar = cr.a;
                    this.S = 1;
                    objR = crVar.R(this.T, this.U, this);
                    if (objR == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objR = ((em3) obj).R;
                }
                return new em3(objR);
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i2 = this.S;
                if (i2 == 0) {
                    o56.d(obj);
                    cr crVar2 = cr.a;
                    this.S = 1;
                    objR2 = crVar2.R(this.T, this.U, this);
                    if (objR2 == tk0Var2) {
                        return tk0Var2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objR2 = ((em3) obj).R;
                }
                return new em3(objR2);
            default:
                tk0 tk0Var3 = tk0.R;
                int i3 = this.S;
                if (i3 == 0) {
                    o56.d(obj);
                    cr crVar3 = cr.a;
                    this.S = 1;
                    objR3 = crVar3.R(this.T, this.U, this);
                    if (objR3 == tk0Var3) {
                        return tk0Var3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    objR3 = ((em3) obj).R;
                }
                return new em3(objR3);
        }
    }
}
