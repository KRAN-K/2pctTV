package org.clipbox.player.scraper;

import androidx.annotation.Keep;
import defpackage.cd2;
import defpackage.j21;
import defpackage.k21;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.xv1;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class StreamSource {
    private final int expectedSec;
    private final Map<String, String> headers;
    private final String provider;
    private final String quality;
    private final List<Subtitle> subtitles;
    private final String type;
    private final String url;

    public StreamSource(String str, String str2, String str3, String str4, Map<String, String> map, List<Subtitle> list, int i) {
        xv1.f(str, "provider");
        xv1.f(str2, "url");
        xv1.f(str4, "type");
        xv1.f(map, "headers");
        xv1.f(list, "subtitles");
        this.provider = str;
        this.url = str2;
        this.quality = str3;
        this.type = str4;
        this.headers = map;
        this.subtitles = list;
        this.expectedSec = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StreamSource copy$default(StreamSource streamSource, String str, String str2, String str3, String str4, Map map, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = streamSource.provider;
        }
        if ((i2 & 2) != 0) {
            str2 = streamSource.url;
        }
        if ((i2 & 4) != 0) {
            str3 = streamSource.quality;
        }
        if ((i2 & 8) != 0) {
            str4 = streamSource.type;
        }
        if ((i2 & 16) != 0) {
            map = streamSource.headers;
        }
        if ((i2 & 32) != 0) {
            list = streamSource.subtitles;
        }
        if ((i2 & 64) != 0) {
            i = streamSource.expectedSec;
        }
        List list2 = list;
        int i3 = i;
        Map map2 = map;
        String str5 = str3;
        return streamSource.copy(str, str2, str5, str4, map2, list2, i3);
    }

    public final String component1() {
        return this.provider;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.quality;
    }

    public final String component4() {
        return this.type;
    }

    public final Map<String, String> component5() {
        return this.headers;
    }

    public final List<Subtitle> component6() {
        return this.subtitles;
    }

    public final int component7() {
        return this.expectedSec;
    }

    public final StreamSource copy(String str, String str2, String str3, String str4, Map<String, String> map, List<Subtitle> list, int i) {
        xv1.f(str, "provider");
        xv1.f(str2, "url");
        xv1.f(str4, "type");
        xv1.f(map, "headers");
        xv1.f(list, "subtitles");
        return new StreamSource(str, str2, str3, str4, map, list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreamSource)) {
            return false;
        }
        StreamSource streamSource = (StreamSource) obj;
        return xv1.a(this.provider, streamSource.provider) && xv1.a(this.url, streamSource.url) && xv1.a(this.quality, streamSource.quality) && xv1.a(this.type, streamSource.type) && xv1.a(this.headers, streamSource.headers) && xv1.a(this.subtitles, streamSource.subtitles) && this.expectedSec == streamSource.expectedSec;
    }

    public final int getExpectedSec() {
        return this.expectedSec;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final List<Subtitle> getSubtitles() {
        return this.subtitles;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iC = sc0.c(this.provider.hashCode() * 31, 31, this.url);
        String str = this.quality;
        return Integer.hashCode(this.expectedSec) + cd2.i(this.subtitles, (this.headers.hashCode() + sc0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.type)) * 31, 31);
    }

    public String toString() {
        String str = this.provider;
        String str2 = this.url;
        String str3 = this.quality;
        String str4 = this.type;
        Map<String, String> map = this.headers;
        List<Subtitle> list = this.subtitles;
        int i = this.expectedSec;
        StringBuilder sbT = t00.t("StreamSource(provider=", str, ", url=", str2, ", quality=");
        sc0.u(sbT, str3, ", type=", str4, ", headers=");
        sbT.append(map);
        sbT.append(", subtitles=");
        sbT.append(list);
        sbT.append(", expectedSec=");
        return sc0.h(sbT, i, ")");
    }

    public /* synthetic */ StreamSource(String str, String str2, String str3, String str4, Map map, List list, int i, int i2, tp0 tp0Var) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? "Hls" : str4, (i2 & 16) != 0 ? k21.R : map, (i2 & 32) != 0 ? j21.R : list, (i2 & 64) != 0 ? 0 : i);
    }
}
