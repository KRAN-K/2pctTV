package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class g44 extends v54 implements rf1 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ ArrayList T;
    public final /* synthetic */ int U;
    public final /* synthetic */ rr3 V;
    public final /* synthetic */ List[] W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ df1 Z;
    public final /* synthetic */ AtomicInteger a0;
    public final /* synthetic */ ArrayList b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g44(int i, qj0 qj0Var, df1 df1Var, rr3 rr3Var, String str, String str2, ArrayList arrayList, ArrayList arrayList2, AtomicInteger atomicInteger, List[] listArr) {
        super(2, qj0Var);
        this.T = arrayList;
        this.U = i;
        this.V = rr3Var;
        this.W = listArr;
        this.X = str;
        this.Y = str2;
        this.Z = df1Var;
        this.a0 = atomicInteger;
        this.b0 = arrayList2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        AtomicInteger atomicInteger = this.a0;
        g44 g44Var = new g44(this.U, qj0Var, this.Z, this.V, this.X, this.Y, this.T, this.b0, atomicInteger, this.W);
        g44Var.S = obj;
        return g44Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((g44) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.R;
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return obj;
        }
        o56.d(obj);
        sk0 sk0Var = (sk0) this.S;
        ArrayList arrayList = this.T;
        mv1 mv1VarT = jc0.t(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = mv1VarT.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it;
            if (!lv1Var.T) {
                break;
            }
            Object next = lv1Var.next();
            if (((Number) next).intValue() != this.U) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            ArrayList arrayList4 = arrayList3;
            arrayList4.add(l46.a(sk0Var, null, new f44(((Number) arrayList2.get(i3)).intValue(), null, this.Z, this.V, this.X, this.Y, arrayList, this.b0, this.a0, this.W), 3));
            arrayList3 = arrayList4;
            i3++;
            size = size;
            i2 = 1;
        }
        this.R = i2;
        Object objC = x26.c(arrayList3, this);
        return objC == tk0Var ? tk0Var : objC;
    }
}
