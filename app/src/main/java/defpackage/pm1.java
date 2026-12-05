package defpackage;

import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pm1 extends u02 implements df1 {
    public final /* synthetic */ boolean R;
    public final /* synthetic */ yh3 S;
    public final /* synthetic */ yh3 T;
    public final /* synthetic */ xh3 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ rm1 W;
    public final /* synthetic */ URL X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm1(boolean z, yh3 yh3Var, yh3 yh3Var2, xh3 xh3Var, String str, rm1 rm1Var, URL url, String str2) {
        super(1);
        this.R = z;
        this.S = yh3Var;
        this.T = yh3Var2;
        this.U = xh3Var;
        this.V = str;
        this.W = rm1Var;
        this.X = url;
        this.Y = str2;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        y82 y82Var = (y82) obj;
        xv1.f(y82Var, "m");
        String str = (String) ((z82) ((b92) y82Var).a()).get(1);
        if (k24.u(str, "/subs.m3u8", false) || k24.u(str, "/subtitle.vtt", false)) {
            return cd2.p("URI=\"", str, "\"");
        }
        boolean z = this.R;
        String str2 = this.Y;
        URL url = this.X;
        rm1 rm1Var = this.W;
        if (!z || this.S.R == null) {
            return cd2.p("URI=\"", rm1.u(rm1Var, url, str2, str), "\"");
        }
        String strO = (String) this.T.R;
        if (strO == null) {
            long j = this.U.R;
            p66.a(16);
            String string = Long.toString(j, 16);
            xv1.e(string, "toString(...)");
            strO = c24.O(32, string);
        }
        StringBuilder sbT = t00.t("URI=\"", rm1.u(rm1Var, url, str2, str), "&map=1&iv=", strO, this.V);
        sbT.append("\"");
        return sbT.toString();
    }
}
