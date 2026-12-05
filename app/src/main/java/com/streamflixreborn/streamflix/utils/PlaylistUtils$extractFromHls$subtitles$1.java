package com.streamflixreborn.streamflix.utils;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.b92;
import defpackage.cq1;
import defpackage.df1;
import defpackage.u02;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaylistUtils$extractFromHls$subtitles$1 extends u02 implements df1 {
    final /* synthetic */ String $masterBaseUrl;
    final /* synthetic */ cq1 $masterUrl;
    final /* synthetic */ PlaylistUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlaylistUtils$extractFromHls$subtitles$1(PlaylistUtils playlistUtils, cq1 cq1Var, String str) {
        super(1);
        this.this$0 = playlistUtils;
        this.$masterUrl = cq1Var;
        this.$masterBaseUrl = str;
    }

    @Override // defpackage.df1
    public final Video.Subtitle invoke(y82 y82Var) {
        xv1.f(y82Var, TranslateLanguage.ITALIAN);
        b92 b92Var = (b92) y82Var;
        return new Video.Subtitle((String) ((z82) b92Var.a()).get(1), this.this$0.getAbsoluteUrl((String) ((z82) b92Var.a()).get(2), this.$masterUrl.i, this.$masterBaseUrl), false, false, 12, null);
    }
}
