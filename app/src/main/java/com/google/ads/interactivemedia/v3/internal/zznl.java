package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.y56;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zznl implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iT = y56.t(parcel);
        String strF = null;
        int iP = 0;
        String strF2 = null;
        while (parcel.dataPosition() < iT) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iP = y56.p(i, parcel);
            } else if (c == 2) {
                strF = y56.f(i, parcel);
            } else if (c != 3) {
                y56.s(i, parcel);
            } else {
                strF2 = y56.f(i, parcel);
            }
        }
        y56.k(iT, parcel);
        return new zznk(iP, strF, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zznk[i];
    }
}
