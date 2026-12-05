package com.streamflixreborn.streamflix.providers;

import defpackage.jc0;
import defpackage.xv1;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FilmPalastProvider$toInfo$2$1 {
    private final String quality;
    private final Double rating;
    private final String released;

    public FilmPalastProvider$toInfo$2$1(double d, List<String> list, int i) {
        Object next;
        Object obj = null;
        this.rating = i <= 0 ? null : Double.valueOf(d);
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!jc0.v("HD", "SD", "CAM", "TS", "HDRip").contains((String) next));
        this.quality = (String) next;
        for (Object obj2 : list) {
            String str = (String) obj2;
            Pattern patternCompile = Pattern.compile("\\d{4}");
            xv1.e(patternCompile, "compile(...)");
            xv1.f(str, "input");
            if (patternCompile.matcher(str).matches()) {
                obj = obj2;
                break;
            }
        }
        this.released = (String) obj;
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
