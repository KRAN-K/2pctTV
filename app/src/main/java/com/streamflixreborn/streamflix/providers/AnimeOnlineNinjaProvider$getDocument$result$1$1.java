package com.streamflixreborn.streamflix.providers;

import defpackage.c24;
import defpackage.tf1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimeOnlineNinjaProvider$getDocument$result$1$1 extends u02 implements tf1 {
    public static final AnimeOnlineNinjaProvider$getDocument$result$1$1 INSTANCE = new AnimeOnlineNinjaProvider$getDocument$result$1$1();

    public AnimeOnlineNinjaProvider$getDocument$result$1$1() {
        super(3);
    }

    @Override // defpackage.tf1
    public final Boolean invoke(String str, String str2, String str3) {
        xv1.f(str, "currentUrl");
        xv1.f(str2, "html");
        xv1.f(str3, "cookies");
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider = AnimeOnlineNinjaProvider.INSTANCE;
        boolean z = false;
        boolean z2 = animeOnlineNinjaProvider.requiresClearance(str2) || c24.w(str, "/cdn-cgi/", true);
        boolean zHasUsableSiteContent = animeOnlineNinjaProvider.hasUsableSiteContent(str2, str);
        animeOnlineNinjaProvider.promoteClearanceCookieHeader(str3);
        if (!z2 && zHasUsableSiteContent) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
