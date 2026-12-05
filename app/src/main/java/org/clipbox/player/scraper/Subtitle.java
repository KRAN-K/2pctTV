package org.clipbox.player.scraper;

import androidx.annotation.Keep;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class Subtitle {
    private final String label;
    private final String language;
    private final String url;

    public Subtitle(String str, String str2, String str3) {
        xv1.f(str, "url");
        xv1.f(str2, TMDb3.Params.Key.LANGUAGE);
        this.url = str;
        this.language = str2;
        this.label = str3;
    }

    public static /* synthetic */ Subtitle copy$default(Subtitle subtitle, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subtitle.url;
        }
        if ((i & 2) != 0) {
            str2 = subtitle.language;
        }
        if ((i & 4) != 0) {
            str3 = subtitle.label;
        }
        return subtitle.copy(str, str2, str3);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.language;
    }

    public final String component3() {
        return this.label;
    }

    public final Subtitle copy(String str, String str2, String str3) {
        xv1.f(str, "url");
        xv1.f(str2, TMDb3.Params.Key.LANGUAGE);
        return new Subtitle(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Subtitle)) {
            return false;
        }
        Subtitle subtitle = (Subtitle) obj;
        return xv1.a(this.url, subtitle.url) && xv1.a(this.language, subtitle.language) && xv1.a(this.label, subtitle.label);
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iC = sc0.c(this.url.hashCode() * 31, 31, this.language);
        String str = this.label;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.url;
        String str2 = this.language;
        return sc0.i(t00.t("Subtitle(url=", str, ", language=", str2, ", label="), this.label, ")");
    }

    public /* synthetic */ Subtitle(String str, String str2, String str3, int i, tp0 tp0Var) {
        this(str, str2, (i & 4) != 0 ? null : str3);
    }
}
