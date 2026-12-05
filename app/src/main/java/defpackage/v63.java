package defpackage;

import java.util.ArrayList;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v63 extends v54 implements rf1 {
    public /* synthetic */ Object R;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ th3 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ n13 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v63(PlayerActivity playerActivity, th3 th3Var, String str, String str2, String str3, n13 n13Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.S = playerActivity;
        this.T = th3Var;
        this.U = str;
        this.V = str2;
        this.W = str3;
        this.X = n13Var;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        v63 v63Var = new v63(this.S, this.T, this.U, this.V, this.W, this.X, qj0Var);
        v63Var.R = obj;
        return v63Var;
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        v63 v63Var = (v63) create((sk0) obj, (qj0) obj2);
        pu4 pu4Var = pu4.a;
        v63Var.invokeSuspend(pu4Var);
        return pu4Var;
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        tk0 tk0Var = tk0.R;
        o56.d(obj);
        mi3 mi3Var = PlayerActivity.b9;
        PlayerActivity playerActivity = this.S;
        if (!playerActivity.q2()) {
            this.T.R = true;
            mi3 mi3Var2 = b34.k;
            String str = this.U;
            ArrayList arrayListD = w76.d(str);
            b34 b34Var = playerActivity.K7;
            if (b34Var == null || !b34Var.f() || arrayListD.isEmpty()) {
                playerActivity.B0(new n13(this.U, this.V, this.W, this.X.d, (Double) null, false, 0, 0, 496));
            } else {
                b34 b34Var2 = playerActivity.K7;
                if (b34Var2 != null) {
                    ArrayList arrayList = new ArrayList(kc0.B(arrayListD, 10));
                    int size = arrayListD.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayListD.get(i);
                        i++;
                        arrayList.add(((a34) obj2).c);
                    }
                    b34Var2.h(arrayList);
                }
                playerActivity.F7 = str;
            }
            try {
                k9 k9Var = playerActivity.X5;
                if (k9Var != null) {
                    k9Var.dismiss();
                }
            } catch (Throwable th) {
                o56.a(th);
            }
            playerActivity.X5 = null;
        }
        return pu4.a;
    }
}
