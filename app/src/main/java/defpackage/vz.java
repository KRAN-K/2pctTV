package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vz implements jb1 {
    public final /* synthetic */ int a = 0;
    public final Serializable b;

    /* JADX WARN: Multi-variable type inference failed */
    public vz(jb1[] jb1VarArr) {
        this.b = jb1VarArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(ib3 ib3Var, sj0 sj0Var) {
        uz uzVar;
        if (sj0Var instanceof uz) {
            uzVar = (uz) sj0Var;
            int i = uzVar.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                uzVar.U = i - Integer.MIN_VALUE;
            } else {
                uzVar = new uz(this, sj0Var);
            }
        } else {
            uzVar = new uz(this, sj0Var);
        }
        Object obj = uzVar.S;
        tk0 tk0Var = tk0.R;
        int i2 = uzVar.U;
        pu4 pu4Var = pu4.a;
        if (i2 == 0) {
            o56.d(obj);
            uzVar.R = ib3Var;
            uzVar.U = 1;
            Object objInvoke = ((rq) this.b).invoke(ib3Var, uzVar);
            if (objInvoke != tk0Var) {
                objInvoke = pu4Var;
            }
            if (objInvoke == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ib3Var = uzVar.R;
            o56.d(obj);
        }
        if (((hb3) ib3Var).U.v()) {
            return pu4Var;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    public String b() {
        ix ixVar = ix.R;
        ArrayList arrayList = new ArrayList(4);
        arrayList.add("capacity=-2");
        return getClass().getSimpleName() + '[' + ic0.a0(arrayList, ", ", null, null, null, 62) + ']';
    }

    @Override // defpackage.jb1
    public final Object collect(lb1 lb1Var, qj0 qj0Var) {
        switch (this.a) {
            case 0:
                Object objB = e86.b(new j3(lb1Var, this, (qj0) null, 5), qj0Var);
                return objB == tk0.R ? objB : pu4.a;
            default:
                jb1[] jb1VarArr = (jb1[]) this.b;
                Object objA = y66.a(qj0Var, lb1Var, new a7(jb1VarArr, 26), new v55(3, null), jb1VarArr);
                return objA == tk0.R ? objA : pu4.a;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "block[" + ((rq) this.b) + "] -> " + b();
            default:
                return super.toString();
        }
    }

    public vz(rq rqVar) {
        ix ixVar = ix.R;
        this.b = rqVar;
    }
}
