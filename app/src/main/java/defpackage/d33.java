package defpackage;

import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d33 extends v54 implements rf1 {
    public final /* synthetic */ int R = 1;
    public final /* synthetic */ PlayerActivity S;
    public final /* synthetic */ long T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d33(String str, PlayerActivity playerActivity, y50 y50Var, long j, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = str;
        this.S = playerActivity;
        this.V = y50Var;
        this.T = j;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new d33((List) this.U, this.S, this.T, (List) this.V, qj0Var);
            default:
                return new d33((String) this.U, this.S, (y50) this.V, this.T, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                return ((d33) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
            default:
                d33 d33Var = (d33) create(sk0Var, qj0Var);
                pu4 pu4Var = pu4.a;
                d33Var.invokeSuspend(pu4Var);
                return pu4Var;
        }
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i = this.R;
        long j = this.T;
        Object obj2 = this.V;
        boolean z = false;
        Object obj3 = this.U;
        PlayerActivity playerActivity = this.S;
        switch (i) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                List<k13> list = (List) obj3;
                List list2 = (List) obj2;
                if (!list.isEmpty()) {
                    for (k13 k13Var : list) {
                        if (PlayerActivity.D(playerActivity, k13Var.b, j)) {
                            d14 d14Var = d14.a;
                            b14 b14VarH = d14.h(k13Var.b, list2);
                            int size = list2.size();
                            if (b14VarH != null && b14VarH.b >= 2.5d && b14VarH.c >= size && Math.abs(b14VarH.a) <= 700) {
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                String str = (String) obj3;
                if (str == null) {
                    df6.o(playerActivity, R.string.cast_proxy_failed, false);
                } else {
                    playerActivity.L2 = str;
                    playerActivity.C2((y50) obj2, j);
                }
                return pu4.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d33(List list, PlayerActivity playerActivity, long j, List list2, qj0 qj0Var) {
        super(2, qj0Var);
        this.U = list;
        this.S = playerActivity;
        this.T = j;
        this.V = list2;
    }
}
