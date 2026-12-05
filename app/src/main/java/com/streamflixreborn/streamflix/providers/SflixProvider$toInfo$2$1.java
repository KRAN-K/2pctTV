package com.streamflixreborn.streamflix.providers;

import defpackage.b56;
import defpackage.b92;
import defpackage.i24;
import defpackage.jc0;
import defpackage.t00;
import defpackage.xv1;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SflixProvider$toInfo$2$1 {
    private final SflixProvider$toInfo$2$1$lastEpisode$2$1 lastEpisode;
    private final String quality;
    private final Double rating;
    private final String released;

    public SflixProvider$toInfo$2$1(List<String> list) {
        SflixProvider$toInfo$2$1$lastEpisode$2$1 sflixProvider$toInfo$2$1$lastEpisode$2$1;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        String str;
        Pattern patternCompile;
        String str2;
        Pattern patternCompile2;
        String str3;
        Pattern patternCompile3;
        Iterator<T> it = list.iterator();
        do {
            sflixProvider$toInfo$2$1$lastEpisode$2$1 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            str3 = (String) next;
            xv1.c(str3);
            patternCompile3 = Pattern.compile("^\\d(?:\\.\\d)?$");
            xv1.e(patternCompile3, "compile(...)");
        } while (!patternCompile3.matcher(str3).matches());
        String str4 = (String) next;
        this.rating = str4 != null ? i24.g(str4) : null;
        Iterator<T> it2 = list.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!jc0.v("HD", "SD", "CAM", "TS", "HDRip").contains((String) next2));
        this.quality = (String) next2;
        Iterator<T> it3 = list.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
            str2 = (String) next3;
            xv1.c(str2);
            patternCompile2 = Pattern.compile("\\d{4}");
            xv1.e(patternCompile2, "compile(...)");
        } while (!patternCompile2.matcher(str2).matches());
        this.released = (String) next3;
        Iterator<T> it4 = list.iterator();
        do {
            if (!it4.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it4.next();
            str = (String) next4;
            xv1.c(str);
            patternCompile = Pattern.compile("S\\d+\\s*:E\\d+");
            xv1.e(patternCompile, "compile(...)");
        } while (!patternCompile.matcher(str).matches());
        String str5 = (String) next4;
        if (str5 != null) {
            b92 b92VarA = b56.a(t00.x("S(\\d+)\\s*:E(\\d+)", "compile(...)", str5, "matcher(...)"), 0, str5);
            sflixProvider$toInfo$2$1$lastEpisode$2$1 = new SflixProvider$toInfo$2$1$lastEpisode$2$1(b92VarA != null ? b92VarA.a() : null);
        }
        this.lastEpisode = sflixProvider$toInfo$2$1$lastEpisode$2$1;
    }

    public final SflixProvider$toInfo$2$1$lastEpisode$2$1 getLastEpisode() {
        return this.lastEpisode;
    }

    public final String getQuality() {
        return this.quality;
    }

    public final Double getRating() {
        return this.rating;
    }

    public final String getReleased() {
        return this.released;
    }
}
