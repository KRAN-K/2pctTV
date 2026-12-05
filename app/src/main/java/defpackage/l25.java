package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class l25 implements lj3 {
    public final String[] R;

    public /* synthetic */ l25(n95 n95Var, String[] strArr) {
        this.R = strArr;
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        ez5 ez5Var = new ez5(0, (i94) obj2);
        zd5 zd5Var = (zd5) ((q56) obj).getService();
        Parcel parcelA0 = zd5Var.A0();
        bj5.d(parcelA0, ez5Var);
        parcelA0.writeStringArray(this.R);
        zd5Var.D0(5, parcelA0);
    }

    public l25(String[] strArr) {
        this.R = strArr;
    }
}
