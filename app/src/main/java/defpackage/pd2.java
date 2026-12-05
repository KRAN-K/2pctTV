package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pd2 extends g2 {
    public static final Parcelable.Creator<pd2> CREATOR = new w95(25);
    public MediaInfo R;
    public int S;
    public boolean T;
    public double U;
    public double V;
    public double W;
    public long[] X;
    public String Y;
    public tw1 Z;

    public pd2(MediaInfo mediaInfo, int i, boolean z, double d, double d2, double d3, long[] jArr, String str) {
        this.R = mediaInfo;
        this.S = i;
        this.T = z;
        this.U = d;
        this.V = d2;
        this.W = d3;
        this.X = jArr;
        this.Y = str;
        if (str == null) {
            this.Z = null;
            return;
        }
        try {
            this.Z = new tw1(this.Y);
        } catch (sw1 unused) {
            this.Z = null;
            this.Y = null;
        }
    }

    public final boolean d(tw1 tw1Var) {
        boolean z;
        long[] jArr;
        boolean zE;
        int iG;
        HashMap map = tw1Var.a;
        boolean z2 = false;
        if (map.containsKey("media")) {
            this.R = new MediaInfo(tw1Var.i("media"));
            z = true;
        } else {
            z = false;
        }
        if (map.containsKey("itemId") && this.S != (iG = tw1Var.g("itemId"))) {
            this.S = iG;
            z = true;
        }
        if (map.containsKey("autoplay") && this.T != (zE = tw1Var.e("autoplay"))) {
            this.T = zE;
            z = true;
        }
        double dQ = tw1Var.q("startTime", Double.NaN);
        if (Double.isNaN(dQ) != Double.isNaN(this.U) || (!Double.isNaN(dQ) && Math.abs(dQ - this.U) > 1.0E-7d)) {
            this.U = dQ;
            z = true;
        }
        if (map.containsKey("playbackDuration")) {
            double dF = tw1Var.f("playbackDuration");
            if (Math.abs(dF - this.V) > 1.0E-7d) {
                this.V = dF;
                z = true;
            }
        }
        if (map.containsKey("preloadTime")) {
            double dF2 = tw1Var.f("preloadTime");
            if (Math.abs(dF2 - this.W) > 1.0E-7d) {
                this.W = dF2;
                z = true;
            }
        }
        if (map.containsKey("activeTrackIds")) {
            rw1 rw1VarH = tw1Var.h("activeTrackIds");
            int size = rw1VarH.R.size();
            jArr = new long[size];
            for (int i = 0; i < size; i++) {
                jArr[i] = rw1VarH.getLong(i);
            }
            long[] jArr2 = this.X;
            if (jArr2 == null || jArr2.length != size) {
                z2 = true;
                break;
            }
            for (int i2 = 0; i2 < size; i2++) {
                if (this.X[i2] != jArr[i2]) {
                    z2 = true;
                    break;
                }
            }
        } else {
            jArr = null;
        }
        if (z2) {
            this.X = jArr;
            z = true;
        }
        if (!map.containsKey("customData")) {
            return z;
        }
        this.Z = tw1Var.i("customData");
        return true;
    }

    public final tw1 e() {
        tw1 tw1Var = new tw1();
        try {
            MediaInfo mediaInfo = this.R;
            if (mediaInfo != null) {
                tw1Var.y(mediaInfo.d(), "media");
            }
            int i = this.S;
            if (i != 0) {
                tw1Var.y(Integer.valueOf(i), "itemId");
            }
            tw1Var.z("autoplay", this.T);
            if (!Double.isNaN(this.U)) {
                tw1Var.y(Double.valueOf(this.U), "startTime");
            }
            double d = this.V;
            if (d != Double.POSITIVE_INFINITY) {
                tw1Var.y(Double.valueOf(d), "playbackDuration");
            }
            tw1Var.y(Double.valueOf(this.W), "preloadTime");
            if (this.X != null) {
                rw1 rw1Var = new rw1();
                for (long j : this.X) {
                    rw1Var.put(Long.valueOf(j));
                }
                tw1Var.y(rw1Var, "activeTrackIds");
            }
            tw1 tw1Var2 = this.Z;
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
        if (!(obj instanceof pd2)) {
            return false;
        }
        pd2 pd2Var = (pd2) obj;
        tw1 tw1Var = this.Z;
        boolean z = tw1Var == null;
        tw1 tw1Var2 = pd2Var.Z;
        if (z != (tw1Var2 == null)) {
            return false;
        }
        return (tw1Var == null || tw1Var2 == null || rz1.a(tw1Var, tw1Var2)) && z50.d(this.R, pd2Var.R) && this.S == pd2Var.S && this.T == pd2Var.T && ((Double.isNaN(this.U) && Double.isNaN(pd2Var.U)) || this.U == pd2Var.U) && this.V == pd2Var.V && this.W == pd2Var.W && Arrays.equals(this.X, pd2Var.X);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, Integer.valueOf(this.S), Boolean.valueOf(this.T), Double.valueOf(this.U), Double.valueOf(this.V), Double.valueOf(this.W), Integer.valueOf(Arrays.hashCode(this.X)), String.valueOf(this.Z)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        tw1 tw1Var = this.Z;
        this.Y = tw1Var == null ? null : tw1Var.toString();
        int iP = a66.p(20293, parcel);
        a66.k(parcel, 2, this.R, i);
        int i2 = this.S;
        a66.r(parcel, 3, 4);
        parcel.writeInt(i2);
        boolean z = this.T;
        a66.r(parcel, 4, 4);
        parcel.writeInt(z ? 1 : 0);
        double d = this.U;
        a66.r(parcel, 5, 8);
        parcel.writeDouble(d);
        double d2 = this.V;
        a66.r(parcel, 6, 8);
        parcel.writeDouble(d2);
        double d3 = this.W;
        a66.r(parcel, 7, 8);
        parcel.writeDouble(d3);
        a66.j(parcel, 8, this.X);
        a66.l(parcel, 9, this.Y);
        a66.q(iP, parcel);
    }

    public pd2(tw1 tw1Var) {
        this(null, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        d(tw1Var);
    }
}
