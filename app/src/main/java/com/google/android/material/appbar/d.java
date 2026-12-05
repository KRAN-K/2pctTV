package com.google.android.material.appbar;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d extends w {
    public static final Parcelable.Creator<d> CREATOR = new c();
    public boolean T;
    public boolean U;
    public int V;
    public float W;
    public boolean X;

    public d(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.T = parcel.readByte() != 0;
        this.U = parcel.readByte() != 0;
        this.V = parcel.readInt();
        this.W = parcel.readFloat();
        this.X = parcel.readByte() != 0;
    }

    @Override // defpackage.w, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.T ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.U ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.V);
        parcel.writeFloat(this.W);
        parcel.writeByte(this.X ? (byte) 1 : (byte) 0);
    }
}
