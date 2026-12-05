package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.a66;
import defpackage.g2;
import defpackage.rw1;
import defpackage.rz1;
import defpackage.sw1;
import defpackage.tw1;
import defpackage.w95;
import defpackage.z50;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class MediaTrack extends g2 implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaTrack> CREATOR = new w95(27);
    public final long R;
    public final int S;
    public final String T;
    public final String U;
    public final String V;
    public final String W;
    public final int X;
    public final List Y;
    public String Z;
    public final tw1 a0;

    public MediaTrack(long j, int i, String str, String str2, String str3, String str4, int i2, List list, tw1 tw1Var) {
        this.R = j;
        this.S = i;
        this.T = str;
        this.U = str2;
        this.V = str3;
        this.W = str4;
        this.X = i2;
        this.Y = list;
        this.a0 = tw1Var;
    }

    public final tw1 d() {
        String str = this.W;
        tw1 tw1Var = new tw1();
        try {
            tw1Var.y(Long.valueOf(this.R), "trackId");
            int i = this.S;
            if (i == 1) {
                tw1Var.y("TEXT", "type");
            } else if (i == 2) {
                tw1Var.y("AUDIO", "type");
            } else if (i == 3) {
                tw1Var.y("VIDEO", "type");
            }
            String str2 = this.T;
            if (str2 != null) {
                tw1Var.y(str2, "trackContentId");
            }
            String str3 = this.U;
            if (str3 != null) {
                tw1Var.y(str3, "trackContentType");
            }
            String str4 = this.V;
            if (str4 != null) {
                tw1Var.y(str4, "name");
            }
            if (!TextUtils.isEmpty(str)) {
                tw1Var.y(str, TMDb3.Params.Key.LANGUAGE);
            }
            int i2 = this.X;
            if (i2 == 1) {
                tw1Var.y("SUBTITLES", "subtype");
            } else if (i2 == 2) {
                tw1Var.y("CAPTIONS", "subtype");
            } else if (i2 == 3) {
                tw1Var.y("DESCRIPTIONS", "subtype");
            } else if (i2 == 4) {
                tw1Var.y("CHAPTERS", "subtype");
            } else if (i2 == 5) {
                tw1Var.y("METADATA", "subtype");
            }
            List list = this.Y;
            if (list != null) {
                tw1Var.y(new rw1((Collection) list), "roles");
            }
            tw1 tw1Var2 = this.a0;
            if (tw1Var2 != null) {
                tw1Var.y(tw1Var2, "customData");
            }
        } catch (sw1 unused) {
        }
        return tw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaTrack)) {
            return false;
        }
        MediaTrack mediaTrack = (MediaTrack) obj;
        tw1 tw1Var = this.a0;
        boolean z = tw1Var == null;
        tw1 tw1Var2 = mediaTrack.a0;
        if (z != (tw1Var2 == null)) {
            return false;
        }
        return (tw1Var == null || tw1Var2 == null || rz1.a(tw1Var, tw1Var2)) && this.R == mediaTrack.R && this.S == mediaTrack.S && z50.d(this.T, mediaTrack.T) && z50.d(this.U, mediaTrack.U) && z50.d(this.V, mediaTrack.V) && z50.d(this.W, mediaTrack.W) && this.X == mediaTrack.X && z50.d(this.Y, mediaTrack.Y);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.R), Integer.valueOf(this.S), this.T, this.U, this.V, this.W, Integer.valueOf(this.X), this.Y, String.valueOf(this.a0)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        tw1 tw1Var = this.a0;
        this.Z = tw1Var == null ? null : tw1Var.toString();
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 2, 8);
        parcel.writeLong(this.R);
        a66.r(parcel, 3, 4);
        parcel.writeInt(this.S);
        a66.l(parcel, 4, this.T);
        a66.l(parcel, 5, this.U);
        a66.l(parcel, 6, this.V);
        a66.l(parcel, 7, this.W);
        a66.r(parcel, 8, 4);
        parcel.writeInt(this.X);
        a66.m(parcel, 9, this.Y);
        a66.l(parcel, 10, this.Z);
        a66.q(iP, parcel);
    }
}
