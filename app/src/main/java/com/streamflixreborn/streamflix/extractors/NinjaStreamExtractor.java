package com.streamflixreborn.streamflix.extractors;

import defpackage.mi3;
import defpackage.v66;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class NinjaStreamExtractor extends GenericPackedSourceExtractor {
    private final String name = "NinjaStream";
    private final String mainUrl = "https://ninjastream";
    private final List<mi3> rotatingDomain = v66.p(new mi3("(^|\\.)ninjastream(\\.|/)"));

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public List<mi3> getRotatingDomain() {
        return this.rotatingDomain;
    }
}
