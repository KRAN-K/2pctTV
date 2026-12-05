package org.clipbox.player.api;

import androidx.annotation.Keep;
import defpackage.c24;
import defpackage.o86;
import defpackage.sc0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class TmdbImages {
    private static final String BASE = "https://image.tmdb.org/t/p";
    public static final TmdbImages INSTANCE = new TmdbImages();

    private TmdbImages() {
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String url(String str, String str2) {
        xv1.f(str2, "size");
        if (str != null) {
            if (c24.J(str) || str.equals("null")) {
                str = null;
            }
            if (str != null) {
                if (o86.a) {
                    switch (str2.hashCode()) {
                        case 3594007:
                            if (str2.equals("w185")) {
                                str2 = "w154";
                            }
                            break;
                        case 3595676:
                            if (str2.equals("w300")) {
                                str2 = "w185";
                            }
                            break;
                        case 3595802:
                            if (str2.equals("w342")) {
                                str2 = "w185";
                            }
                            break;
                        case 3597598:
                            if (str2.equals("w500")) {
                                str2 = "w342";
                            }
                            break;
                        case 3599768:
                            if (str2.equals("w780")) {
                                str2 = "w500";
                            }
                            break;
                        case 111408592:
                            if (str2.equals("w1280")) {
                                str2 = "w780";
                            }
                            break;
                        case 1379043793:
                            if (str2.equals("original")) {
                                str2 = "w1280";
                            }
                            break;
                    }
                }
                return sc0.g("https://image.tmdb.org/t/p/", str2, "/", c24.S(str, "/"));
            }
        }
        return null;
    }
}
