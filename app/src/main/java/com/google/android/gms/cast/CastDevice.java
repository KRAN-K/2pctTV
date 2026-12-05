package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.a66;
import defpackage.cd2;
import defpackage.g2;
import defpackage.nm5;
import defpackage.ok6;
import defpackage.z50;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class CastDevice extends g2 implements ReflectedParcelable {
    public static final Parcelable.Creator<CastDevice> CREATOR = new nm5(14);
    public final String R;
    public final String S;
    public final InetAddress T;
    public final String U;
    public final String V;
    public final String W;
    public final int X;
    public final List Y;
    public final int Z;
    public final int a0;
    public final String b0;
    public final String c0;
    public final int d0;
    public final String e0;
    public final byte[] f0;
    public final String g0;
    public final boolean h0;
    public final ok6 i0;
    public final Integer j0;

    public CastDevice(String str, String str2, String str3, String str4, String str5, int i, ArrayList arrayList, int i2, int i3, String str6, String str7, int i4, String str8, byte[] bArr, String str9, boolean z, ok6 ok6Var, Integer num) {
        this.R = str == null ? "" : str;
        str2 = str2 == null ? "" : str2;
        this.S = str2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.T = InetAddress.getByName(str2);
            } catch (UnknownHostException e) {
                e.getMessage();
            }
        }
        this.U = str3 == null ? "" : str3;
        this.V = str4 == null ? "" : str4;
        this.W = str5 == null ? "" : str5;
        this.X = i;
        this.Y = arrayList == null ? new ArrayList() : arrayList;
        this.Z = i2;
        this.a0 = i3;
        this.b0 = str6 == null ? "" : str6;
        this.c0 = str7;
        this.d0 = i4;
        this.e0 = str8;
        this.f0 = bArr;
        this.g0 = str9;
        this.h0 = z;
        this.i0 = ok6Var;
        this.j0 = num;
    }

    public static CastDevice d(Bundle bundle) {
        ClassLoader classLoader;
        if (bundle == null || (classLoader = CastDevice.class.getClassLoader()) == null) {
            return null;
        }
        bundle.setClassLoader(classLoader);
        return (CastDevice) bundle.getParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE");
    }

    public final boolean e(int i) {
        return (this.Z & i) == i;
    }

    public final boolean equals(Object obj) {
        int i;
        byte[] bArr;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CastDevice)) {
            return false;
        }
        CastDevice castDevice = (CastDevice) obj;
        byte[] bArr2 = castDevice.f0;
        int i2 = castDevice.X;
        String str = castDevice.W;
        String str2 = castDevice.R;
        String str3 = this.R;
        if (str3 == null) {
            return str2 == null;
        }
        if (z50.d(str3, str2) && z50.d(this.T, castDevice.T) && z50.d(this.V, castDevice.V) && z50.d(this.U, castDevice.U)) {
            String str4 = this.W;
            if (z50.d(str4, str) && (i = this.X) == i2 && z50.d(this.Y, castDevice.Y) && this.Z == castDevice.Z && this.a0 == castDevice.a0 && z50.d(this.b0, castDevice.b0) && z50.d(Integer.valueOf(this.d0), Integer.valueOf(castDevice.d0)) && z50.d(this.e0, castDevice.e0) && z50.d(this.c0, castDevice.c0) && z50.d(str4, str) && i == i2 && ((((bArr = this.f0) == null && bArr2 == null) || Arrays.equals(bArr, bArr2)) && z50.d(this.g0, castDevice.g0) && this.h0 == castDevice.h0 && z50.d(f(), castDevice.f()))) {
                return true;
            }
        }
        return false;
    }

    public final ok6 f() {
        ok6 ok6Var = this.i0;
        if (ok6Var == null) {
            return (e(32) || e(64)) ? new ok6(1, false, false) : ok6Var;
        }
        return ok6Var;
    }

    public final int hashCode() {
        String str = this.R;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String str = this.U;
        if (!TextUtils.isEmpty(str)) {
            int length = str.length();
            if (length <= 2) {
                str = length == 2 ? "xx" : "x";
            } else {
                str = String.format(locale, "%c%d%c", Character.valueOf(str.charAt(0)), Integer.valueOf(length - 2), Character.valueOf(str.charAt(length - 1)));
            }
        }
        return cd2.B("\"", str, "\" (", this.R, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 2, this.R);
        a66.l(parcel, 3, this.S);
        a66.l(parcel, 4, this.U);
        a66.l(parcel, 5, this.V);
        a66.l(parcel, 6, this.W);
        a66.r(parcel, 7, 4);
        parcel.writeInt(this.X);
        a66.o(parcel, 8, Collections.unmodifiableList(this.Y));
        a66.r(parcel, 9, 4);
        parcel.writeInt(this.Z);
        a66.r(parcel, 10, 4);
        parcel.writeInt(this.a0);
        a66.l(parcel, 11, this.b0);
        a66.l(parcel, 12, this.c0);
        a66.r(parcel, 13, 4);
        parcel.writeInt(this.d0);
        a66.l(parcel, 14, this.e0);
        a66.g(parcel, 15, this.f0);
        a66.l(parcel, 16, this.g0);
        a66.r(parcel, 17, 4);
        parcel.writeInt(this.h0 ? 1 : 0);
        a66.k(parcel, 18, f(), i);
        Integer num = this.j0;
        if (num != null) {
            a66.r(parcel, 19, 4);
            parcel.writeInt(num.intValue());
        }
        a66.q(iP, parcel);
    }
}
