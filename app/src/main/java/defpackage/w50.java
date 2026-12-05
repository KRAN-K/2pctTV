package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w50 extends g2 {
    public static final Parcelable.Creator<w50> CREATOR;
    public static final dx5 h0 = new dx5(false);
    public static final x06 i0 = new x06(0);
    public static final v50 j0;
    public final String R;
    public final ArrayList S;
    public final boolean T;
    public final u12 U;
    public final boolean V;
    public final v50 W;
    public final boolean X;
    public final double Y;
    public final boolean Z;
    public final boolean a0;
    public final boolean b0;
    public final List c0;
    public final boolean d0;
    public final boolean e0;
    public final dx5 f0;
    public x06 g0;

    static {
        new rs2().a();
        j0 = new v50("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new nm5(13);
    }

    public w50(String str, ArrayList arrayList, boolean z, u12 u12Var, boolean z2, v50 v50Var, boolean z3, double d, boolean z4, boolean z5, boolean z6, ArrayList arrayList2, boolean z7, boolean z8, dx5 dx5Var, x06 x06Var) {
        this.R = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.S = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.T = z;
        this.U = u12Var == null ? new u12() : u12Var;
        this.V = z2;
        this.W = v50Var;
        this.X = z3;
        this.Y = d;
        this.Z = z4;
        this.a0 = z5;
        this.b0 = z6;
        this.c0 = arrayList2;
        this.d0 = z7;
        this.e0 = z8;
        this.f0 = dx5Var;
        this.g0 = x06Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 2, this.R);
        a66.m(parcel, 3, Collections.unmodifiableList(this.S));
        a66.r(parcel, 4, 4);
        parcel.writeInt(this.T ? 1 : 0);
        a66.k(parcel, 5, this.U, i);
        a66.r(parcel, 6, 4);
        parcel.writeInt(this.V ? 1 : 0);
        a66.k(parcel, 7, this.W, i);
        a66.r(parcel, 8, 4);
        parcel.writeInt(this.X ? 1 : 0);
        a66.r(parcel, 9, 8);
        parcel.writeDouble(this.Y);
        a66.r(parcel, 10, 4);
        parcel.writeInt(this.Z ? 1 : 0);
        a66.r(parcel, 11, 4);
        parcel.writeInt(this.a0 ? 1 : 0);
        a66.r(parcel, 12, 4);
        parcel.writeInt(this.b0 ? 1 : 0);
        a66.m(parcel, 13, Collections.unmodifiableList(this.c0));
        a66.r(parcel, 14, 4);
        parcel.writeInt(this.d0 ? 1 : 0);
        a66.r(parcel, 15, 4);
        parcel.writeInt(0);
        a66.r(parcel, 16, 4);
        parcel.writeInt(this.e0 ? 1 : 0);
        a66.k(parcel, 17, this.f0, i);
        a66.k(parcel, 18, this.g0, i);
        a66.q(iP, parcel);
    }
}
