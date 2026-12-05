package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ac3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ac3(Context context, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = context;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new ac3(this.T, qj0Var, 0);
            case 1:
                return new ac3(this.T, qj0Var, 1);
            default:
                return new ac3(this.T, qj0Var, 2);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ac3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        Context context = this.T;
        pu4 pu4Var = pu4.a;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.S;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return pu4Var;
                }
                o56.d(obj);
                ic3 ic3Var = ic3.a;
                this.S = 1;
                return ic3Var.m(context, this) == tk0Var ? tk0Var : pu4Var;
            case 1:
                tk0 tk0Var2 = tk0.R;
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    ((em3) obj).getClass();
                    return pu4Var;
                }
                o56.d(obj);
                ic3 ic3Var2 = ic3.a;
                xv1.e(context, "$app");
                this.S = 1;
                return ic3Var2.o(context, this) == tk0Var2 ? tk0Var2 : pu4Var;
            default:
                tk0 tk0Var3 = tk0.R;
                int i4 = this.S;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(obj);
                    return pu4Var;
                }
                o56.d(obj);
                k45 k45Var = k45.a;
                if (k45.a(context, uc4.h0, ic4.p0) == null) {
                    return pu4Var;
                }
                vj1 vj1Var = r72.a;
                rp3 rp3Var = new rp3(context, null, 1);
                this.S = 1;
                return l46.g(vj1Var, rp3Var, this) == tk0Var3 ? tk0Var3 : pu4Var;
        }
    }
}
