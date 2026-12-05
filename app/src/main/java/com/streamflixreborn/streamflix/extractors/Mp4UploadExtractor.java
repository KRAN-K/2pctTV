package com.streamflixreborn.streamflix.extractors;

import defpackage.v66;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class Mp4UploadExtractor extends GenericPackedSourceExtractor {
    private final String name = "Mp4Upload";
    private final String mainUrl = "https://mp4upload.com";
    private final List<String> aliasUrls = v66.p("https://www.mp4upload.com");

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public List<String> getAliasUrls() {
        return this.aliasUrls;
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
