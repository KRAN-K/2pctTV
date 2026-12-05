package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sb3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public Context S;
    public Iterator T;
    public int U;
    public final /* synthetic */ ArrayList V;
    public final /* synthetic */ Context W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sb3(ArrayList arrayList, Context context, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.V = arrayList;
        this.W = context;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new sb3(this.V, this.W, qj0Var, 0);
            default:
                return new sb3(this.V, this.W, qj0Var, 1);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
        }
        return ((sb3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Context context;
        Iterator it2;
        Context context2;
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Context context3 = this.W;
        ArrayList arrayList = this.V;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                int i2 = this.U;
                if (i2 == 0) {
                    o56.d(obj);
                    it = arrayList.iterator();
                    context = context3;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = this.T;
                    Context context4 = this.S;
                    o56.d(obj);
                    ((em3) obj).getClass();
                    context = context4;
                }
                while (it.hasNext()) {
                    xb3 xb3Var = (xb3) it.next();
                    ic3 ic3Var = ic3.a;
                    xv1.c(context);
                    int i3 = xb3Var.a;
                    Integer num = new Integer(0);
                    this.S = context;
                    this.T = it;
                    this.U = 1;
                    if (ic3.a.r(context, i3, null, null, null, num, this) == tk0Var) {
                        return tk0Var;
                    }
                }
                return pu4Var;
            default:
                tk0 tk0Var2 = tk0.R;
                int i4 = this.U;
                if (i4 == 0) {
                    o56.d(obj);
                    it2 = arrayList.iterator();
                    context2 = context3;
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it2 = this.T;
                    Context context5 = this.S;
                    o56.d(obj);
                    ((em3) obj).getClass();
                    context2 = context5;
                }
                while (it2.hasNext()) {
                    xb3 xb3Var2 = (xb3) it2.next();
                    ic3 ic3Var2 = ic3.a;
                    xv1.c(context2);
                    int i5 = xb3Var2.a;
                    Integer num2 = new Integer(0);
                    this.S = context2;
                    this.T = it2;
                    this.U = 1;
                    if (ic3.a.r(context2, i5, null, null, null, num2, this) == tk0Var2) {
                        return tk0Var2;
                    }
                }
                return pu4Var;
        }
    }
}
