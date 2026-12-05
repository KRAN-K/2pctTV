package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yu5 extends b85 implements bv5 {
    @Override // defpackage.bv5
    public final void j0(ft2 ft2Var) {
        Parcel parcelA0 = A0();
        nq5.b(parcelA0, ft2Var);
        parcelA0.writeString("ADSHIELD");
        parcelA0.writeString(null);
        F0(8, parcelA0);
    }

    @Override // defpackage.bv5
    public final void zzf() {
        F0(3, A0());
    }

    @Override // defpackage.bv5
    public final void zzg(int i) {
        Parcel parcelA0 = A0();
        parcelA0.writeInt(i);
        F0(7, parcelA0);
    }

    @Override // defpackage.bv5
    public final void zzh() {
        Parcel parcelA0 = A0();
        parcelA0.writeIntArray(null);
        F0(4, parcelA0);
    }

    @Override // defpackage.bv5
    public final void zzi(int i) {
        Parcel parcelA0 = A0();
        parcelA0.writeInt(i);
        F0(6, parcelA0);
    }

    @Override // defpackage.bv5
    public final void zzj(byte[] bArr) {
        Parcel parcelA0 = A0();
        parcelA0.writeByteArray(bArr);
        F0(5, parcelA0);
    }
}
