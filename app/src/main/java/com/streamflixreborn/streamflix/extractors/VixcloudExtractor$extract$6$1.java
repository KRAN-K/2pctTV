package com.streamflixreborn.streamflix.extractors;

import defpackage.b92;
import defpackage.cq1;
import defpackage.df1;
import defpackage.k24;
import defpackage.u02;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VixcloudExtractor$extract$6$1 extends u02 implements df1 {
    final /* synthetic */ cq1 $baseUri;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VixcloudExtractor$extract$6$1(cq1 cq1Var) {
        super(1);
        this.$baseUri = cq1Var;
    }

    @Override // defpackage.df1
    public final CharSequence invoke(y82 y82Var) {
        xv1.f(y82Var, "matchResult");
        b92 b92Var = (b92) y82Var;
        String str = (String) ((z82) b92Var.a()).get(1);
        if (k24.u(str, "http", false) || k24.u(str, "data:", false)) {
            return b92Var.c();
        }
        cq1 cq1VarJ = this.$baseUri.j(str);
        if (cq1VarJ != null) {
            str = cq1VarJ;
        }
        return "URI=\"" + ((Object) str) + "\"";
    }
}
