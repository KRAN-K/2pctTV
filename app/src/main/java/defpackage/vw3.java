package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vw3 extends v54 implements rf1 {
    public /* synthetic */ Object R;
    public final /* synthetic */ int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw3(int i, String str, int i2, int i3, long j, Context context, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = i;
        this.T = str;
        this.U = i2;
        this.V = i3;
        this.W = j;
        this.X = context;
        this.Y = str2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        vw3 vw3Var = new vw3(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, qj0Var);
        vw3Var.R = obj;
        return vw3Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((vw3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object objA;
        Object objA2;
        tk0 tk0Var = tk0.R;
        o56.d(obj);
        try {
            objA = df6.c(this.S, this.U, this.V, this.W, this.T);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (em3.a(objA) != null) {
            objA = j21.R;
        }
        Integer num = null;
        if (((List) objA).isEmpty()) {
            objA = null;
        }
        List list = (List) objA;
        if (list != null) {
            return list;
        }
        Context context = this.X;
        int i = this.S;
        int i2 = this.U;
        int i3 = this.V;
        long j = this.W;
        try {
            df6 df6Var = df6.f0;
            if (i > 0) {
                if (df6.g0 == null) {
                    synchronized (df6Var) {
                        if (df6.g0 == null) {
                            df6.g0 = df6.i(context);
                        }
                    }
                }
                Map map = df6.g0;
                if (map != null) {
                    num = (Integer) map.get(Integer.valueOf(i));
                }
            }
            if (num == null) {
                return j21.R;
            }
            int iIntValue = num.intValue();
            if (i2 > 1) {
                i3 = -1;
            }
            objA2 = df6.a(j, iIntValue, i3);
            Throwable thA = em3.a(objA2);
            if (thA == null) {
                return objA2;
            }
            thA.getMessage();
            return j21.R;
        } catch (Throwable th2) {
            objA2 = o56.a(th2);
        }
    }
}
