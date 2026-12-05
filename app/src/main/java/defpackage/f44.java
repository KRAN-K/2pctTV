package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class f44 extends v54 implements rf1 {
    public rr3 R;
    public Object[] S;
    public ArrayList T;
    public String U;
    public String V;
    public df1 W;
    public AtomicInteger X;
    public ArrayList Y;
    public int Z;
    public int a0;
    public final /* synthetic */ rr3 b0;
    public final /* synthetic */ List[] c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ ArrayList e0;
    public final /* synthetic */ String f0;
    public final /* synthetic */ String g0;
    public final /* synthetic */ df1 h0;
    public final /* synthetic */ AtomicInteger i0;
    public final /* synthetic */ ArrayList j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f44(int i, qj0 qj0Var, df1 df1Var, rr3 rr3Var, String str, String str2, ArrayList arrayList, ArrayList arrayList2, AtomicInteger atomicInteger, List[] listArr) {
        super(2, qj0Var);
        this.b0 = rr3Var;
        this.c0 = listArr;
        this.d0 = i;
        this.e0 = arrayList;
        this.f0 = str;
        this.g0 = str2;
        this.h0 = df1Var;
        this.i0 = atomicInteger;
        this.j0 = arrayList2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        AtomicInteger atomicInteger = this.i0;
        return new f44(this.d0, qj0Var, this.h0, this.b0, this.f0, this.g0, this.e0, this.j0, atomicInteger, this.c0);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((f44) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        rr3 rr3Var;
        List[] listArr;
        ArrayList arrayList;
        String str;
        String str2;
        df1 df1Var;
        ArrayList arrayList2;
        AtomicInteger atomicInteger;
        int i;
        pu4 pu4Var;
        tk0 tk0Var = tk0.R;
        int i2 = this.a0;
        if (i2 == 0) {
            o56.d(obj);
            rr3Var = this.b0;
            this.R = rr3Var;
            listArr = this.c0;
            this.S = listArr;
            arrayList = this.e0;
            this.T = arrayList;
            str = this.f0;
            this.U = str;
            str2 = this.g0;
            this.V = str2;
            df1Var = this.h0;
            this.W = df1Var;
            AtomicInteger atomicInteger2 = this.i0;
            this.X = atomicInteger2;
            arrayList2 = this.j0;
            this.Y = arrayList2;
            int i3 = this.d0;
            this.Z = i3;
            this.a0 = 1;
            if (rr3Var.a(this) == tk0Var) {
                return tk0Var;
            }
            atomicInteger = atomicInteger2;
            i = i3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.Z;
            arrayList2 = this.Y;
            atomicInteger = this.X;
            df1Var = this.W;
            str2 = this.V;
            str = this.U;
            arrayList = this.T;
            listArr = (List[]) this.S;
            rr3Var = this.R;
            o56.d(obj);
        }
        try {
            i44 i44Var = i44.a;
            listArr[i] = i44.b(str, str2, (List) arrayList.get(i));
            if (df1Var != null) {
                df1Var.invoke(new Integer(i44.c(atomicInteger.addAndGet(((List) arrayList.get(i)).size()), arrayList2.size())));
                pu4Var = pu4.a;
            } else {
                pu4Var = null;
            }
            return pu4Var;
        } finally {
            rr3Var.c();
        }
    }
}
