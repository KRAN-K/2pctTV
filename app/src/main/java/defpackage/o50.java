package defpackage;

import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Set;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o50 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Serializable V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o50(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, int i) {
        super(1);
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.V = serializable;
        this.W = obj4;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        int i = this.R;
        pu4 pu4Var = pu4.a;
        Object obj2 = this.W;
        Serializable serializable = this.V;
        Object obj3 = this.U;
        Object obj4 = this.T;
        Object obj5 = this.S;
        switch (i) {
            case 0:
                String str = (String) obj;
                xv1.f(str, "loc");
                df1 df1Var = (df1) obj5;
                if (df1Var != null) {
                    l46.c((sk0) obj4, jw0.b, new n50(str, (sk0) obj3, (LinkedHashMap) serializable, (Set) obj2, df1Var, null), 2);
                }
                break;
            case 1:
                String str2 = (String) obj;
                xv1.f(str2, "head");
                w22 w22VarA = pi5.a((PlayerActivity) obj5);
                yr0 yr0Var = jw0.a;
                l46.c(w22VarA, r72.a, new v63((PlayerActivity) obj5, (th3) obj4, str2, (String) obj3, (String) serializable, (n13) obj2, null), 2);
                break;
            default:
                xn xnVar = (xn) obj;
                xv1.f(xnVar, "d");
                zc zcVar = (zc) obj5;
                l46.c(pi5.a(zcVar), null, new h3((String) obj4, (String) obj3, Integer.valueOf(xnVar.a), zcVar, (String) serializable, (bf1) obj2, (qj0) null), 3);
                break;
        }
        return pu4Var;
    }
}
