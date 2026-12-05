package org.clipbox.player.api;

import androidx.annotation.Keep;
import defpackage.dm3;
import defpackage.o56;
import defpackage.sc0;
import defpackage.tp0;
import defpackage.u95;
import defpackage.xv1;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class TmdbApi$TmdbEpisode {
    private final String airDate;
    private final String name;
    private final int number;
    private final String overview;
    private final int runtime;
    private final String stillPath;

    public TmdbApi$TmdbEpisode(int i, String str, String str2, String str3, String str4, int i2) {
        xv1.f(str, "name");
        xv1.f(str2, "overview");
        this.number = i;
        this.name = str;
        this.overview = str2;
        this.stillPath = str3;
        this.airDate = str4;
        this.runtime = i2;
    }

    public static /* synthetic */ TmdbApi$TmdbEpisode copy$default(TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, int i, String str, String str2, String str3, String str4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = tmdbApi$TmdbEpisode.number;
        }
        if ((i3 & 2) != 0) {
            str = tmdbApi$TmdbEpisode.name;
        }
        if ((i3 & 4) != 0) {
            str2 = tmdbApi$TmdbEpisode.overview;
        }
        if ((i3 & 8) != 0) {
            str3 = tmdbApi$TmdbEpisode.stillPath;
        }
        if ((i3 & 16) != 0) {
            str4 = tmdbApi$TmdbEpisode.airDate;
        }
        if ((i3 & 32) != 0) {
            i2 = tmdbApi$TmdbEpisode.runtime;
        }
        String str5 = str4;
        int i4 = i2;
        return tmdbApi$TmdbEpisode.copy(i, str, str2, str3, str5, i4);
    }

    public static /* synthetic */ boolean isUpcoming$default(TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return tmdbApi$TmdbEpisode.isUpcoming(date);
    }

    private final String stillSizeFor(int i) {
        if (i <= 92) {
            return "w92";
        }
        if (i <= 185) {
            return "w185";
        }
        if (i <= 300) {
            return "w300";
        }
        if (i <= 500) {
            return "w500";
        }
        return i <= 780 ? "w780" : "w1280";
    }

    public final int component1() {
        return this.number;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.overview;
    }

    public final String component4() {
        return this.stillPath;
    }

    public final String component5() {
        return this.airDate;
    }

    public final int component6() {
        return this.runtime;
    }

    public final TmdbApi$TmdbEpisode copy(int i, String str, String str2, String str3, String str4, int i2) {
        xv1.f(str, "name");
        xv1.f(str2, "overview");
        return new TmdbApi$TmdbEpisode(i, str, str2, str3, str4, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TmdbApi$TmdbEpisode)) {
            return false;
        }
        TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode = (TmdbApi$TmdbEpisode) obj;
        return this.number == tmdbApi$TmdbEpisode.number && xv1.a(this.name, tmdbApi$TmdbEpisode.name) && xv1.a(this.overview, tmdbApi$TmdbEpisode.overview) && xv1.a(this.stillPath, tmdbApi$TmdbEpisode.stillPath) && xv1.a(this.airDate, tmdbApi$TmdbEpisode.airDate) && this.runtime == tmdbApi$TmdbEpisode.runtime;
    }

    public final String getAirDate() {
        return this.airDate;
    }

    public final String getName() {
        return this.name;
    }

    public final int getNumber() {
        return this.number;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final int getRuntime() {
        return this.runtime;
    }

    public final String getStillPath() {
        return this.stillPath;
    }

    public int hashCode() {
        int iC = sc0.c(sc0.c(Integer.hashCode(this.number) * 31, 31, this.name), 31, this.overview);
        String str = this.stillPath;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.airDate;
        return Integer.hashCode(this.runtime) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final boolean isUpcoming(Date date) {
        Object objA;
        xv1.f(date, "now");
        String str = this.airDate;
        boolean z = false;
        if (str == null) {
            return false;
        }
        try {
            Date date2 = new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(str);
            if (date2 != null && date2.after(date)) {
                z = true;
            }
            objA = Boolean.valueOf(z);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        return ((Boolean) objA).booleanValue();
    }

    public final String prettyDate() {
        Object objA;
        String str = this.airDate;
        if (str == null) {
            return null;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("d MMM yyyy", Locale.getDefault());
            Date date = simpleDateFormat.parse(str);
            xv1.c(date);
            objA = simpleDateFormat2.format(date);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = str;
        if (!(objA instanceof dm3)) {
            obj = objA;
        }
        return (String) obj;
    }

    public final String stillUrl(int i) {
        return TmdbImages.INSTANCE.url(this.stillPath, stillSizeFor(i));
    }

    public String toString() {
        int i = this.number;
        String str = this.name;
        String str2 = this.overview;
        String str3 = this.stillPath;
        String str4 = this.airDate;
        int i2 = this.runtime;
        StringBuilder sbH = u95.h("TmdbEpisode(number=", ", name=", str, ", overview=", i);
        sc0.u(sbH, str2, ", stillPath=", str3, ", airDate=");
        sbH.append(str4);
        sbH.append(", runtime=");
        sbH.append(i2);
        sbH.append(")");
        return sbH.toString();
    }

    public /* synthetic */ TmdbApi$TmdbEpisode(int i, String str, String str2, String str3, String str4, int i2, int i3, tp0 tp0Var) {
        this(i, str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? 0 : i2);
    }
}
