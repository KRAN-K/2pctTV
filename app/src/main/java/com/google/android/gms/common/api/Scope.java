package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.a66;
import defpackage.g2;
import defpackage.k26;
import defpackage.w95;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class Scope extends g2 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new w95(1);
    public final int R;
    public final String S;

    public Scope(int i, String str) {
        k26.e(str, "scopeUri must not be null or empty");
        this.R = i;
        this.S = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.S.equals(((Scope) obj).S);
    }

    public final int hashCode() {
        return this.S.hashCode();
    }

    public final String toString() {
        return this.S;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.l(parcel, 2, this.S);
        a66.q(iP, parcel);
    }
}
