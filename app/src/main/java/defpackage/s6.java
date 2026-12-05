package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s6 extends g2 {
    public static final Parcelable.Creator<s6> CREATOR = new w95(2);
    public final String R;
    public final String S;
    public final long T;
    public final String U;
    public final String V;
    public final String W;
    public final String X;
    public final String Y;
    public final String Z;
    public final long a0;
    public final String b0;
    public final vw4 c0;
    public final tw1 d0;

    public s6(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, long j2, String str9, vw4 vw4Var) {
        this.R = str;
        this.S = str2;
        this.T = j;
        this.U = str3;
        this.V = str4;
        this.W = str5;
        this.X = str6;
        this.Y = str7;
        this.Z = str8;
        this.a0 = j2;
        this.b0 = str9;
        this.c0 = vw4Var;
        if (TextUtils.isEmpty(str6)) {
            this.d0 = new tw1();
            return;
        }
        try {
            this.d0 = new tw1(str6);
        } catch (sw1 e) {
            Locale locale = Locale.ROOT;
            new StringBuilder("Error creating AdBreakClipInfo: ").append(e.getMessage());
            this.X = null;
            this.d0 = new tw1();
        }
    }

    public final tw1 d() {
        tw1 tw1Var = new tw1();
        try {
            tw1Var.y(this.R, TranslateLanguage.INDONESIAN);
            long j = this.T;
            Pattern pattern = z50.a;
            tw1Var.y(Double.valueOf(j / 1000.0d), "duration");
            long j2 = this.a0;
            if (j2 != -1) {
                tw1Var.y(Double.valueOf(j2 / 1000.0d), "whenSkippable");
            }
            String str = this.Y;
            if (str != null) {
                tw1Var.y(str, "contentId");
            }
            String str2 = this.V;
            if (str2 != null) {
                tw1Var.y(str2, "contentType");
            }
            String str3 = this.S;
            if (str3 != null) {
                tw1Var.y(str3, "title");
            }
            String str4 = this.U;
            if (str4 != null) {
                tw1Var.y(str4, "contentUrl");
            }
            String str5 = this.W;
            if (str5 != null) {
                tw1Var.y(str5, "clickThroughUrl");
            }
            tw1 tw1Var2 = this.d0;
            if (tw1Var2 != null) {
                tw1Var.y(tw1Var2, "customData");
            }
            String str6 = this.Z;
            if (str6 != null) {
                tw1Var.y(str6, "posterUrl");
            }
            String str7 = this.b0;
            if (str7 != null) {
                tw1Var.y(str7, "hlsSegmentFormat");
            }
            vw4 vw4Var = this.c0;
            if (vw4Var != null) {
                tw1Var.y(vw4Var.d(), "vastAdsRequest");
            }
        } catch (sw1 unused) {
        }
        return tw1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s6)) {
            return false;
        }
        s6 s6Var = (s6) obj;
        return z50.d(this.R, s6Var.R) && z50.d(this.S, s6Var.S) && this.T == s6Var.T && z50.d(this.U, s6Var.U) && z50.d(this.V, s6Var.V) && z50.d(this.W, s6Var.W) && z50.d(this.X, s6Var.X) && z50.d(this.Y, s6Var.Y) && z50.d(this.Z, s6Var.Z) && this.a0 == s6Var.a0 && z50.d(this.b0, s6Var.b0) && z50.d(this.c0, s6Var.c0);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, this.S, Long.valueOf(this.T), this.U, this.V, this.W, this.X, this.Y, this.Z, Long.valueOf(this.a0), this.b0, this.c0});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 2, this.R);
        a66.l(parcel, 3, this.S);
        a66.r(parcel, 4, 8);
        parcel.writeLong(this.T);
        a66.l(parcel, 5, this.U);
        a66.l(parcel, 6, this.V);
        a66.l(parcel, 7, this.W);
        a66.l(parcel, 8, this.X);
        a66.l(parcel, 9, this.Y);
        a66.l(parcel, 10, this.Z);
        a66.r(parcel, 11, 8);
        parcel.writeLong(this.a0);
        a66.l(parcel, 12, this.b0);
        a66.k(parcel, 13, this.c0, i);
        a66.q(iP, parcel);
    }
}
