package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class in5 implements lj3 {
    public final /* synthetic */ int R;
    public final /* synthetic */ String[] S;

    public /* synthetic */ in5(n95 n95Var, String[] strArr, int i) {
        this.R = i;
        this.S = strArr;
    }

    @Override // defpackage.lj3
    public final void accept(Object obj, Object obj2) {
        q56 q56Var = (q56) obj;
        i94 i94Var = (i94) obj2;
        switch (this.R) {
            case 0:
                ez5 ez5Var = new ez5(1, i94Var);
                zd5 zd5Var = (zd5) q56Var.getService();
                Parcel parcelA0 = zd5Var.A0();
                bj5.d(parcelA0, ez5Var);
                parcelA0.writeStringArray(this.S);
                zd5Var.D0(6, parcelA0);
                break;
            default:
                ez5 ez5Var2 = new ez5(2, i94Var);
                zd5 zd5Var2 = (zd5) q56Var.getService();
                Parcel parcelA1 = zd5Var2.A0();
                bj5.d(parcelA1, ez5Var2);
                parcelA1.writeStringArray(this.S);
                zd5Var2.D0(7, parcelA1);
                break;
        }
    }
}
