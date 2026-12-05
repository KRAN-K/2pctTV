package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bz1;
import defpackage.ck3;
import defpackage.k24;
import defpackage.kh5;
import defpackage.ky1;
import defpackage.qj0;
import defpackage.t00;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.ux1;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class MailRuExtractor extends Extractor {
    private final String name = "MailRu";
    private final String mainUrl = "https://my.mail.ru";

    private final String extractVideoId(String str) {
        Matcher matcherY = t00.y("embed/([0-9]+)", "compile(...)", str, "input", str);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, str);
        if (b92VarA != null) {
            return (String) ((z82) b92VarA.a()).get(1);
        }
        return null;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        String str2;
        bz1 bz1VarH;
        try {
            String strExtractVideoId = extractVideoId(str);
            if (strExtractVideoId == null) {
                throw new Exception("Could not extract video ID from URL");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str3 = getMainUrl() + "/+/video/meta/" + strExtractVideoId + "?xemail=&ajax_call=1&func_name=&mna=&mnb=&ext=1&_=" + jCurrentTimeMillis;
            ut2 ut2Var = new ut2(ae3.a());
            ck3 ck3Var = new ck3();
            ck3Var.h(str3);
            ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
            wl3 wl3Var = ul3VarG.X;
            String strQ = wl3Var != null ? wl3Var.q() : null;
            if (!ul3VarG.f() || strQ == null || strQ.length() == 0) {
                throw new Exception("Failed to fetch video metadata");
            }
            ux1 ux1VarR = kh5.b(strQ).h().r("videos");
            if (ux1VarR != null) {
                ArrayList arrayList = ux1VarR.R;
                if (arrayList.size() != 0) {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        str2 = "";
                        if (i >= size) {
                            bz1VarH = null;
                            break;
                        }
                        bz1VarH = ux1VarR.o(i).h();
                        ky1 ky1VarQ = bz1VarH.q("url");
                        String strL = ky1VarQ != null ? ky1VarQ.l() : null;
                        if (strL == null) {
                            strL = "";
                        }
                        if (strL.length() > 0) {
                            break;
                        }
                        i++;
                    }
                    if (bz1VarH == null) {
                        throw new Exception("No valid videos found");
                    }
                    ky1 ky1VarQ2 = bz1VarH.q("url");
                    String strL2 = ky1VarQ2 != null ? ky1VarQ2.l() : null;
                    if (strL2 != null) {
                        str2 = strL2;
                    }
                    if (k24.u(str2, "//", false)) {
                        str2 = "https:" + str2;
                    }
                    return new Video(str2, null, null, null, false, false, false, 126, null);
                }
            }
            throw new Exception("No videos found in response");
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(t00.z("MailRu extraction failed: ", e.getMessage()));
        }
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }
}
