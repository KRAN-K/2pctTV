package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.Episode;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.f11;
import defpackage.j21;
import defpackage.j24;
import defpackage.k24;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.v54;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@rn0(c = "com.streamflixreborn.streamflix.providers.AnimefenixProvider$getTvShow$2$deferredEpisodes$1$1", f = "AnimefenixProvider.kt", l = {236}, m = "invokeSuspend")
public final class AnimefenixProvider$getTvShow$2$deferredEpisodes$1$1 extends v54 implements rf1 {
    final /* synthetic */ String $id;
    final /* synthetic */ String $slug;
    final /* synthetic */ String $start;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimefenixProvider$getTvShow$2$deferredEpisodes$1$1(String str, String str2, String str3, qj0<? super AnimefenixProvider$getTvShow$2$deferredEpisodes$1$1> qj0Var) {
        super(2, qj0Var);
        this.$id = str;
        this.$slug = str2;
        this.$start = str3;
    }

    @Override // defpackage.nr
    public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
        return new AnimefenixProvider$getTvShow$2$deferredEpisodes$1$1(this.$id, this.$slug, this.$start, qj0Var);
    }

    @Override // defpackage.rf1
    public final Object invoke(sk0 sk0Var, qj0<? super List<Episode>> qj0Var) {
        return ((AnimefenixProvider$getTvShow$2$deferredEpisodes$1$1) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        Object page;
        String string;
        Integer numK;
        String strD0;
        tk0 tk0Var = tk0.R;
        int i = this.label;
        try {
            if (i == 0) {
                o56.d(obj);
                String str = this.$id + "?id=" + this.$slug + "&load=episodes&start=" + this.$start;
                AnimefenixProvider.AnimefenixService animefenixService = AnimefenixProvider.service;
                this.label = 1;
                page = animefenixService.getPage(str, this);
                if (page == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
                page = obj;
            }
            f11 f11VarA0 = ((bx0) page).a0(".episode-card");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList();
            int size = f11VarA0.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = f11VarA0.get(i2);
                i2++;
                c11 c11Var = (c11) obj2;
                String strH = c11Var.h("href");
                Object episode = null;
                if (strH != null && !c24.J(strH)) {
                    if (!k24.u(strH, "http", false)) {
                        strH = AnimefenixProvider.INSTANCE.getBaseUrl() + strH;
                    }
                    String str2 = strH;
                    c11 c11VarB0 = c11Var.b0(".ep-title");
                    if (c11VarB0 == null || (strD0 = c11VarB0.d0()) == null || (string = c24.p0(strD0).toString()) == null) {
                        string = "Episodio";
                    }
                    String str3 = string;
                    c11 c11VarB1 = c11Var.b0("img");
                    if (c11VarB1 != null) {
                        String strH2 = c11VarB1.h("data-src");
                        episode = strH2.length() == 0 ? c11VarB1.h("src") : strH2;
                    }
                    if (episode == null) {
                        episode = "";
                    }
                    String str4 = episode;
                    Pattern patternCompile = Pattern.compile("\\d+");
                    xv1.e(patternCompile, "compile(...)");
                    Matcher matcher = patternCompile.matcher(str3);
                    xv1.e(matcher, "matcher(...)");
                    b92 b92VarA = b56.a(matcher, 0, str3);
                    episode = new Episode(str2, (b92VarA == null || (numK = j24.k(b92VarA.c())) == null) ? 0 : numK.intValue(), str3, null, str4, null, null, null, 232, null);
                }
                if (episode != null) {
                    arrayList.add(episode);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }
}
