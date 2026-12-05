package com.streamflixreborn.streamflix.providers;

import defpackage.c24;
import defpackage.k24;
import defpackage.tf1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimeOnlineNinjaProvider$getJsonBody$result$1$1 extends u02 implements tf1 {
    public static final AnimeOnlineNinjaProvider$getJsonBody$result$1$1 INSTANCE = new AnimeOnlineNinjaProvider$getJsonBody$result$1$1();

    public AnimeOnlineNinjaProvider$getJsonBody$result$1$1() {
        super(3);
    }

    @Override // defpackage.tf1
    public final Boolean invoke(String str, String str2, String str3) {
        xv1.f(str, "currentUrl");
        xv1.f(str2, "html");
        xv1.f(str3, "<anonymous parameter 2>");
        AnimeOnlineNinjaProvider animeOnlineNinjaProvider = AnimeOnlineNinjaProvider.INSTANCE;
        String strExtractJsonBody = animeOnlineNinjaProvider.extractJsonBody(str2);
        boolean z = false;
        boolean z2 = k24.u(strExtractJsonBody, "{", false) || k24.u(strExtractJsonBody, "[", false);
        if (!animeOnlineNinjaProvider.requiresClearance(str2) && !c24.w(str, "/cdn-cgi/", true) && z2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
