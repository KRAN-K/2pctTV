package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.c24;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.t00;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ZillaExtractor extends Extractor {
    private final String name = "Zilla";
    private final String mainUrl = "https://player.zilla-networks.com";

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        try {
            String strH0 = c24.h0(str, "/");
            return new Video(getMainUrl() + "/m3u8/" + strH0, null, q82.e(new qw2("User-Agent", "Mozilla/5.0 (X11; Linux x86_64; rv:148.0) Gecko/20100101 Firefox/148.0"), new qw2("Accept", "*/*"), new qw2("Accept-Language", "es-MX,es-ES;q=0.9,es;q=0.8,en-US;q=0.7,en;q=0.6"), new qw2("Referer", str), new qw2("Origin", getMainUrl()), new qw2("Connection", "keep-alive")), "application/x-mpegURL", false, false, false, 114, null);
        } catch (Exception e) {
            throw new Exception(t00.z("ZillaExtractor failed: ", e.getMessage()), e);
        }
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }
}
