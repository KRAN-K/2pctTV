package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.a66;
import defpackage.a76;
import defpackage.fm3;
import defpackage.g2;
import defpackage.ga5;
import defpackage.k65;
import defpackage.w95;
import defpackage.yg0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends g2 implements fm3, ReflectedParcelable {
    public final int R;
    public final String S;
    public final PendingIntent T;
    public final yg0 U;
    public static final Status V = new Status(0, null, null, null);
    public static final Status W = new Status(15, null, null, null);
    public static final Status X = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new w95(12);

    public Status(int i, String str, PendingIntent pendingIntent, yg0 yg0Var) {
        this.R = i;
        this.S = str;
        this.T = pendingIntent;
        this.U = yg0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.R == status.R && ga5.a(this.S, status.S) && ga5.a(this.T, status.T) && ga5.a(this.U, status.U);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.R), this.S, this.T, this.U});
    }

    public final String toString() {
        k65 k65Var = new k65(this);
        String strB = this.S;
        if (strB == null) {
            strB = a76.b(this.R);
        }
        k65Var.c(strB, "statusCode");
        k65Var.c(this.T, "resolution");
        return k65Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(this.R);
        a66.l(parcel, 2, this.S);
        a66.k(parcel, 3, this.T, i);
        a66.k(parcel, 4, this.U, i);
        a66.q(iP, parcel);
    }

    @Override // defpackage.fm3
    public final Status getStatus() {
        return this;
    }
}
