package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q93 extends u02 implements df1 {
    public final /* synthetic */ List R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ String T;
    public final /* synthetic */ go U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q93(List list, boolean z, String str, go goVar) {
        super(1);
        this.R = list;
        this.S = z;
        this.T = str;
        this.U = goVar;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        xv1.f(str, "sel");
        String strA0 = ic0.a0(this.R, null, null, null, p93.S, 31);
        go goVar = this.U;
        return strA0 + "|" + this.S + "|" + this.T + "|" + str + "|" + (goVar != null ? goVar.k : null) + "|" + (goVar != null ? goVar.p : null);
    }
}
