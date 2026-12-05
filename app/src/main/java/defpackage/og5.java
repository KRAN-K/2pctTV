package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class og5 implements lj3 {
    public final /* synthetic */ int R = 0;
    public final /* synthetic */ mi5 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ g50 U;

    public /* synthetic */ og5(mi5 mi5Var, g50 g50Var, String str) {
        this.S = mi5Var;
        this.U = g50Var;
        this.T = str;
    }

    @Override // defpackage.lj3
    public final void accept(Object obj, Object obj2) {
        nj6 nj6Var = (nj6) obj;
        i94 i94Var = (i94) obj2;
        switch (this.R) {
            case 0:
                k26.j("Not active connection", this.S.v != 1);
                if (this.U != null) {
                    md5 md5Var = (md5) nj6Var.getService();
                    Parcel parcelA0 = md5Var.A0();
                    parcelA0.writeString(this.T);
                    md5Var.D0(12, parcelA0);
                }
                i94Var.b(null);
                break;
            default:
                k26.j("Not active connection", this.S.v != 1);
                md5 md5Var2 = (md5) nj6Var.getService();
                Parcel parcelA1 = md5Var2.A0();
                String str = this.T;
                parcelA1.writeString(str);
                md5Var2.D0(12, parcelA1);
                if (this.U != null) {
                    md5 md5Var3 = (md5) nj6Var.getService();
                    Parcel parcelA2 = md5Var3.A0();
                    parcelA2.writeString(str);
                    md5Var3.D0(11, parcelA2);
                }
                i94Var.b(null);
                break;
        }
    }

    public /* synthetic */ og5(mi5 mi5Var, String str, sj3 sj3Var) {
        this.S = mi5Var;
        this.T = str;
        this.U = sj3Var;
    }
}
