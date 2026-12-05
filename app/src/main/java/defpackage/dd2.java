package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class dd2 implements lj3 {
    public final Bundle R;

    public void a(String str, String str2) {
        tg tgVar = MediaMetadataCompat.U;
        if (tgVar.containsKey(str) && ((Integer) tgVar.getOrDefault(str, null)).intValue() != 1) {
            throw new IllegalArgumentException(cd2.p("The ", str, " key cannot be used to put a String"));
        }
        this.R.putCharSequence(str, str2);
    }

    @Override // defpackage.lj3
    public void accept(Object obj, Object obj2) {
        du5 du5Var = new du5((i94) obj2);
        pt5 pt5Var = (pt5) ((ut5) ((gu5) obj).getService());
        Parcel parcelA0 = pt5Var.A0();
        int i = nq5.a;
        parcelA0.writeInt(1);
        this.R.writeToParcel(parcelA0, 0);
        nq5.b(parcelA0, du5Var);
        try {
            pt5Var.f.transact(1, parcelA0, null, 1);
        } finally {
            parcelA0.recycle();
        }
    }

    public dd2() {
        this.R = new Bundle();
    }

    public dd2(MediaMetadataCompat mediaMetadataCompat) {
        Bundle bundle = new Bundle(mediaMetadataCompat.R);
        this.R = bundle;
        ah2.H(bundle);
    }
}
