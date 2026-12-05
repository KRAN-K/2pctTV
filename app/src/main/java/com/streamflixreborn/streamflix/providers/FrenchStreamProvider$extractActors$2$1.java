package com.streamflixreborn.streamflix.providers;

import defpackage.b92;
import defpackage.c24;
import defpackage.df1;
import defpackage.jc0;
import defpackage.u02;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class FrenchStreamProvider$extractActors$2$1 extends u02 implements df1 {
    public static final FrenchStreamProvider$extractActors$2$1 INSTANCE = new FrenchStreamProvider$extractActors$2$1();

    public FrenchStreamProvider$extractActors$2$1() {
        super(1);
    }

    @Override // defpackage.df1
    public final List<String> invoke(y82 y82Var) {
        xv1.f(y82Var, "match");
        b92 b92Var = (b92) y82Var;
        return jc0.v(c24.p0((String) ((z82) b92Var.a()).get(1)).toString(), c24.p0((String) ((z82) b92Var.a()).get(2)).toString());
    }
}
