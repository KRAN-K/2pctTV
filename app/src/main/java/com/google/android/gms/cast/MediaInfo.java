package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.a66;
import defpackage.ad2;
import defpackage.g2;
import defpackage.gj5;
import defpackage.ja4;
import defpackage.rw1;
import defpackage.rz1;
import defpackage.s6;
import defpackage.sw1;
import defpackage.t6;
import defpackage.tw1;
import defpackage.ur5;
import defpackage.vw4;
import defpackage.w95;
import defpackage.yq5;
import defpackage.z50;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class MediaInfo extends g2 implements ReflectedParcelable {
    public static final Parcelable.Creator<MediaInfo> CREATOR;
    public final String R;
    public final int S;
    public final String T;
    public final ad2 U;
    public final long V;
    public final List W;
    public final ja4 X;
    public String Y;
    public List Z;
    public List a0;
    public final String b0;
    public final vw4 c0;
    public final long d0;
    public final String e0;
    public final String f0;
    public final String g0;
    public final String h0;
    public final tw1 i0;

    static {
        Pattern pattern = z50.a;
        CREATOR = new w95(16);
    }

    public MediaInfo(String str, int i, String str2, ad2 ad2Var, long j, List list, ja4 ja4Var, String str3, ArrayList arrayList, ArrayList arrayList2, String str4, vw4 vw4Var, long j2, String str5, String str6, String str7, String str8) {
        this.R = str;
        this.S = i;
        this.T = str2;
        this.U = ad2Var;
        this.V = j;
        this.W = list;
        this.X = ja4Var;
        this.Y = str3;
        if (str3 != null) {
            try {
                this.i0 = new tw1(this.Y);
            } catch (sw1 unused) {
                this.i0 = null;
                this.Y = null;
            }
        } else {
            this.i0 = null;
        }
        this.Z = arrayList;
        this.a0 = arrayList2;
        this.b0 = str4;
        this.c0 = vw4Var;
        this.d0 = j2;
        this.e0 = str5;
        this.f0 = str6;
        this.g0 = str7;
        this.h0 = str8;
        if (this.R == null && str6 == null && str4 == null) {
            throw new IllegalArgumentException("Either contentID or contentUrl or entity should be set");
        }
    }

    public final tw1 d() {
        String str;
        tw1 tw1Var = new tw1();
        try {
            tw1Var.y(this.R, "contentId");
            tw1Var.A(this.f0, "contentUrl");
            int i = this.S;
            if (i != 1) {
                str = i != 2 ? "NONE" : "LIVE";
            } else {
                str = "BUFFERED";
            }
            tw1Var.y(str, "streamType");
            String str2 = this.T;
            if (str2 != null) {
                tw1Var.y(str2, "contentType");
            }
            ad2 ad2Var = this.U;
            if (ad2Var != null) {
                tw1Var.y(ad2Var.e(), "metadata");
            }
            long j = this.V;
            if (j <= -1) {
                tw1Var.y(tw1.c, "duration");
            } else {
                Pattern pattern = z50.a;
                tw1Var.y(Double.valueOf(j / 1000.0d), "duration");
            }
            List list = this.W;
            if (list != null) {
                rw1 rw1Var = new rw1();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    rw1Var.put(((MediaTrack) it.next()).d());
                }
                tw1Var.y(rw1Var, "tracks");
            }
            ja4 ja4Var = this.X;
            if (ja4Var != null) {
                tw1Var.y(ja4Var.d(), "textTrackStyle");
            }
            tw1 tw1Var2 = this.i0;
            if (tw1Var2 != null) {
                tw1Var.y(tw1Var2, "customData");
            }
            String str3 = this.b0;
            if (str3 != null) {
                tw1Var.y(str3, "entity");
            }
            if (this.Z != null) {
                rw1 rw1Var2 = new rw1();
                Iterator it2 = this.Z.iterator();
                while (it2.hasNext()) {
                    rw1Var2.put(((t6) it2.next()).d());
                }
                tw1Var.y(rw1Var2, "breaks");
            }
            if (this.a0 != null) {
                rw1 rw1Var3 = new rw1();
                Iterator it3 = this.a0.iterator();
                while (it3.hasNext()) {
                    rw1Var3.put(((s6) it3.next()).d());
                }
                tw1Var.y(rw1Var3, "breakClips");
            }
            vw4 vw4Var = this.c0;
            if (vw4Var != null) {
                tw1Var.y(vw4Var.d(), "vmapAdsRequest");
            }
            long j2 = this.d0;
            if (j2 != -1) {
                Pattern pattern2 = z50.a;
                tw1Var.y(Double.valueOf(j2 / 1000.0d), "startAbsoluteTime");
            }
            tw1Var.A(this.e0, "atvEntity");
            String str4 = this.g0;
            if (str4 != null) {
                tw1Var.y(str4, "hlsSegmentFormat");
            }
            String str5 = this.h0;
            if (str5 != null) {
                tw1Var.y(str5, "hlsVideoSegmentFormat");
            }
        } catch (sw1 unused) {
        }
        return tw1Var;
    }

    public final void e(tw1 tw1Var) {
        long j;
        s6 s6Var;
        t6 t6Var;
        HashMap map = tw1Var.a;
        long j2 = 0;
        if (map.containsKey("breaks")) {
            rw1 rw1VarH = tw1Var.h("breaks");
            ArrayList arrayList = rw1VarH.R;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int i = 0;
            j = 1000;
            while (i < arrayList.size()) {
                tw1 tw1VarF = rw1VarH.f(i);
                HashMap map2 = tw1VarF.a;
                if (map2.containsKey(TranslateLanguage.INDONESIAN) && map2.containsKey("position")) {
                    try {
                        String strK = tw1VarF.k(TranslateLanguage.INDONESIAN);
                        long j3 = tw1VarF.j("position");
                        Pattern pattern = z50.a;
                        long j4 = j3 * 1000;
                        boolean zP = tw1VarF.p("isWatched", false);
                        long jU = tw1VarF.u(j2, "duration") * 1000;
                        rw1 rw1VarS = tw1VarF.s("breakClipIds");
                        String[] strArr = new String[0];
                        if (rw1VarS != null) {
                            strArr = new String[rw1VarS.R.size()];
                            for (int i2 = 0; i2 < rw1VarS.R.size(); i2++) {
                                strArr[i2] = rw1VarS.g(i2);
                            }
                        }
                        t6Var = new t6(j4, strK, jU, zP, strArr, tw1VarF.p("isEmbedded", false), tw1VarF.p("expanded", false));
                    } catch (sw1 e) {
                        e.getMessage();
                        Locale locale = Locale.ROOT;
                        t6Var = null;
                    }
                } else {
                    t6Var = null;
                }
                if (t6Var == null) {
                    arrayList2.clear();
                    break;
                } else {
                    arrayList2.add(t6Var);
                    i++;
                    j2 = 0;
                }
            }
            this.Z = new ArrayList(arrayList2);
        } else {
            j = 1000;
        }
        if (map.containsKey("breakClips")) {
            rw1 rw1VarH2 = tw1Var.h("breakClips");
            ArrayList arrayList3 = rw1VarH2.R;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                tw1 tw1VarF2 = rw1VarH2.f(i3);
                HashMap map3 = tw1VarF2.a;
                if (map3.containsKey(TranslateLanguage.INDONESIAN)) {
                    try {
                        String strK2 = tw1VarF2.k(TranslateLanguage.INDONESIAN);
                        try {
                            long jU2 = tw1VarF2.u(0L, "duration") * j;
                            String strA = z50.a(tw1VarF2, "clickThroughUrl");
                            String strA2 = z50.a(tw1VarF2, "contentUrl");
                            String strA3 = z50.a(tw1VarF2, "mimeType");
                            if (strA3 == null) {
                                strA3 = z50.a(tw1VarF2, "contentType");
                            }
                            String str = strA3;
                            String strA4 = z50.a(tw1VarF2, "title");
                            tw1 tw1VarT = tw1VarF2.t("customData");
                            String strA5 = z50.a(tw1VarF2, "contentId");
                            String strA6 = z50.a(tw1VarF2, "posterUrl");
                            long jIntValue = map3.containsKey("whenSkippable") ? ((long) ((Integer) tw1VarF2.b("whenSkippable")).intValue()) * j : -1L;
                            String strA7 = z50.a(tw1VarF2, "hlsSegmentFormat");
                            tw1 tw1VarT2 = tw1VarF2.t("vastAdsRequest");
                            s6Var = new s6(strK2, strA4, jU2, strA2, str, strA, (tw1VarT == null || tw1VarT.a.size() == 0) ? null : tw1VarT.toString(), strA5, strA6, jIntValue, strA7, tw1VarT2 == null ? null : new vw4(z50.a(tw1VarT2, "adTagUrl"), z50.a(tw1VarT2, "adsResponse")));
                        } catch (sw1 e2) {
                            e = e2;
                            e.getMessage();
                            Locale locale2 = Locale.ROOT;
                            s6Var = null;
                        }
                    } catch (sw1 e3) {
                        e = e3;
                    }
                } else {
                    s6Var = null;
                }
                if (s6Var == null) {
                    arrayList4.clear();
                    break;
                }
                arrayList4.add(s6Var);
            }
            this.a0 = new ArrayList(arrayList4);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaInfo)) {
            return false;
        }
        MediaInfo mediaInfo = (MediaInfo) obj;
        tw1 tw1Var = this.i0;
        boolean z = tw1Var == null;
        tw1 tw1Var2 = mediaInfo.i0;
        if (z != (tw1Var2 == null)) {
            return false;
        }
        return (tw1Var == null || tw1Var2 == null || rz1.a(tw1Var, tw1Var2)) && z50.d(this.R, mediaInfo.R) && this.S == mediaInfo.S && z50.d(this.T, mediaInfo.T) && z50.d(this.U, mediaInfo.U) && this.V == mediaInfo.V && z50.d(this.W, mediaInfo.W) && z50.d(this.X, mediaInfo.X) && z50.d(this.Z, mediaInfo.Z) && z50.d(this.a0, mediaInfo.a0) && z50.d(this.b0, mediaInfo.b0) && z50.d(this.c0, mediaInfo.c0) && this.d0 == mediaInfo.d0 && z50.d(this.e0, mediaInfo.e0) && z50.d(this.f0, mediaInfo.f0) && z50.d(this.g0, mediaInfo.g0) && z50.d(this.h0, mediaInfo.h0);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.R, Integer.valueOf(this.S), this.T, this.U, Long.valueOf(this.V), String.valueOf(this.i0), this.W, this.X, this.Z, this.a0, this.b0, this.c0, Long.valueOf(this.d0), this.e0, this.g0, this.h0});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        tw1 tw1Var = this.i0;
        this.Y = tw1Var == null ? null : tw1Var.toString();
        int iP = a66.p(20293, parcel);
        String str = this.R;
        if (str == null) {
            str = "";
        }
        a66.l(parcel, 2, str);
        a66.r(parcel, 3, 4);
        parcel.writeInt(this.S);
        a66.l(parcel, 4, this.T);
        a66.k(parcel, 5, this.U, i);
        a66.r(parcel, 6, 8);
        parcel.writeLong(this.V);
        a66.o(parcel, 7, this.W);
        a66.k(parcel, 8, this.X, i);
        a66.l(parcel, 9, this.Y);
        List list = this.Z;
        a66.o(parcel, 10, list == null ? null : Collections.unmodifiableList(list));
        List list2 = this.a0;
        a66.o(parcel, 11, list2 != null ? Collections.unmodifiableList(list2) : null);
        a66.l(parcel, 12, this.b0);
        a66.k(parcel, 13, this.c0, i);
        a66.r(parcel, 14, 8);
        parcel.writeLong(this.d0);
        a66.l(parcel, 15, this.e0);
        a66.l(parcel, 16, this.f0);
        a66.l(parcel, 17, this.g0);
        a66.l(parcel, 18, this.h0);
        a66.q(iP, parcel);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaInfo(tw1 tw1Var) {
        String str;
        vw4 vw4Var;
        int i;
        int i2;
        int i3;
        rw1 rw1Var;
        ur5 ur5VarJ;
        String strW = tw1Var.w("contentId", "");
        HashMap map = tw1Var.a;
        String str2 = "";
        this(strW, -1, null, null, -1L, null, null, null, null, null, null, null, -1L, null, null, null, null);
        String strW2 = tw1Var.w("streamType", "NONE");
        int i4 = 0;
        if ("NONE".equals(strW2)) {
            this.S = 0;
        } else if ("BUFFERED".equals(strW2)) {
            this.S = 1;
        } else if ("LIVE".equals(strW2)) {
            this.S = 2;
        } else {
            this.S = -1;
        }
        this.T = z50.a(tw1Var, "contentType");
        if (map.containsKey("metadata")) {
            tw1 tw1VarI = tw1Var.i("metadata");
            ad2 ad2Var = new ad2(tw1VarI.g("metadataType"));
            this.U = ad2Var;
            ad2Var.f(tw1VarI);
        }
        this.V = -1L;
        if (this.S != 2 && map.containsKey("duration") && !tw1Var.m("duration")) {
            double dQ = tw1Var.q("duration", 0.0d);
            if (!Double.isNaN(dQ) && !Double.isInfinite(dQ) && dQ >= 0.0d) {
                this.V = (long) (dQ * 1000.0d);
            }
        }
        int i5 = 4;
        if (map.containsKey("tracks")) {
            ArrayList arrayList = new ArrayList();
            rw1 rw1VarH = tw1Var.h("tracks");
            int i6 = 0;
            while (i6 < rw1VarH.R.size()) {
                tw1 tw1VarF = rw1VarH.f(i6);
                HashMap map2 = tw1VarF.a;
                long j = tw1VarF.j("trackId");
                String str3 = str2;
                String strW3 = tw1VarF.w("type", str3);
                if ("TEXT".equals(strW3)) {
                    i2 = 1;
                } else if ("AUDIO".equals(strW3)) {
                    i2 = 2;
                } else {
                    i2 = "VIDEO".equals(strW3) ? 3 : i4;
                }
                String strA = z50.a(tw1VarF, "trackContentId");
                String strA2 = z50.a(tw1VarF, "trackContentType");
                String strA3 = z50.a(tw1VarF, "name");
                String strA4 = z50.a(tw1VarF, TMDb3.Params.Key.LANGUAGE);
                if (map2.containsKey("subtype")) {
                    String strK = tw1VarF.k("subtype");
                    if ("SUBTITLES".equals(strK)) {
                        i3 = 1;
                    } else if ("CAPTIONS".equals(strK)) {
                        i3 = 2;
                    } else if ("DESCRIPTIONS".equals(strK)) {
                        i3 = 3;
                    } else if ("CHAPTERS".equals(strK)) {
                        i3 = i5;
                    } else {
                        i3 = "METADATA".equals(strK) ? 5 : -1;
                    }
                } else {
                    i3 = i4;
                }
                if (map2.containsKey("roles")) {
                    Object[] objArrCopyOf = new Object[i5];
                    rw1 rw1VarH2 = tw1VarF.h("roles");
                    int i7 = i4;
                    int i8 = i7;
                    while (i8 < rw1VarH2.R.size()) {
                        String strK2 = rw1VarH2.k(i8, str3);
                        strK2.getClass();
                        int i9 = i7 + 1;
                        rw1 rw1Var2 = rw1VarH;
                        int length = objArrCopyOf.length;
                        if (length < i9) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, gj5.d(length, i9));
                        }
                        objArrCopyOf[i7] = strK2;
                        i8++;
                        i7 = i9;
                        rw1VarH = rw1Var2;
                    }
                    rw1Var = rw1VarH;
                    ur5VarJ = yq5.j(i7, objArrCopyOf);
                } else {
                    rw1Var = rw1VarH;
                    ur5VarJ = null;
                }
                arrayList.add(new MediaTrack(j, i2, strA, strA2, strA3, strA4, i3, ur5VarJ, tw1VarF.t("customData")));
                i6++;
                str2 = str3;
                rw1VarH = rw1Var;
                i4 = 0;
                i5 = 4;
            }
            str = str2;
            this.W = new ArrayList(arrayList);
        } else {
            str = str2;
            this.W = null;
        }
        if (map.containsKey("textTrackStyle")) {
            tw1 tw1VarI2 = tw1Var.i("textTrackStyle");
            ja4 ja4Var = new ja4();
            ja4Var.R = (float) tw1VarI2.q("fontScale", 1.0d);
            ja4Var.S = ja4.e(tw1VarI2.w("foregroundColor", str));
            ja4Var.T = ja4.e(tw1VarI2.w("backgroundColor", str));
            HashMap map3 = tw1VarI2.a;
            if (map3.containsKey("edgeType")) {
                String strK3 = tw1VarI2.k("edgeType");
                if ("NONE".equals(strK3)) {
                    ja4Var.U = 0;
                } else if ("OUTLINE".equals(strK3)) {
                    ja4Var.U = 1;
                } else if ("DROP_SHADOW".equals(strK3)) {
                    ja4Var.U = 2;
                } else if ("RAISED".equals(strK3)) {
                    ja4Var.U = 3;
                } else if ("DEPRESSED".equals(strK3)) {
                    ja4Var.U = 4;
                }
            }
            ja4Var.V = ja4.e(tw1VarI2.w("edgeColor", str));
            if (map3.containsKey("windowType")) {
                String strK4 = tw1VarI2.k("windowType");
                if ("NONE".equals(strK4)) {
                    ja4Var.W = 0;
                } else if ("NORMAL".equals(strK4)) {
                    ja4Var.W = 1;
                } else if ("ROUNDED_CORNERS".equals(strK4)) {
                    i = 2;
                    ja4Var.W = 2;
                }
                i = 2;
            } else {
                i = 2;
            }
            ja4Var.X = ja4.e(tw1VarI2.w("windowColor", str));
            if (ja4Var.W == i) {
                ja4Var.Y = tw1VarI2.r(0, "windowRoundedCornerRadius");
            }
            ja4Var.Z = z50.a(tw1VarI2, "fontFamily");
            if (map3.containsKey("fontGenericFamily")) {
                String strK5 = tw1VarI2.k("fontGenericFamily");
                if ("SANS_SERIF".equals(strK5)) {
                    ja4Var.a0 = 0;
                } else if ("MONOSPACED_SANS_SERIF".equals(strK5)) {
                    ja4Var.a0 = 1;
                } else if ("SERIF".equals(strK5)) {
                    ja4Var.a0 = 2;
                } else if ("MONOSPACED_SERIF".equals(strK5)) {
                    ja4Var.a0 = 3;
                } else if ("CASUAL".equals(strK5)) {
                    ja4Var.a0 = 4;
                } else if ("CURSIVE".equals(strK5)) {
                    ja4Var.a0 = 5;
                } else if ("SMALL_CAPITALS".equals(strK5)) {
                    ja4Var.a0 = 6;
                }
            }
            if (map3.containsKey("fontStyle")) {
                String strK6 = tw1VarI2.k("fontStyle");
                if ("NORMAL".equals(strK6)) {
                    ja4Var.b0 = 0;
                } else if ("BOLD".equals(strK6)) {
                    ja4Var.b0 = 1;
                } else if ("ITALIC".equals(strK6)) {
                    ja4Var.b0 = 2;
                } else if ("BOLD_ITALIC".equals(strK6)) {
                    ja4Var.b0 = 3;
                }
            }
            ja4Var.d0 = tw1VarI2.t("customData");
            this.X = ja4Var;
            vw4Var = null;
        } else {
            vw4Var = null;
            this.X = null;
        }
        e(tw1Var);
        this.i0 = tw1Var.t("customData");
        this.b0 = z50.a(tw1Var, "entity");
        this.e0 = z50.a(tw1Var, "atvEntity");
        tw1 tw1VarT = tw1Var.t("vmapAdsRequest");
        this.c0 = tw1VarT == null ? vw4Var : new vw4(z50.a(tw1VarT, "adTagUrl"), z50.a(tw1VarT, "adsResponse"));
        if (map.containsKey("startAbsoluteTime") && !tw1Var.m("startAbsoluteTime")) {
            double dQ2 = tw1Var.q("startAbsoluteTime", Double.NaN);
            if (!Double.isNaN(dQ2) && !Double.isInfinite(dQ2) && dQ2 >= 0) {
                this.d0 = (long) (dQ2 * 1000.0d);
            }
        }
        if (map.containsKey("contentUrl")) {
            this.f0 = tw1Var.w("contentUrl", str);
        }
        this.g0 = z50.a(tw1Var, "hlsSegmentFormat");
        this.h0 = z50.a(tw1Var, "hlsVideoSegmentFormat");
    }
}
