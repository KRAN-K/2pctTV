package defpackage;

import java.net.URLEncoder;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dp extends v54 implements rf1 {
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ long U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp(String str, String str2, String str3, long j, boolean z, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = str;
        this.S = str2;
        this.T = str3;
        this.U = j;
        this.V = z;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        return new dp(this.R, this.S, this.T, this.U, this.V, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        return ((dp) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        String str;
        tk0 tk0Var = tk0.R;
        o56.d(obj);
        String str2 = this.R;
        String strL = "";
        String strZ = (str2 == null || c24.J(str2)) ? "" : t00.z("&device=", URLEncoder.encode(this.R, "UTF-8"));
        String str3 = this.S;
        String strG = (str3 == null || c24.J(str3)) ? "" : sc0.g("&platform=", URLEncoder.encode(this.S, "UTF-8"), "&app=", URLEncoder.encode("1.6.3.2", "UTF-8"));
        cr crVar = cr.a;
        int i = cr.m;
        if (i > 0 && (str = this.T) != null && !c24.J(str)) {
            strL = cd2.l(i, "&profile=");
        }
        return new em3(cr.h0(new fp("/api/push/poll?after=" + this.U + "&vip=" + (this.V ? 1 : 0) + strZ + strG + strL, this.T, new cp(i, 0))));
    }
}
