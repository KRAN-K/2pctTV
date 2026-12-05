package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.TvShow;
import defpackage.c11;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SeriesTurcasProvider$getTvShow$recommendations$3 extends u02 implements df1 {
    final /* synthetic */ String $url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesTurcasProvider$getTvShow$recommendations$3(String str) {
        super(1);
        this.$url = str;
    }

    @Override // defpackage.df1
    public final TvShow invoke(c11 c11Var) {
        SeriesTurcasProvider seriesTurcasProvider = SeriesTurcasProvider.INSTANCE;
        xv1.c(c11Var);
        return seriesTurcasProvider.parseShowCard(c11Var, this.$url);
    }
}
