package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.models.Season;
import defpackage.b92;
import defpackage.c24;
import defpackage.cd2;
import defpackage.df1;
import defpackage.j24;
import defpackage.u02;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class HDFilmeProvider$getTvShow$seasons$1 extends u02 implements df1 {
    final /* synthetic */ String $html;
    final /* synthetic */ String $id;
    final /* synthetic */ String $imdb;
    final /* synthetic */ String $mediaId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HDFilmeProvider$getTvShow$seasons$1(String str, String str2, String str3, String str4) {
        super(1);
        this.$html = str;
        this.$id = str2;
        this.$mediaId = str3;
        this.$imdb = str4;
    }

    @Override // defpackage.df1
    public final Season invoke(y82 y82Var) {
        String str;
        xv1.f(y82Var, "match");
        b92 b92Var = (b92) y82Var;
        Integer numK = j24.k((String) ((z82) b92Var.a()).get(1));
        if (numK != null) {
            int iIntValue = numK.intValue();
            String str2 = this.$html;
            xv1.e(str2, "$html");
            String strSubstring = str2.substring(b92Var.b().S, Math.min(this.$html.length(), b92Var.b().S + 3000));
            xv1.e(strSubstring, "substring(...)");
            b92 b92VarB = HDFilmeProvider.SEASON_AVAILABLE.b(strSubstring);
            Integer numK2 = (b92VarB == null || (str = (String) ((z82) b92VarB.a()).get(1)) == null) ? null : j24.k(str);
            if (numK2 == null || numK2.intValue() != 0) {
                StringBuilder sbU = cd2.u(this.$id, "|", this.$mediaId, "|", this.$imdb);
                sbU.append("|");
                sbU.append(iIntValue);
                String string = sbU.toString();
                CharSequence charSequenceL = (CharSequence) ((z82) b92Var.a()).get(2);
                if (c24.J(charSequenceL)) {
                    charSequenceL = cd2.l(iIntValue, "Staffel ");
                }
                return new Season(string, iIntValue, (String) charSequenceL, null, null, null, 56, null);
            }
        }
        return null;
    }
}
