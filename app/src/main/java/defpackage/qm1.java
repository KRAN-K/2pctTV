package defpackage;

import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class qm1 extends u02 implements df1 {
    public final /* synthetic */ rm1 R;
    public final /* synthetic */ URL S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm1(rm1 rm1Var, URL url, String str) {
        super(1);
        this.R = rm1Var;
        this.S = url;
        this.T = str;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        y82 y82Var = (y82) obj;
        xv1.f(y82Var, "m");
        return cd2.p("URI=\"", rm1.u(this.R, this.S, this.T, (String) ((z82) ((b92) y82Var).a()).get(1)), "\"");
    }
}
