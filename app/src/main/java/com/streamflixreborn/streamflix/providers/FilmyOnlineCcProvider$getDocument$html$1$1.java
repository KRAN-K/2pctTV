package com.streamflixreborn.streamflix.providers;

import defpackage.tf1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FilmyOnlineCcProvider$getDocument$html$1$1 extends u02 implements tf1 {
    public static final FilmyOnlineCcProvider$getDocument$html$1$1 INSTANCE = new FilmyOnlineCcProvider$getDocument$html$1$1();

    public FilmyOnlineCcProvider$getDocument$html$1$1() {
        super(3);
    }

    @Override // defpackage.tf1
    public final Boolean invoke(String str, String str2, String str3) {
        xv1.f(str, "<anonymous parameter 0>");
        xv1.f(str2, "pageHtml");
        xv1.f(str3, "cookies");
        return Boolean.valueOf(FilmyOnlineCcProvider.INSTANCE.isBrowserSessionReady(str2, str3));
    }
}
