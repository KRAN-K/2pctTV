package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.Season;
import defpackage.c24;
import defpackage.cd2;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.tw1;
import defpackage.v54;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.FilmyOnlineCcProvider$getTvShow$seasons$2$1$1$1", f = "FilmyOnlineCcProvider.kt", l = {229}, m = "invokeSuspend")
public final class FilmyOnlineCcProvider$getTvShow$seasons$2$1$1$1 extends v54 implements rf1 {
    final /* synthetic */ FilmyOnlineCcProvider.ParsedId $parsed;
    final /* synthetic */ tw1 $seasonObject;
    final /* synthetic */ tw1 $title;
    final /* synthetic */ String $titleSlug;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilmyOnlineCcProvider$getTvShow$seasons$2$1$1$1(tw1 tw1Var, FilmyOnlineCcProvider.ParsedId parsedId, String str, tw1 tw1Var2, qj0<? super FilmyOnlineCcProvider$getTvShow$seasons$2$1$1$1> qj0Var) {
        super(2, qj0Var);
        this.$seasonObject = tw1Var;
        this.$parsed = parsedId;
        this.$titleSlug = str;
        this.$title = tw1Var2;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new FilmyOnlineCcProvider$getTvShow$seasons$2$1$1$1(this.$seasonObject, this.$parsed, this.$titleSlug, this.$title, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super Season> qj0Var) {
        return ((FilmyOnlineCcProvider$getTvShow$seasons$2$1$1$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        int i;
        String str;
        String str2;
        String str3;
        tk0 tk0Var = tk0.R;
        int i2 = this.label;
        if (i2 == 0) {
            o56.d(obj);
            Integer num = new Integer(this.$seasonObject.r(0, "number"));
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue();
            FilmyOnlineCcProvider filmyOnlineCcProvider = FilmyOnlineCcProvider.INSTANCE;
            String strBuildSeasonId = filmyOnlineCcProvider.buildSeasonId(this.$parsed.getTitleId(), this.$titleSlug, iIntValue);
            String strL = cd2.l(iIntValue, "Sezon ");
            String strW = this.$seasonObject.w("poster", "");
            xv1.c(strW);
            if (c24.J(strW)) {
                strW = null;
            }
            if (strW == null) {
                strW = this.$title.w("poster", "");
                xv1.c(strW);
                if (c24.J(strW)) {
                    strW = null;
                }
            }
            String strBuildSeasonId2 = filmyOnlineCcProvider.buildSeasonId(this.$parsed.getTitleId(), this.$titleSlug, iIntValue);
            this.L$0 = strBuildSeasonId;
            this.L$1 = strL;
            this.L$2 = strW;
            this.I$0 = iIntValue;
            this.label = 1;
            Object episodesBySeason = filmyOnlineCcProvider.getEpisodesBySeason(strBuildSeasonId2, this);
            if (episodesBySeason == tk0Var) {
                return tk0Var;
            }
            i = iIntValue;
            obj = episodesBySeason;
            str = strBuildSeasonId;
            str2 = strL;
            str3 = strW;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.I$0;
            String str4 = (String) this.L$2;
            String str5 = (String) this.L$1;
            String str6 = (String) this.L$0;
            o56.d(obj);
            str3 = str4;
            str = str6;
            str2 = str5;
            i = i3;
        }
        return new Season(str, i, str2, str3, null, (List) obj, 16, null);
    }
}
