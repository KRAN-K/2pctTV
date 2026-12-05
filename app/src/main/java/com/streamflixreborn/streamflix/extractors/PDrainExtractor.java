package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.c24;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.t00;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class PDrainExtractor extends Extractor {
    private final String name = "PDrain";
    private final String mainUrl = "https://pixeldrain.com";

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        try {
            String strF0 = c24.f0(str, "/u/", str);
            String strI0 = c24.i0(strF0, "?", strF0);
            return new Video(getMainUrl() + "/api/file/" + strI0, null, q82.e(new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"), new qw2("Referer", str), new qw2("Origin", getMainUrl()), new qw2("Connection", "keep-alive")), "video/mp4", false, false, false, 114, null);
        } catch (Exception e) {
            throw new Exception(t00.z("PDrainExtractor failed: ", e.getMessage()), e);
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
